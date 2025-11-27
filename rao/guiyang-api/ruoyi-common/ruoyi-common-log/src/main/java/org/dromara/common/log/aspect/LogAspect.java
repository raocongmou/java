package org.dromara.common.log.aspect;

import cn.hutool.core.lang.Dict;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.annotation.ExcelProperty;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.time.StopWatch;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.ServletUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.json.utils.JsonUtils;
import org.dromara.common.log.annotation.DocumentNumber;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessStatus;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.log.event.OperLogEvent;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.dto.LogChange;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.ApplicationContext;
import org.springframework.http.HttpMethod;
import org.springframework.validation.BindingResult;
import org.springframework.web.multipart.MultipartFile;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;

import static org.apache.dubbo.common.utils.ReflectUtils.isPrimitive;

/**
 * 操作日志记录处理
 *
 * @author Lion Li
 */
@Slf4j
@Aspect
@AutoConfiguration
public class LogAspect {

    /**
     * 排除敏感属性字段
     */
    public static final String[] EXCLUDE_PROPERTIES = { "password", "oldPassword", "newPassword", "confirmPassword" };


    /**
     * 计时 key
     */
    private static final ThreadLocal<StopWatch> KEY_CACHE = new ThreadLocal<>();

    /**
     * 原始Vo数据
     */
    private static final ThreadLocal<Object> ORIGINAL_DATA = new ThreadLocal<>();

    /**
     * 转换的Vo数据
     */
    private static final ThreadLocal<Object> ENTITY_VO_DATA = new ThreadLocal<>();

    @Autowired
    private ApplicationContext applicationContext;


    /**
     * 处理请求前执行
     */
    @Before(value = "@annotation(controllerLog)")
    public void doBefore(JoinPoint joinPoint, Log controllerLog) {
        //根据操作类型处理
        if (controllerLog.businessType().equals(BusinessType.DELETE)) {
            try {
                // 提取ID
                Object id = extractDeleteId(joinPoint);
                // 获取实体类
                Class<?> entityClass = determineEntityClass(joinPoint);
                if(ObjectUtil.isNotEmpty(entityClass)){
                    Object deleteMapper = getDeleteMapperForEntity(entityClass.getSimpleName());
                    Object deleteEntity  = queryDatabaseEntity(deleteMapper, id, entityClass);
                    // 5.将BO数据转换为VO实体
                    if (ObjectUtil.isNotNull(deleteEntity)) {
                        String voEntityName = deleteEntity.getClass().getSimpleName() + "Vo";
                        String voEntityPackageName = deleteEntity.getClass().getPackageName() + ".vo";
                        String voEntityFullClassName = voEntityPackageName + "." + voEntityName;
                            Class<?> voDeleteAClass = Class.forName(voEntityFullClassName);
                            Object deleteEntityVo = MapstructUtils.convert(deleteEntity, voDeleteAClass);
                            ENTITY_VO_DATA.set(deleteEntityVo);
                    }
                }
            } catch (Throwable e) {
                log.warn("删除操作日志记录详情失败，但继续执行业务逻辑: {}", e.getMessage());
            }
        } else{
            try {
                // 1.获取BO实体类
                Object entity = extractEntity(joinPoint);
                if (ObjectUtil.isNotEmpty(entity)) {
                    // 2. 获取实体类的主键值
                    Object id = getEntityId(entity);
                    // 3. 获取对应的 Mapper

                    Object mapper = getMapperForEntity(entity);
                    if(ObjectUtil.isNotNull(mapper)){
                        // 4. 调用 selectById 方法查询数据库,获取原始数据
                        Object originalEntity  = queryDatabaseEntity(mapper, id, entity.getClass());
                        // 5.将BO数据转换为VO实体
                        String entitySimpleName = entity.getClass().getName().replace("Bo", "Vo");
                        String entityFullClassName = entitySimpleName.replace("bo", "vo");
                        Object OriginalVo = null;
                        Class<?> entityAClass = null;
                        if (ObjectUtil.isNotNull(originalEntity)) {
                            entityAClass = Class.forName(originalEntity.getClass().getName());
                        }
                        Class<?> voAClass = Class.forName(entityFullClassName);
                        if (controllerLog.businessType().equals(BusinessType.UPDATE)){
                            //编辑操作,将原始数据转为VO
                            OriginalVo = MapstructUtils.convert(originalEntity, voAClass);
                        }

                        //不是编辑操作,无需记录原始数据,直接讲BO转换为VO
                        Object boToEntityConvert = MapstructUtils.convert(entity, entityAClass);
                        Object entityVo = MapstructUtils.convert(boToEntityConvert, voAClass);
                        ORIGINAL_DATA.set(OriginalVo);
                        ENTITY_VO_DATA.set(entityVo);
                    }

                }
            } catch (Throwable e) {
                log.warn("操作日志记录详情失败，但继续执行业务逻辑: {}", e.getMessage());
            }
        }

        StopWatch stopWatch = new StopWatch();
        KEY_CACHE.set(stopWatch);
        stopWatch.start();
    }


