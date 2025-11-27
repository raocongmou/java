package org.dromara.system.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.Spgeneratesequence;

import java.util.HashMap;
import java.util.LinkedHashMap;

@Mapper
@DS("sqlserverdb")
public interface CommFuncMapper extends BaseMapper<Spgeneratesequence> {
    HashMap<String, Object> spgeneratesequence(@Param("sequencename") String sequencename);

    void spgeneratesequences(HashMap<String, Object> remap);

    HashMap<String, Object> getempinfo(@Param("empid") Integer empid, @Param("type") String type);

    HashMap<String, Object> getExchangeRate(@Param("from") String currencycode, @Param("to") String to, @Param("data") String data, @Param("flag") int flag);

    HashMap<String, Object> getDatashareSyntax(@Param("exsql") String exsql);

    HashMap<String, Object> pgeneratedocno(@Param("objectno") String objectno, @Param("param") String param);

    LinkedHashMap<String, Object> fGetHscodeTaxrateNew(@Param("hscode") String hscode, @Param("date") String date, @Param("art") Double art);

    void pUpdateDatashareExtend(@Param("var_jobparm") String var_jobparm,@Param("var_jobid") int var_jobid);
}
