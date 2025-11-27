package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.redis.utils.RedisUtils;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.IeProducttaxrate;
import org.dromara.system.domain.IeVendorspending;
import org.dromara.system.domain.SysCusHsCode;
import org.dromara.system.domain.bo.IeProducttaxrateBo;
import org.dromara.system.domain.vo.IeProducttaxrateVo;
import org.dromara.system.domain.vo.IeVendorspendingVo;
import org.dromara.system.mapper.HrEmployeexMapper;
import org.dromara.system.mapper.IeProducttaxrateMapper;
import org.dromara.system.mapper.SysCusHsCodeMapper;
import org.dromara.system.service.IIeProducttaxrateService;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IeProductsBo;
import org.dromara.system.domain.vo.IeProductsVo;
import org.dromara.system.domain.IeProducts;
import org.dromara.system.mapper.IeProductsMapper;
import org.dromara.system.service.IIeProductsService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.TimeUnit;

/**
 * 商品库Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-13
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeProductsServiceImpl extends ServiceImpl<IeProductsMapper, IeProducts> implements IIeProductsService {

    private final IeProductsMapper baseMapper;
    private final IeProducttaxrateMapper producttaxrateMapper;
    private final SysCusHsCodeMapper sysCusHsCodeMapper;
    private final HrEmployeexMapper hrEmployeexMapper;
    private final IIeProducttaxrateService ieProducttaxrateService;
    private final RedissonClient redissonClient;

    /**
     * 查询商品库
     *
     * @param PdtID 主键
     * @return 商品库
     */
    @Override
    public IeProductsVo queryById(Long PdtID) {

        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(-1);
        LambdaQueryWrapper<IeProducts> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeProducts::getPdtID, PdtID);
        Page<IeProductsVo> result = baseMapper.selectVoPageEx(pageQuery.build(), lqw);
        System.out.println(JSON.toJSONString(result.getRecords().get(0)));

        return result.getRecords().get(0);

    }
    /**
     * 分页查询商品库列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品库分页列表
     */
    @Override
    public TableDataInfo<IeProductsVo> queryPageList(IeProductsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeProducts> lqw = buildQueryWrapper(bo);
        Page<IeProductsVo> result = baseMapper.selectVoPageEx(pageQuery.build(),  lqw);
        List<IeProductsVo> listre = result.getRecords();

        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);

    }

    /**
     * 查询符合条件的商品库列表
     *
     * @param bo 查询条件
     * @return 商品库列表
     */
    @Override
    public List<IeProductsVo> queryList(IeProductsBo bo) {
        LambdaQueryWrapper<IeProducts> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeProducts> buildQueryWrapper(IeProductsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeProducts> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPdtID() != null, IeProducts::getPdtID, bo.getPdtID());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtNo1()), IeProducts::getPdtNo1, bo.getPdtNo1());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtcodeC()), IeProducts::getPdtcodeC, bo.getPdtcodeC());
        lqw.like(StringUtils.isNotBlank(bo.getPdtNameE()), IeProducts::getPdtNameE, bo.getPdtNameE());
        lqw.like(StringUtils.isNotBlank(bo.getPdtNameC()), IeProducts::getPdtNameC, bo.getPdtNameC());
        lqw.like(StringUtils.isNotBlank(bo.getSpecificationE()), IeProducts::getSpecificationE, bo.getSpecificationE());
        lqw.like(StringUtils.isNotBlank(bo.getSpecificationC()), IeProducts::getSpecificationC, bo.getSpecificationC());

        if (bo.getAtr() != null) {
            lqw.apply("CAST(atr AS VARCHAR) LIKE {0}", "%" + bo.getAtr() + "%");
        }
        if (bo.getDtra() != null) {
            lqw.apply("CAST(dtra AS VARCHAR) LIKE {0}", "%" + bo.getDtra() + "%");
        }
        if (bo.getTrc() != null) {
            lqw.apply("CAST(trc AS VARCHAR) LIKE {0}", "%" + bo.getTrc() + "%");
        }
        if (bo.getTrcst() != null) {
            lqw.apply("CAST(trcst AS VARCHAR) LIKE {0}", "%" + bo.getTrcst() + "%");
        }
        if (bo.getDtrc() != null) {
            lqw.apply("CAST(dtrc AS VARCHAR) LIKE {0}", "%" + bo.getDtrc() + "%");
        }

        lqw.eq(StringUtils.isNotBlank(bo.getUOM()), IeProducts::getUOM, bo.getUOM());
        lqw.eq(bo.getAmountPs() != null, IeProducts::getAmountPs, bo.getAmountPs());
        lqw.eq(StringUtils.isNotBlank(bo.getUOM1()), IeProducts::getUOM1, bo.getUOM1());
        lqw.eq(bo.getEmpid() != null, IeProducts::getEmpid, bo.getEmpid());
        lqw.eq(bo.getMngid() != null, IeProducts::getMngid, bo.getMngid());
        lqw.eq(bo.getEmployeeID() != null, IeProducts::getEmployeeID, bo.getEmployeeID());
        lqw.eq(StringUtils.isNotBlank(bo.getImpExp()), IeProducts::getImpExp, bo.getImpExp());
        lqw.eq(bo.getDeptId() != null, IeProducts::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getUseFlag()), IeProducts::getUseFlag, bo.getUseFlag());
        return lqw;
    }

    /**
     * 新增商品库
     *
     * @param bo 商品库
     * @return 是否新增成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean insertByBo(IeProductsBo bo) {
        // ① 赋值
        IeProducts add = MapstructUtils.convert(bo, IeProducts.class);

        // ② 业务校验 & 初始化（这里会生成公司号、校验HS、填充默认字段等）
        validEntityBeforeSave(add);

        // ③ 插入（并发兜底：若撞唯一键，重新取号再插一次）
        try {
            baseMapper.insert(add);
        } catch (DuplicateKeyException e) {
            // 发生并发撞号，重新取号再试一次
            String hsFull = add.getPdtcodeC().trim();
            String hsPrefix = hsFull.substring(0, 10);
            add.setPdtNo1(nextCompanyNoWithHyphenSafe(hsPrefix));
            baseMapper.insert(add);
        }

        // ④ 回填主键
        bo.setPdtID(add.getPdtID());

        // ⑤ 税率处理（保持你原逻辑）
        String hsFull = add.getPdtcodeC().trim();
        String hsPrefix = hsFull.substring(0, 10);

        IeProducttaxrate finalRate = new IeProducttaxrate();
        finalRate.setPdtid(add.getPdtID());

        SysCusHsCode hsCodeEntity = sysCusHsCodeMapper.selectOne(
            Wrappers.lambdaQuery(SysCusHsCode.class)
                .eq(SysCusHsCode::getHscode, hsPrefix)
        );
//        if (hsCodeEntity != null) {
//            finalRate.setDtra(safeParseRate(hsCodeEntity.getExReturnRate()));
//            finalRate.setAtr(safeParseRate(hsCodeEntity.getExTaxRate()));
//            finalRate.setTrc(safeParseRate(hsCodeEntity.getImConsumeRate()));
//            finalRate.setTrcst(safeParseRate(hsCodeEntity.getImTaxRate()));
//            finalRate.setDtrc(safeParseRate(hsCodeEntity.getImConsumeRate()));
//
//        }

        if (bo.getTaxRate() != null) {
            var r = bo.getTaxRate();
            if (r.getDtra()  != null) finalRate.setDtra(r.getDtra());
            if (r.getDtrc()  != null) finalRate.setDtrc(r.getDtrc());
            if (r.getAtr()   != null) finalRate.setAtr(r.getAtr());
            if (r.getTrc()   != null) finalRate.setTrc(r.getTrc());
            if (r.getTrcst() != null) finalRate.setTrcst(r.getTrcst());
        }

        boolean allNull =
            finalRate.getDtra()==null && finalRate.getDtrc()==null &&
                finalRate.getAtr()==null  && finalRate.getTrc()==null &&
                finalRate.getTrcst()==null;

        if (!allNull) {
            IeProducttaxrate exists = producttaxrateMapper.selectOne(
                Wrappers.<IeProducttaxrate>lambdaQuery().eq(IeProducttaxrate::getPdtid, add.getPdtID())
            );
            if (exists == null) {
//                producttaxrateMapper.insert(finalRate);
                producttaxrateMapper.insertSelective(finalRate);
            } else {
                producttaxrateMapper.update(finalRate,
                    Wrappers.<IeProducttaxrate>lambdaUpdate().eq(IeProducttaxrate::getPdtid, add.getPdtID()));
            }
        }

        return true;

    }

    /**
     * 修改商品库
     * @return 是否修改成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public IeProductsBo updateByBo(JSONObject param) {
        IeProductsBo bo = BeanUtil.toBean(param.get("IeProducts"), IeProductsBo.class);
        if (bo == null) throw new IllegalArgumentException("缺少 IeProducts 对象");

        // 兼容 PdtID / pdtID
        if (bo.getPdtID() == null) {
            JSONObject jp = param.getJSONObject("IeProducts");
            Long pid = jp != null ? (jp.getLong("PdtID") != null ? jp.getLong("PdtID") : jp.getLong("pdtID")) : null;
            if (pid != null) bo.setPdtID(pid);
        }
        if (bo.getPdtID() == null) throw new IllegalArgumentException("缺少商品主键 pdtID");

        // 2) 读取旧数据
        IeProducts old = baseMapper.selectById(bo.getPdtID());
        if (old == null) throw new ServiceException("商品不存在或已被删除");

        // 3) 映射为实体并锁死只读字段（公司号、HS 前10位）
        IeProducts update = MapstructUtils.convert(bo, IeProducts.class);

        // 3.1 公司商品号不允许修改
        if (StringUtils.isNotBlank(old.getPdtNo1())
            && !StringUtils.equals(old.getPdtNo1(), update.getPdtNo1())) {
            throw new ServiceException("公司商品号已生成且不可修改，如需调整请联系管理员处理");
        }

        // 3.2 HS 前10位不允许修改（前缀不一致直接报错）
        String oldHs = StringUtils.defaultString(old.getPdtcodeC(), "");
        String newHs = StringUtils.defaultString(update.getPdtcodeC(), oldHs);
        String oldPrefix = oldHs.length() >= 10 ? oldHs.substring(0, 10) : oldHs;
        String newPrefix = newHs.length() >= 10 ? newHs.substring(0, 10) : newHs;
        if (!StringUtils.equals(oldPrefix, newPrefix)) {
            throw new ServiceException("海关编码已锁定且不可修改，如需调整请联系管理员处理");
        }

        // 强制回填只读字段，避免被覆盖
        update.setPdtNo1(old.getPdtNo1());
        update.setPdtcodeC(old.getPdtcodeC());

        // 4) 修改场景的业务校验（必填、枚举、部门/用标志兜底、公司号唯一性（排除自身））
        validBeforeUpdateCommon(update);

        // 5) 更新主表
        baseMapper.updateById(update);

        // 6) 税率 upsert（可选，前端传了才处理）
        JSONObject jt = param.getJSONObject("IeProducttaxrate");
        if (jt != null) {
            IeProducttaxrateBo rateBo = BeanUtil.toBean(jt, IeProducttaxrateBo.class);
            rateBo.setPdtid(update.getPdtID());

            IeProducttaxrate entity = MapstructUtils.convert(rateBo, IeProducttaxrate.class);
            // 6.0 税率处理
            entity.setDtra(formatRateForSave(entity.getDtra()));
            entity.setDtrc(formatRateForSave(entity.getDtrc()));
            entity.setAtr(formatRateForSave(entity.getAtr()));
            entity.setTrc(formatRateForSave(entity.getTrc()));
            entity.setTrcst(formatRateForSave(entity.getTrcst()));
            IeProducttaxrate exists = producttaxrateMapper.selectOne(
                Wrappers.<IeProducttaxrate>lambdaQuery().eq(IeProducttaxrate::getPdtid, update.getPdtID())
            );
            if (exists == null) {
                producttaxrateMapper.insert(entity);
            } else {
                // 6.1 覆盖
                producttaxrateMapper.update(entity,
                    Wrappers.<IeProducttaxrate>lambdaUpdate().eq(IeProducttaxrate::getPdtid, update.getPdtID()));
            }
        }

        IeProducts fresh = baseMapper.selectById(update.getPdtID());
        IeProductsBo result = BeanUtil.copyProperties(fresh, IeProductsBo.class);
        return result;
    }

    /**

     * 保存前的数据校验
     * 回填税率
     */
    private void validEntityBeforeSave(IeProducts entity){
        //TODO 做一些数据校验,如唯一约束1
        boolean isInsert = entity.getPdtID() == null;//
        if (StringUtils.isBlank(entity.getPdtcodeC()) ||
            StringUtils.isBlank(entity.getPdtNameC()) ||
            StringUtils.isBlank(entity.getPdtNameE()) ||
            StringUtils.isBlank(entity.getImpExp())) {
            throw new IllegalArgumentException("海关商品代码、中文名、英文名、进出口类型不能为空");
        }
        if (StringUtils.isBlank(entity.getUOM())) {
            throw new IllegalArgumentException("销售单位不能为空");
        }
        if (StringUtils.isBlank(entity.getUOM1())) {
            throw new IllegalArgumentException("包装单位不能为空");
        }
        if (entity.getEmployeeID() == null) {
            throw new IllegalArgumentException("业务员不能为空");
        }
        // 1) 输入
        entity.setImpExp(normalizeImpExp(entity.getImpExp()));

        // --- HS 长度与存在性校验（sys_cus_hs_code.hscode）---
        String hsFull = entity.getPdtcodeC().trim();
        if (hsFull.length() < 10) throw new IllegalArgumentException("海关商品代码，长度不足10位");
        String hsPrefix = hsFull.substring(0, 10);
        LambdaQueryWrapper<SysCusHsCode> sysCusHsCodeLambdaQueryWrapper = Wrappers.lambdaQuery(SysCusHsCode.class);
        sysCusHsCodeLambdaQueryWrapper.eq(SysCusHsCode::getHscode, hsPrefix);
        Long count = sysCusHsCodeMapper.selectCount(sysCusHsCodeLambdaQueryWrapper);
        if (ObjectUtil.equals(0, count)) {
            throw new IllegalArgumentException("海关编码不存在，请从【海关HS编码】选择");
        }
        if (isInsert) {
            entity.setPdtNo1(nextCompanyNoWithHyphenSafe(hsPrefix));
        } else {
            if (StringUtils.isNotBlank(entity.getPdtNo1())) {
                boolean exists = baseMapper.exists(
                    Wrappers.<IeProducts>lambdaQuery()
                        .eq(IeProducts::getPdtNo1, entity.getPdtNo1())
                        .ne(IeProducts::getPdtID, entity.getPdtID())
                );
                if (exists) {
                    throw new IllegalArgumentException("公司商品号已存在，请重试");
                }
            }
        }


        // 5) 录入人/管理员：默认当前登录人
        Long loginEmpId = LoginHelper.getLoginUser().getEmployeeid();
        if (isInsert) {
            entity.setEmpid(loginEmpId); // 录入人
            entity.setMngid(loginEmpId); // 管理员
        }
        //根据登陆人获取部门ID
        if (entity.getDeptId() == null) {
            Long deptIdFromSales = hrEmployeexMapper.selectDeptIdByEmployeeId(entity.getEmployeeID());
            if (deptIdFromSales != null) {
                entity.setDeptId(deptIdFromSales);
            } else {
                entity.setDeptId(LoginHelper.getLoginUser().getDeptId());
            }
        }
        // 7) 默认正常
        if (entity.getUseFlag() == null) {
            entity.setUseFlag("N");
        }


    }

    /**
     * 校验并批量删除商品库信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        // TODO 做一些业务上的校验,判断是否需要校验
        if(isValid) {
        }
        if (ids != null && !ids.isEmpty()) {
            producttaxrateMapper.delete(
                Wrappers.<IeProducttaxrate>lambdaQuery()
                    .in(IeProducttaxrate::getPdtid, ids)
            );
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
     * 根据商品编码查询商品税率
     * @param pdtcodeC 商品编码
     * @return
     */
    @Override
    public IeProducttaxrateVo getTaxrateByHsCode(String pdtcodeC) {
        if (StringUtils.isBlank(pdtcodeC)) {
            return null;
        }
        String hs = pdtcodeC.trim();
        String key = hs.length() >= 10 ? hs.substring(0, 10) : hs; // 规整为前10位
        var rate = producttaxrateMapper.selectTaxRateByHsCode(key);
        return MapstructUtils.convert(rate, IeProducttaxrateVo.class);

    }

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param IeProductsBos
     * @return
    */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean insertBatch(List<IeProductsBo> IeProductsBos) {
        // 获取 Redisson 客户端
        RedissonClient redissonClient = RedisUtils.getClient();
        // 定义锁 key，可以根据业务调整
        String lockKey = "insertBatch:ieProducts";
        RLock lock = redissonClient.getLock(lockKey);

        boolean isLocked = false;
        try {
            // 最多等待 100 秒，上锁后 30 秒自动释放
            isLocked = lock.tryLock(100, 30, TimeUnit.SECONDS);
            if (!isLocked) {
                throw new ServiceException("系统繁忙，请稍后重试");
            }

            // 执行加锁后的业务逻辑
            List<IeProducts> ieProductsList = BeanUtil.copyToList(IeProductsBos, IeProducts.class);
            return baseMapper.saveBatchCom(ieProductsList);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ServiceException("获取锁失败，线程中断", e);
        } finally {
            // 确保释放锁
            if (isLocked && lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
    }

    /**
     * 新增
     *
     * @param param
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public IeProductsBo add(JSONObject param) {
        IeProductsBo ieProducts = BeanUtil.toBean(param.get("IeProducts"), IeProductsBo.class);
        IeProducttaxrateBo ieProducttaxrate = BeanUtil.toBean(param.get("IeProducttaxrate"), IeProducttaxrateBo.class);
        //处理流程。。。。。。
        ieProducts.setTaxRate(ieProducttaxrate);
        this.insertByBo(ieProducts);

        ieProducttaxrate.setPdtid(ieProducts.getPdtID());

        return ieProducts;
    }

    /**
     * 生成公司商品号
     * @param hsPrefix
     * @return
     */
    private String nextCompanyNoWithHyphen(String hsPrefix) {

        String maxNo = baseMapper.selectMaxPdtno1ByPdtcode(hsPrefix);
        int nextSeq = 1;

        if (maxNo != null && maxNo.length() > 10) {
            String seqPart = maxNo.replace("-", "").substring(10);
            nextSeq = Integer.parseInt(seqPart) + 1;
        }
        return hsPrefix + "-" + String.format("%03d", nextSeq);
    }

    /**
     * 把显示值映射成枚举 E/I/B，并校验非法输入
     */
    private String normalizeImpExp(String v){
        if (StringUtils.isBlank(v)) return v;
        v = v.trim();
        // 前端可能传中文：
        if ("出口".equals(v)) return "E";
        if ("进口".equals(v)) return "I";
        if ("进出口".equals(v)) return "B";
        // 或者本来就是枚举
        if ("E".equalsIgnoreCase(v) || "I".equalsIgnoreCase(v) || "B".equalsIgnoreCase(v)) {
            return v.toUpperCase();
        }
        throw new IllegalArgumentException("进出口类型非法，只能为 （出口/进口/进出口）");
    }

    /**
     * 更新前的通用校验
     * @param entity
     */
    private void validBeforeUpdateCommon(IeProducts entity) {
        if (entity.getPdtNameC() == null || entity.getPdtNameE() == null || entity.getImpExp() == null) {
            throw new IllegalArgumentException("中文名、英文名、进出口类型不能为空");
        }
        if (entity.getEmployeeID() == null) throw new IllegalArgumentException("业务员不能为空");
        entity.setImpExp(normalizeImpExp(entity.getImpExp()));
        if (StringUtils.isBlank(entity.getUOM())) {
            throw new IllegalArgumentException("销售单位不能为空");
        }

        if (StringUtils.isBlank(entity.getUOM1())) {
            throw new IllegalArgumentException("包装单位不能为空");
        }
        if (entity.getMngid() == null) {
            entity.setMngid(LoginHelper.getLoginUser().getEmployeeid());}
        if (entity.getDeptId() == null) entity.setDeptId(LoginHelper.getLoginUser().getDeptId());
        if (entity.getUseFlag() == null) entity.setUseFlag("N");
    }

    /**
     * 转换字符串为 BigDecimal
     * @param val
     * @return
     */
    private BigDecimal safeParseRate(Object val) {
        if (val == null) return null;
        try {
            String str = val.toString().trim();
            if (str.endsWith("%")) {
                str = str.substring(0, str.length() - 1);
                return new BigDecimal(str).divide(BigDecimal.valueOf(100));
            }
            return new BigDecimal(str);
        } catch (Exception e) {
            throw new ServiceException("税率格式错误：" + val);
        }
    }

    /**
     * 输入 17（百分比），返回 0.17
     * @param val
     * @return
     */
    private BigDecimal formatRateForSave(BigDecimal val) {
        if (val == null) return null;
        if (val.compareTo(BigDecimal.ONE) > 0) {
            // 前端传 17（百分比），转为 0.17
            return val.divide(BigDecimal.valueOf(100));
        }
        return val; // 小于 1 的直接用
    }


    /**
      * 线程安全的生成公司商品号
    */
    private String nextCompanyNoWithHyphenSafe(String hsPrefix) {
        String lockKey = "ie:pdtno1:" + hsPrefix;
        RLock lock = redissonClient.getLock(lockKey);
        boolean locked = false;
        try {
            locked = lock.tryLock(10, 5, TimeUnit.SECONDS);
            if (!locked) {
                throw new ServiceException("系统繁忙，请稍后重试");
            }
            String maxNo = baseMapper.selectMaxPdtno1ByPdtcode(hsPrefix);
            int nextSeq = 1;
            if (maxNo != null && maxNo.length() > 10) {
                String seqPart = maxNo.replace("-", "").substring(10);
                nextSeq = Integer.parseInt(seqPart) + 1;
            }
            return hsPrefix + "-" + String.format("%03d", nextSeq);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ServiceException("系统繁忙，请稍后重试");
        } finally {
            if (locked && lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
    }




}