    /**
     * 处理完请求后执行
     *
     * @param joinPoint 切点
     */
    @AfterReturning(pointcut = "@annotation(controllerLog)", returning = "jsonResult")
    public void doAfterReturning(JoinPoint joinPoint, Log controllerLog, Object jsonResult) {
        handleLog(joinPoint, controllerLog, null, jsonResult);
    }

    /**
     * 拦截异常操作
     *
     * @param joinPoint 切点
     * @param e         异常
     */
    @AfterThrowing(value = "@annotation(controllerLog)", throwing = "e")
    public void doAfterThrowing(JoinPoint joinPoint, Log controllerLog, Exception e) {
        handleLog(joinPoint, controllerLog, e, null);
    }

    protected void handleLog(final JoinPoint joinPoint, Log controllerLog, final Exception e, Object jsonResult) {
        try {

            // *========数据库日志=========*//
            OperLogEvent operLog = new OperLogEvent();
            operLog.setTenantId(LoginHelper.getTenantId());
            operLog.setStatus(BusinessStatus.SUCCESS.ordinal());
            // 请求的地址
            String ip = ServletUtils.getClientIP();
            operLog.setOperIp(ip);
            operLog.setOperUrl(StringUtils.substring(ServletUtils.getRequest().getRequestURI(), 0, 255));
            LoginUser loginUser = LoginHelper.getLoginUser();
            operLog.setOperName(loginUser.getUsername());
            operLog.setDeptName(loginUser.getDeptName());

            if (e != null) {
                operLog.setStatus(BusinessStatus.FAIL.ordinal());
                operLog.setErrorMsg(StringUtils.substring(e.getMessage(), 0, 2000));
            }
            // 设置方法名称
            String className = joinPoint.getTarget().getClass().getName();
            String methodName = joinPoint.getSignature().getName();
            operLog.setMethod(className + "." + methodName + "()");
            // 设置请求方式
            operLog.setRequestMethod(ServletUtils.getRequest().getMethod());
            // 处理设置注解上的参数
            getControllerMethodDescription(joinPoint, controllerLog, operLog, jsonResult);
            //拼接操作详情
            String operateDetails = getOperateDetails(joinPoint, controllerLog, operLog, jsonResult);
            operLog.setDescription(operateDetails);
            // 设置消耗时间
            StopWatch stopWatch = KEY_CACHE.get();
            stopWatch.stop();
            operLog.setCostTime(stopWatch.getTime());
            // 发布事件保存数据库
            SpringUtils.context().publishEvent(operLog);
        } catch (Exception exp) {
            // 记录本地异常日志
            log.error("异常信息:{}", exp.getMessage());
            exp.printStackTrace();
        } finally {
            KEY_CACHE.remove();
            ORIGINAL_DATA.remove();
            ENTITY_VO_DATA.remove();
        }
    }


