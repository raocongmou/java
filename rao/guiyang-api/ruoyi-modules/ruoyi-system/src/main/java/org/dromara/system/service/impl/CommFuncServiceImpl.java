package org.dromara.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.TypeReference;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.mapping.ParameterMapping;
import org.apache.ibatis.reflection.MetaObject;
import org.apache.ibatis.session.Configuration;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.system.domain.IeSysIniquery;
import org.dromara.system.mapper.CommFuncMapper;
import org.dromara.system.mapper.IeSysIniqueryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

@RequiredArgsConstructor
@Service
@DS("kingbase")
public class CommFuncServiceImpl {

    private final CommFuncMapper baseMapper;

    /**
     * 获取下一个可用的主键值
     *
     * @param sequencename 对象
     * @return
     */
    public Object getNextObjid(String sequencename) {
        HashMap<String, Object> params = new HashMap<>();
        params.put("sequencename", sequencename);
        params.put("outStr", "");
//        HashMap<String, Object> spgeneratesequence = baseMapper.spgeneratesequence(sequencename);
         baseMapper.spgeneratesequence(params);
//        ArrayList<Object> objects = CollUtil.newArrayList(spgeneratesequence.values());
        return params.get("outStr").toString();
    }

    /**
     * 获取下一个可用的编号
     */
    public Object getNextObjno(String objectno, String param) {
        HashMap<String, Object> params = new HashMap<>();
        params.put("objectno", objectno);
        params.put("parm", param);
        params.put("docno", "");
        params.put("msg", "");
        HashMap<String, Object> spgeneratesequence = baseMapper.pgeneratedocno(params);
//        ArrayList<Object> objects = CollUtil.newArrayList(spgeneratesequence.values());
        return spgeneratesequence.get("var_docno");
    }

    /**
     * 批量获取 主键值
     *
     * @param sequencename 对象
     * @param count        个数
     * @return
     */

    public List<Integer> getNextObjidList(String sequencename, int count) {
        HashMap<String, Object> remap = MapUtil.newHashMap();
        remap.put("sequencename", sequencename);
        remap.put("count", count);
        remap.put("start", 0);
        remap.put("end", 1);
        remap.put("step", 1);
        baseMapper.spgeneratesequences(remap);
        int[] range = ArrayUtil.range(Convert.toInt(remap.get("start")), Convert.toInt(remap.get("end")) + 1, Convert.toInt(remap.get("step")));
        return Convert.convert(new TypeReference<List<Integer>>() {
        }, range);
    }

    /**
     * 获取客户信息
     *
     * @param userid
     * @param type
     * @return
     */

    public String getempinfo(Integer userid, String type) {
        HashMap<String, Object> getempinfo = baseMapper.getempinfo(userid, type);
        ArrayList<Object> objects = CollUtil.newArrayList(getempinfo.values());
        return (String) objects.get(0);
    }


    /**
     * 获取汇率
     *
     * @param f            标识   from  当前币种转人民币汇率   to  美元和当前币种汇率
     *                     * @return
     * @param currencycode
     * @return
     */
    public HashMap<String, Object> getExchangeRate(String f, String currencycode) {
        HashMap<String, Object> re = new HashMap<>();
        String date = DateUtil.format(DateUtil.date(), "yyyy-MM-dd");
        if (f.equals("from")) {
            re = baseMapper.getExchangeRate(currencycode, "RMB", date, 0);
        } else if (f.equals("to")) {
            re = baseMapper.getExchangeRate("USD", currencycode, date, 1);
        }

        return re;

    }


    /**
     * 根据日期获取汇率
     * @param f   标识   from  当前币种转人民币汇率   to  美元和当前币种汇率
     * @param date   日期  格式 2020-01-01
     * @param currencycode
     * @return
     */
    public HashMap<String, Object> getExchangeRateWithDate(String f,String date, String currencycode) {
        HashMap<String, Object> re = new HashMap<>();
        if (f.equals("from")) {
            re = baseMapper.getExchangeRate(currencycode, "RMB", date, 0);
        } else if (f.equals("to")) {
            re = baseMapper.getExchangeRate("USD", currencycode, date, 1);
        }

        return re;

    }