    /**
     * 拼接操作详细内容,用于日志展示
     *
     * @param controllerLog     日志
     * @param operLog 操作日志
     * @throws Exception
     */
    private String getOperateDetails(JoinPoint joinPoint, Log controllerLog, OperLogEvent operLog, Object jsonResult) throws ClassNotFoundException {
        StringBuilder changeLog = new StringBuilder();
        Object originalVo = ORIGINAL_DATA.get();
        Object currentVo = ENTITY_VO_DATA.get();
        if (controllerLog.businessType() == BusinessType.INSERT) {
            try {
                //新增只有方法执行完才能获取ID，所以在这里进行处理
                Object entity = extractEntity(joinPoint);
                if (ObjectUtil.isNotEmpty(entity)) {
                    // 1. 获取实体类的主键值
                    Object id = getEntityId(entity);
                    // 2. 获取对应的 Mapper
                    Object mapper = getMapperForEntity(entity);
                    if (ObjectUtil.isNotNull(mapper)) {
                        // 3. 调用 selectById 方法查询数据库,获取原始数据
                        Object originalEntity  = queryDatabaseEntity(mapper, id, entity.getClass());
                        // 4.将BO数据转换为VO实体
                        String entitySimpleName = entity.getClass().getName().replace("Bo", "Vo");
                        String entityFullClassName = entitySimpleName.replace("bo", "vo");
                        Class<?> entityAClass = null;
                        if (ObjectUtil.isNotNull(originalEntity)) {
                            entityAClass = Class.forName(originalEntity.getClass().getName());
                        }
                        Class<?> voAClass = Class.forName(entityFullClassName);
                        //将BO转换为VO
                        Object boToEntityConvert = MapstructUtils.convert(entity, entityAClass);
                        Object entityVo = MapstructUtils.convert(boToEntityConvert, voAClass);
                        changeLog.append("新增").append(operLog.getTitle()).append("【").append(getDocumentNumber(entityVo)).append("】");
                    }

                }
            } catch (Throwable e) {
                log.warn("新增日志记录详情失败，但继续执行业务逻辑: {}", e.getMessage());
                changeLog.append("新增").append(operLog.getTitle()).append("【").append("null").append("】");
            }
            return changeLog.toString();
        } else if (controllerLog.businessType() == BusinessType.DELETE) {
            changeLog.append("删除").append(operLog.getTitle()).append("【").append(getDocumentNumber(currentVo)).append("】");
            return changeLog.toString();
        } else if (controllerLog.businessType() == BusinessType.IMPORT) {
            try {
                Object[] args = joinPoint.getArgs();
                String filename = extractMultipartFilename(args[0]);
                changeLog.append("导入").append(operLog.getTitle()).append("【文件名：").append(filename).append("】");
            } catch (Throwable e) {
                log.warn("导入日志记录详情失败，但继续执行业务逻辑: {}", e.getMessage());
                changeLog.append("导入").append(operLog.getTitle()).append("【null").append("】");
            }
            return changeLog.toString();
        } else if (controllerLog.businessType() == BusinessType.UPDATE) {
            try {
                if (originalVo == null || currentVo == null) {
                    return "数据不完整，无法比较变更";
                }

                if (!originalVo.getClass().equals(currentVo.getClass())) {
                    return "对象类型不一致，无法比较";
                }
                changeLog.append("编辑").append(operLog.getTitle()).append("【").append(getDocumentNumber(currentVo)).append("】");

                // 比较字段变更
                List<LogChange> changes = compareFieldsWithExcelProperty(originalVo, currentVo);

                if (changes.isEmpty()) {
                    changeLog.append("：无变更");
                } else {
                    changeLog.append("：");
                    for (int i = 0; i < changes.size(); i++) {
                        LogChange change = changes.get(i);
                        changeLog.append("\n")
                            .append(change.getChineseName())
                            .append("：【")
                            .append(change.getOldValueDisplay())
                            .append("->")
                            .append(change.getNewValueDisplay())
                            .append("】");

                        if (i < changes.size() - 1) {
                            changeLog.append("，");
                        }
                    }
                }
            } catch (Throwable e) {
                log.warn("编辑日志记录详情失败，但继续执行业务逻辑: {}", e.getMessage());
                changeLog.append("编辑").append(operLog.getTitle()).append("【").append("null").append("】");
            }
        }
        return changeLog.toString();
    }

    /**
     * 使用 @ExcelProperty 注解比较字段
     */

    private List<LogChange> compareFieldsWithExcelProperty(Object originalVo, Object currentVo) {
            List<LogChange> changes = new ArrayList<>();

            List<Field> allFields = getAllFields(originalVo.getClass());
            for (Field field : allFields) {
                if (shouldIgnoreField(field)) {
                    continue;
                }

                String chineseName = getExcelPropertyName(field);
                if (chineseName == null){
                    // 跳过无注解字段
                    continue;
                }

                try {
                    field.setAccessible(true);
                    Object oldValue = field.get(originalVo);
                    Object newValue = field.get(currentVo);

                    if (!isEqual(oldValue, newValue)) {
                        LogChange change = new LogChange();
                        change.setFieldName(field.getName());
                        change.setChineseName(chineseName);
                        change.setOldValue(oldValue);
                        change.setNewValue(newValue);
                        change.setOldValueDisplay(formatValueForDisplay(oldValue));
                        change.setNewValueDisplay(formatValueForDisplay(newValue));
                        change.setOrder(getExcelPropertyOrder(field));
                        changes.add(change);
                    }
                } catch (IllegalAccessException e) {
                    // 忽略无法访问的字段
                    e.getMessage();
                }
            }
            // 按 ExcelProperty 的 index 排序
            changes.sort(Comparator.comparingInt(LogChange::getOrder));
            return changes;
    }

    /**
     * 获取所有字段（包括父类）
     */
    private List<Field> getAllFields(Class<?> clazz) {
        List<Field> fields = new ArrayList<>();
        while (clazz != null && clazz != Object.class) {
            fields.addAll(Arrays.asList(clazz.getDeclaredFields()));
            clazz = clazz.getSuperclass();
        }
        return fields;
    }

    /**
     * 判断是否忽略该字段
     */
    private boolean shouldIgnoreField(Field field) {
        String fieldName = field.getName();

        // 忽略静态字段
        if (Modifier.isStatic(field.getModifiers())) {
            return true;
        }

        // 忽略transient字段
        return Modifier.isTransient(field.getModifiers());
    }

    /**
     * 判断两个值是否相等
     */
    private boolean isEqual(Object oldValue, Object newValue) {
        if (oldValue == null && newValue == null) {
            return true;
        }
        if (oldValue == null || newValue == null) {
            return false;
        }

        // 处理特殊类型
        if (oldValue instanceof Date && newValue instanceof Date) {
            return Math.abs(((Date) oldValue).getTime() - ((Date) newValue).getTime()) < 1000;
        }

        if (oldValue instanceof BigDecimal && newValue instanceof BigDecimal) {
            return ((BigDecimal) oldValue).compareTo((BigDecimal) newValue) == 0;
        }

        return Objects.equals(oldValue, newValue);
    }

    /**
     * 获取 @ExcelProperty 注解的中文名
     */
    private String getExcelPropertyName(Field field) {
        if (!field.isAnnotationPresent(ExcelProperty.class)) {
            // 没有注解直接返回null
            return null;
        }
        ExcelProperty excelProperty = field.getAnnotation(ExcelProperty.class);
        return excelProperty.value().length > 0 ? excelProperty.value()[0] : null;
    }


    /**
     * 格式化显示值
     */
    private String formatValueForDisplay(Object value) {
        if (value == null) {
            return "空值";
        }

        if (value instanceof String) {
            String str = (String) value;
            return str.isEmpty() ? "空值" : str;
        }

        if (value instanceof Date) {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm").format((Date) value);
        }

        if (value instanceof Boolean) {
            return (Boolean) value ? "是" : "否";
        }

        return value.toString();
    }

    /**
     * 获取 @ExcelProperty 的排序索引
     */
    private int getExcelPropertyOrder(Field field) {
        if (field.isAnnotationPresent(ExcelProperty.class)) {
            ExcelProperty excelProperty = field.getAnnotation(ExcelProperty.class);
            // 如果 @ExcelProperty 有 index 属性，使用它
            try {
                Method indexMethod = ExcelProperty.class.getMethod("index");
                int index = (int) indexMethod.invoke(excelProperty);
                if (index >= 0) {
                    return index;
                }
            } catch (Exception e) {
                // 如果 index 方法不存在或调用失败，使用默认顺序
            }
        }

        // 默认返回 0，保持字段声明顺序
        return 0;
    }