    /**
     * 获取带数据权限的查询条件
     *
     * @param objectno
     * @param userid
     * @return
     */
    public String getDatashareSyntax(String objectno, Integer userid, String coid_col, String empid_col) {
        String temp = "objectno={};access=VIEW;usertype=inner;userid={};coid_col={};empid_col={};deptid_col=";
        String exsql = StrUtil.format(temp, objectno, userid, coid_col, empid_col);
        HashMap<String, Object> datashareSyntax = baseMapper.getDatashareSyntax(exsql);
        ArrayList<Object> objects = CollUtil.newArrayList(datashareSyntax.values());
        return (String) objects.get(0);
    }

    @Autowired
    private final IeSysIniqueryMapper ieSysIniqueryMapper;

    /**
     * IE_sys_IniQuery 表中拼接的语句
     */
    public String getIniQuerySyntax1(String objectno) {
        IeSysIniquery ieSysIniquery = ieSysIniqueryMapper.selectOne(new QueryWrapper<IeSysIniquery>()
            .eq("ObjectNo", objectno).eq("WinType", "Q").select("Syntax1"));
        if (ieSysIniquery == null) {
            return "";
        }
        return ieSysIniquery.getSyntax1();
    }

    public String getIniQuerySyntax1(String objectno, String winType) {
        IeSysIniquery ieSysIniquery = ieSysIniqueryMapper.selectOne(new QueryWrapper<IeSysIniquery>()
            .eq("ObjectNo", objectno).eq("WinType", winType).select("Syntax1"));
        if (ieSysIniquery == null) {
            return "";
        }
        return ieSysIniquery.getSyntax1();
    }

    /**
     * 获取商品的税率相关信息
     *
     * @param hscode 商品海关编码
     * @param date   日期， 默认为当前日期，导入报关单的时候需要传入报关单日期
     * @param art    默认传入 13
     * @return
     */
    public LinkedHashMap<String, Object> fGetHscodeTaxrateNew(String hscode, String date, Double art) {
        return baseMapper.fGetHscodeTaxrateNew(hscode, date, art);
    }


    @Autowired
    SqlSessionFactory sqlSessionFactory;

    /**
     * 获取执行sql
     *
     * @param mapperMethod mapper的类方法完整的路径  org.dromara.system.mapper.IeInvoicesMapper.getvInvoiceList
     * @param paramMap     参数集合
     * @return
     */
    public String getExecuteSql(String mapperMethod, Object paramMap) {
        SqlSession sqlSession = sqlSessionFactory.openSession();
        Configuration configuration = sqlSession.getConfiguration();
//        String mapperMethod = "org.dromara.system.mapper.IeInvoicesMapper.getvInvoiceList";
// 获取 MappedStatement
        MappedStatement mappedStatement = configuration.getMappedStatement(mapperMethod);
// 获取 BoundSql 对象
        BoundSql boundSql = mappedStatement.getBoundSql(paramMap);
        // 带有问号占位符的 SQL 语句
        String sql = boundSql.getSql();
        // 参数信息列表
        List<ParameterMapping> paramMappings = boundSql.getParameterMappings();
        // MetaObject 是 mybatis 通过表达式取出对象内容的工具
        MetaObject metaObject = configuration.newMetaObject(paramMap);
        for (ParameterMapping p : paramMappings) {
            String paramName = p.getProperty();
            Object paramValue = metaObject.getValue(paramName);
            String value = "";
            if (paramValue instanceof String) {
                value = "'" + paramValue + "'";
            }
            if (paramValue instanceof Integer || paramValue instanceof Long) {
                value = paramValue.toString();
            } else {
                // todo 其他类型的参数的对应的拼接方式
            }
            sql = sql.replaceFirst("\\?", value);
        }
        return sql;
    }


    /**
     * 验证是否可以编辑
     */
    public boolean checkEditByAuditstatus(String Auditstatus) {
        if (StrUtil.isBlank(Auditstatus)) {
            throw new ServiceException("无效的审批标识字符串");
        }

        Auditstatus = StrUtil.trim(Auditstatus.toUpperCase());
        //拒绝字符，状态在这里面的 ，拒绝编辑
        List<String> reject = CollUtil.newArrayList("S", "UP", "U1", "Y", "Y1", "S1");
        //允许字符，状态在这里面的 ，允许编辑
        List<String> allow = CollUtil.newArrayList("D", "D1", "N", "N1", "UN", "UA", "Y2");

        if (CollUtil.contains(reject, Auditstatus)) {
            throw new ServiceException("当前审批状态无法编辑");
        }

        if (!CollUtil.contains(allow, Auditstatus)) {
            throw new ServiceException("当前审批状态不在允许范围内");
        }

        return false;

    }

}