    /**
     * 获取注解中对方法的描述信息 用于Controller层注解
     *
     * @param log     日志
     * @param operLog 操作日志
     * @throws Exception
     */
    public void getControllerMethodDescription(JoinPoint joinPoint, Log log, OperLogEvent operLog, Object jsonResult) throws Exception {
        // 设置action动作
        operLog.setBusinessType(log.businessType().ordinal());
        // 设置标题
        operLog.setTitle(log.title());
        // 设置操作人类别
        operLog.setOperatorType(log.operatorType().ordinal());
        // 是否需要保存request，参数和值
        if (log.isSaveRequestData()) {
            // 获取参数的信息，传入到数据库中。
            setRequestValue(joinPoint, operLog, log.excludeParamNames());
        }
        // 是否需要保存response，参数和值
        if (log.isSaveResponseData() && ObjectUtil.isNotNull(jsonResult)) {
            operLog.setJsonResult(StringUtils.substring(JsonUtils.toJsonString(jsonResult), 0, 2000));
        }
    }

    /**
     * 获取请求的参数，放到log中
     *
     * @param operLog 操作日志
     * @throws Exception 异常
     */
    private void setRequestValue(JoinPoint joinPoint, OperLogEvent operLog, String[] excludeParamNames) throws Exception {
        Map<String, String> paramsMap = ServletUtils.getParamMap(ServletUtils.getRequest());
        String requestMethod = operLog.getRequestMethod();
        if (MapUtil.isEmpty(paramsMap)
            && HttpMethod.PUT.name().equals(requestMethod) || HttpMethod.POST.name().equals(requestMethod)) {
            String params = argsArrayToString(joinPoint.getArgs(), excludeParamNames);
            operLog.setOperParam(StringUtils.substring(params, 0, 2000));
        } else {
            MapUtil.removeAny(paramsMap, EXCLUDE_PROPERTIES);
            MapUtil.removeAny(paramsMap, excludeParamNames);
            operLog.setOperParam(StringUtils.substring(JsonUtils.toJsonString(paramsMap), 0, 2000));
        }
    }

    /**
     * 参数拼装
     */
    private String argsArrayToString(Object[] paramsArray, String[] excludeParamNames) {
        StringJoiner params = new StringJoiner(" ");
        if (ArrayUtil.isEmpty(paramsArray)) {
            return params.toString();
        }
        for (Object o : paramsArray) {
            if (ObjectUtil.isNotNull(o) && !isFilterObject(o)) {
                String str = JsonUtils.toJsonString(o);
                Dict dict = JsonUtils.parseMap(str);
                if (MapUtil.isNotEmpty(dict)) {
                    MapUtil.removeAny(dict, EXCLUDE_PROPERTIES);
                    MapUtil.removeAny(dict, excludeParamNames);
                    str = JsonUtils.toJsonString(dict);
                }
                params.add(str);
            }
        }
        return params.toString();
    }

    /**
     * 判断是否需要过滤的对象。
     *
     * @param o 对象信息。
     * @return 如果是需要过滤的对象，则返回true；否则返回false。
     */
    @SuppressWarnings("rawtypes")
    public boolean isFilterObject(final Object o) {
        Class<?> clazz = o.getClass();
        if (clazz.isArray()) {
            return MultipartFile.class.isAssignableFrom(clazz.getComponentType());
        } else if (Collection.class.isAssignableFrom(clazz)) {
            Collection collection = (Collection) o;
            for (Object value : collection) {
                return value instanceof MultipartFile;
            }
        } else if (Map.class.isAssignableFrom(clazz)) {
            Map map = (Map) o;
            for (Object value : map.values()) {
                return value instanceof MultipartFile;
            }
        }
        return o instanceof MultipartFile || o instanceof HttpServletRequest || o instanceof HttpServletResponse
            || o instanceof BindingResult;
    }

    /**
     * 获取BO实体类
     */
    private Object extractEntity(JoinPoint joinPoint) {
        return Arrays.stream(joinPoint.getArgs())
            .filter(arg -> !isPrimitive(arg.getClass()))
            .findFirst()
            .orElse(null);
    }


    /**
     * 获取实体类的主键值
     */
    private <T> Object getEntityId(T entity){
        if (entity == null) return null;

        try {
            // 优先检查常见ID字段名
            String[] commonIdFields = {"id", "Id", "ID"};
            for (String fieldName : commonIdFields) {
                try {
                    Field field = entity.getClass().getDeclaredField(fieldName);
                    field.setAccessible(true);
                    Object value = field.get(entity);  // 直接返回Object类型
                    if (value != null) return value;   // 取到主键值立即返回
                } catch (Exception ignored) {}
            }

            // 后缀匹配模式（不区分大小写）
            for (Field field : entity.getClass().getDeclaredFields()) {
                String fieldName = field.getName();
                if (!"serialVersionUID".equals(fieldName) && fieldName.toLowerCase().endsWith("id")) {
                    try {
                        field.setAccessible(true);
                        Object value = field.get(entity);
                        if (value != null) return value;
                    } catch (Exception ignored) {}
                }
            }
            return null;
        } catch (Exception e) {
            log.warn("获取实体主键失败", e);
            return null;
        }
    }

    /**
     * 获取实体对应的 Mapper
     */
    private <T> Object getMapperForEntity(T entity) {
        String entitySimpleName = entity.getClass().getSimpleName().replace("Bo", "");
        // 常见的 Mapper 命名规则
        String[] mapperNamePatterns = {
            StringUtils.uncapitalize(entitySimpleName) + "Mapper", // userMapper
            entitySimpleName + "Mapper", // UserMapper
            "I" + entitySimpleName + "Mapper", // IUserMapper
            entitySimpleName + "Dao" // UserDao
        };

        for (String mapperName : mapperNamePatterns) {
            try {
                return applicationContext.getBean(mapperName);
            } catch (Exception e) {
                // 继续尝试下一个命名模式
            }
        }

        log.warn("未找到实体 {} 对应的 Mapper", entitySimpleName);
        return null;
    }

    /**
     * 查询数据库中的实体
     */
    @SuppressWarnings("unchecked")
    private <T> T queryDatabaseEntity(Object mapper, Object id, Class<T> entityClass) {
        try {
            // 尝试调用 selectById 方法
            Method selectByIdMethod = mapper.getClass().getMethod("selectById", Serializable.class);
            return (T) selectByIdMethod.invoke(mapper, id);

        } catch (NoSuchMethodException e) {
            // 尝试其他常见查询方法
            return tryAlternativeQueryMethods(mapper, id, entityClass);
        } catch (Exception e) {
            log.warn("调用 Mapper 方法失败", e);
            return null;
        }
    }

    /**
     * 尝试其他查询方法
     */
    @SuppressWarnings("unchecked")
    private <T> T tryAlternativeQueryMethods(Object mapper, Object id, Class<T> entityClass) {
        String[] queryMethods = {"findById", "getById", "selectByPrimaryKey", "queryById"};

        for (String methodName : queryMethods) {
            try {
                Method method = mapper.getClass().getMethod(methodName, Serializable.class);
                return (T) method.invoke(mapper, id);
            } catch (Exception e) {
                // 继续尝试下一个方法
            }
        }
        return null;
    }

    /**
     * 获取实体的标识字段中文注解
     */
    public String getDocumentNumber(Object entity) {
        if (entity == null) {
            return null;
        }

        try {
            Field documentNumberField = findDocumentNumberField(entity.getClass());
            if (documentNumberField != null) {
                documentNumberField.setAccessible(true);
                Object value = documentNumberField.get(entity);
                return value != null ? value.toString() : null;
            }
        } catch (Exception e) {
            log.warn("获取标识字段中文注解失败: {}", e.getMessage());
        }

        return null;
    }


    /**
     * 查找标识字段
     */
    private Field findDocumentNumberField(Class<?> entityClass) {
        List<Field> documentNumberFields = new ArrayList<>();

        // 遍历所有字段，查找带有@DocumentNumber注解的字段
        Field[] fields = entityClass.getDeclaredFields();
        for (Field field : fields) {
            if (field.isAnnotationPresent(DocumentNumber.class)) {
                documentNumberFields.add(field);
            }
        }

        if (documentNumberFields.isEmpty()) {
            log.debug("实体类 {} 未找到@DocumentNumber注解的字段", entityClass.getSimpleName());
            return null;
        }

        // 如果找到多个，根据order排序，取第一个
        if (documentNumberFields.size() > 1) {
            documentNumberFields.sort((f1, f2) -> {
                int order1 = f1.getAnnotation(DocumentNumber.class).order();
                int order2 = f2.getAnnotation(DocumentNumber.class).order();
                return Integer.compare(order1, order2);
            });
        }

        return documentNumberFields.get(0);
    }

    /**
     * 提取删除操作的ID
     */
    private Object extractDeleteId(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();

        // 1.只有一个参数，直接作为ID
        if (args.length == 1) {
            Object arg = args[0];
            if (arg instanceof Long[]) {
                Long[] longArray = (Long[]) arg;
                log.debug("检测到Long数组，长度: {}", longArray.length);

                if (longArray.length > 0) {
                    return longArray[0]; // 取第一个元素
                } else {
                    log.warn("Long数组为空");
                    return null;
                }
            }
        }

        // 2. 根据方法名推断
        String methodName = method.getName();
        if (methodName.startsWith("delete") || methodName.startsWith("remove")) {
            // 通常第一个参数是ID
            if (args.length > 0 && isIdType(args[0])) {
                return args[0];
            }
        }

        // 3. 查找ID类型的参数
        for (Object arg : args) {
            if (isIdType(arg)) {
                return arg;
            }
        }

        // 5. 从参数名推断（包含"id"的参数）
        return extractIdFromParamNames(joinPoint);
    }

    /**
     * 从参数名中推断ID
     */
    private Object extractIdFromParamNames(JoinPoint joinPoint) {
        try {
            Method method = ((MethodSignature) joinPoint.getSignature()).getMethod();
            Parameter[] parameters = method.getParameters();
            Object[] args = joinPoint.getArgs();

            for (int i = 0; i < parameters.length; i++) {
                String paramName = parameters[i].getName().toLowerCase();
                if ((paramName.contains("id") || paramName.contains("key")) &&
                    isIdType(args[i])) {
                    return args[i];
                }
            }
        } catch (Exception e) {
            log.debug("从参数名推断ID失败", e);
        }
        return null;
    }


    private boolean isIdType(Object obj) {
        if (obj == null) return false;
        return obj instanceof Long || obj instanceof String ||
            obj instanceof Integer || obj instanceof Long;
    }


    /**
     * 确定实体类
     */
    private Class<?> determineEntityClass(JoinPoint joinPoint) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String methodName = signature.getMethod().getName();
        String className = signature.getDeclaringType().getSimpleName();
        Class<?> entityClass = null;

        // 1. 根据方法名推断
        entityClass = inferEntityClassFromMethodName(methodName);
        if (entityClass != null) {
            return entityClass;
        }

        // 2. 根据类名推断（如UserService -> User）
        entityClass = inferEntityClassFromClassName(className);
        if (entityClass != null) {
            return entityClass;
        }

        return entityClass;
    }

    /**
     * 根据方法名推断实体类
     */
    private Class<?> inferEntityClassFromMethodName(String methodName) {
        // 删除方法名模式
        Map<String, String> methodPatterns = new HashMap<>();
        methodPatterns.put("delete", "");
        methodPatterns.put("remove", "");
        methodPatterns.put("del", "");

        for (Map.Entry<String, String> entry : methodPatterns.entrySet()) {
            if (methodName.startsWith(entry.getKey())) {
                String entityName = methodName.substring(entry.getKey().length());
                if (!entityName.isEmpty()) {
                    return resolveEntityClass(entityName);
                }
            }
        }

        return null;
    }

    /**
     * 根据类名推断实体类
     */
    private Class<?> inferEntityClassFromClassName(String className) {
        // Service类名模式：UserService -> User
        if (className.endsWith("Service") || className.endsWith("ServiceImpl")) {
            String entityName = className.replace("Service", "").replace("Impl", "");
            return resolveEntityClass(entityName);
        }

        // Controller类名模式：UserController -> User
        if (className.endsWith("Controller")) {
            String entityName = className.replace("Controller", "");
            return resolveEntityClass(entityName);
        }

        return null;
    }

    /**
     * 解析实体类
     */
    private Class<?> resolveEntityClass(String entityName) {
        if (StringUtils.isBlank(entityName)) {
            return null;
        }

        // 常见的实体类包路径（根据项目结构调整）
        String[] basePackages = {
            "org.dromara.system.domain"
        };

        for (String basePackage : basePackages) {
            try {
                String fullClassName = basePackage + "." + entityName;
                Class<?> clazz = Class.forName(fullClassName);
                if (isEntityClass(clazz)) {
                    return clazz;
                }
            } catch (Exception e) {
                continue;
            }
        }

        return null;
    }

    private boolean isEntityClass(Class<?> clazz) {
        if (clazz == null) return false;

        // 简单的实体类判断
        try {
            clazz.getMethod("getId");
            return true;
        } catch (NoSuchMethodException e) {
            return false;
        }
    }


    /**
     * 获取删除实体对应的 Mapper
     */
    private <T> Object getDeleteMapperForEntity(String entitySimpleName) {
        // 常见的 Mapper 命名规则
        String[] mapperNamePatterns = {
            StringUtils.uncapitalize(entitySimpleName) + "Mapper", // userMapper
            entitySimpleName + "Mapper", // UserMapper
            "I" + entitySimpleName + "Mapper", // IUserMapper
            entitySimpleName + "Dao" // UserDao
        };

        for (String mapperName : mapperNamePatterns) {
            try {
                return applicationContext.getBean(mapperName);
            } catch (Exception e) {
                // 继续尝试下一个命名模式
            }
        }

        log.warn("未找到实体 {} 对应的 Mapper", entitySimpleName);
        return null;
    }

    /**
     * 提取导入文件名
     */

    public String extractMultipartFilename(Object arg) {
        if (arg == null) return "未知文件";

        try {
            // 优先作为 MultipartFile 处理
            if (arg instanceof MultipartFile) {
                MultipartFile file = (MultipartFile) arg;
                String originalFilename = file.getOriginalFilename();
                if (originalFilename != null && !originalFilename.trim().isEmpty()) {
                    return originalFilename;
                }
                return file.getName(); // 退回使用表单字段名
            }

            /*// 如果是 Part 对象
            if (arg instanceof Part) {
                Part part = (Part) arg;
                try {
                    // Servlet 3.1+ 方法
                    Method getSubmittedFileName = part.getClass().getMethod("getSubmittedFileName");
                    String filename = (String) getSubmittedFileName.invoke(part);
                    if (filename != null) return filename;
                } catch (NoSuchMethodException e) {
                    // 使用 Content-Disposition 解析
                    String contentDisposition = part.getHeader("Content-Disposition");
                    if (contentDisposition != null) {
                        return extractFilenameFromContentDisposition(contentDisposition);
                    }
                }
            }*/

            // 通过反射获取字段（备用方案）
            return extractFilenameByReflection(arg);

        } catch (Exception e) {
            log.warn("提取文件名失败: {}", e.getMessage());
            return "未知文件";
        }
    }



    /**
     * 反射获取字段值
     */
    private String extractFilenameByReflection(Object arg) {
        String[] fieldNames = {"originalFilename", "filename", "name"};
        for (String fieldName : fieldNames) {
            try {
                Field field = arg.getClass().getDeclaredField(fieldName);
                field.setAccessible(true);
                Object value = field.get(arg);
                if (value != null) {
                    String filename = value.toString();
                    if (!filename.trim().isEmpty()) {
                        return filename;
                    }
                }
            } catch (Exception e) {
                // 继续尝试下一个字段
                continue;
            }
        }
        return "未知文件";
    }
}
