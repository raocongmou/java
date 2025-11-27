package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.base.BaseException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.IeExpressRegForms;
import org.dromara.system.domain.bo.IeExpressRegFormsBo;
import org.dromara.system.domain.vo.IeExpressRegFormsVo;
import org.dromara.system.mapper.IeExpressRegFormsMapper;
import org.dromara.system.service.IIeExpressRegFormsService;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 国际快递登记Service业务层处理
 *
 * @author Xsx
 * @date 2025-02-03
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeExpressRegFormsServiceImpl extends ServiceImpl<IeExpressRegFormsMapper, IeExpressRegForms> implements IIeExpressRegFormsService {

    private final IeExpressRegFormsMapper baseMapper;
    private final CommFuncServiceImpl commFuncServiceImpl;

    /**
     * 查询国际快递登记
     *
     * @param pkid 主键
     * @return 国际快递登记
     */
    @Override
    public IeExpressRegFormsVo queryById(Long pkid){
        return baseMapper.selectVoByIdEx(pkid);
    }



    @Autowired
    private CommFuncServiceImpl commFuncServicebean;

    /**
     * 分页查询国际快递登记列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国际快递登记分页列表
     */
    @Override
    public TableDataInfo<IeExpressRegFormsVo> queryPageList(IeExpressRegFormsBo bo, PageQuery pageQuery) {
        Integer userid = Convert.toInt(LoginHelper.getLoginUser().getUserId());
        String objectno = "SU10";
        String sd01 = commFuncServicebean.getDatashareSyntax(objectno, userid, "ie_express_reg_forms.employeeid", "ie_express_reg_forms.empid");

        Map<String, Object> params = bo.getParams();


        LambdaQueryWrapper<IeExpressRegForms> lqw = buildQueryWrapper(bo);


        Page<IeExpressRegFormsVo> result = baseMapper.selectVoPageEx(pageQuery.build(), lqw, sd01);
        List<IeExpressRegFormsVo> listre = result.getRecords();

        convertData(listre);

        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的国际快递登记列表
     *
     * @param bo 查询条件
     * @return 国际快递登记列表
     */
    @Override
    public List<IeExpressRegFormsVo> queryList(IeExpressRegFormsBo bo) {
        LambdaQueryWrapper<IeExpressRegForms> lqw = buildQueryWrapper(bo);
        List<IeExpressRegFormsVo> ieExpressRegFormsVoList = baseMapper.selectExcelList(lqw);

        convertData(ieExpressRegFormsVoList);
        ieExpressRegFormsVoList.forEach(item -> {
            if (StringUtils.isNotEmpty(item.getSendtype())) {
                item.setSendtype(StringUtils.equals("Q", item.getSendtype()) ? "清关文件" : "包裹");
            }
            if (StringUtils.isNotEmpty(item.getPaytype())) {
                item.setPaytype(StringUtils.equals("Y", item.getPaytype()) ? "预付" : "到付");
            }
            if (StringUtils.isNotEmpty(item.getFeepayer())) {
                item.setFeepayer(StringUtils.equals("C", item.getFeepayer()) ? "客户承担" : "业务员承担");
            }
            if (StringUtils.isNotEmpty(item.getFeeflag())) {
                item.setFeeflag(StringUtils.equals("1", item.getFeeflag()) ? "是" : "否");
            }
        });

        return ieExpressRegFormsVoList;
    }

    private LambdaQueryWrapper<IeExpressRegForms> buildQueryWrapper(IeExpressRegFormsBo bo) {
        String tableAlias = "a";

        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeExpressRegForms> lqw = Wrappers.lambdaQuery();

        lqw.between(ObjectUtils.isNotEmpty(params.get("beginexpressdate")) && ObjectUtils.isNotEmpty(params.get("endexpressdate")),
            IeExpressRegForms::getExpressdate, params.get("beginexpressdate"), params.get("endexpressdate"));
        lqw.between(ObjectUtils.isNotEmpty(params.get("beginfeedate")) && ObjectUtils.isNotEmpty(params.get("endfeedate")),
            IeExpressRegForms::getFeedate, params.get("beginfeedate"), params.get("endfeedate"));
        lqw.between(ObjectUtils.isNotEmpty(bo.getBeginTotalfee1()) && ObjectUtils.isNotEmpty(bo.getEndTotalfee1()),
            IeExpressRegForms::getFee1, bo.getBeginTotalfee1(), bo.getEndTotalfee1());
        lqw.like(StringUtils.isNotBlank(bo.getDocno()), IeExpressRegForms::getDocno, bo.getDocno());
        lqw.like(StringUtils.isNotBlank(bo.getConamejc()), IeExpressRegForms::getConamejc, bo.getConamejc());
        lqw.like(StringUtils.isNotBlank(bo.getInvoiceno()), IeExpressRegForms::getInvoiceno, bo.getInvoiceno());
        lqw.like(StringUtils.isNotBlank(bo.getExpressno()), IeExpressRegForms::getExpressno, bo.getExpressno());
        lqw.like(StringUtils.isNotBlank(bo.getCountrycode()), IeExpressRegForms::getCountrycode, bo.getCountrycode());
        lqw.like(StringUtils.isNotBlank(bo.getCountrynamee()), IeExpressRegForms::getCountrynamee, bo.getCountrynamee());
        lqw.like(StringUtils.isNotBlank(bo.getSendtype()), IeExpressRegForms::getSendtype, bo.getSendtype());
        lqw.like(StringUtils.isNotBlank(bo.getRecinfo()), IeExpressRegForms::getRecinfo, bo.getRecinfo());
        lqw.like(StringUtils.isNotBlank(bo.getPaytype()), IeExpressRegForms::getPaytype, bo.getPaytype());
        lqw.eq(bo.getFeeflag() != null, IeExpressRegForms::getFeeflag, bo.getFeeflag());
        lqw.like(StringUtils.isNotBlank(bo.getFeepayer()), IeExpressRegForms::getFeepayer, bo.getFeepayer());
        lqw.like(StringUtils.isNotBlank(bo.getExpchannel()), IeExpressRegForms::getExpchannel, bo.getExpchannel());
        lqw.like(StringUtils.isNotBlank(bo.getRemark()), IeExpressRegForms::getRemark, bo.getRemark());
        lqw.eq(bo.getEmpid() != null, IeExpressRegForms::getEmpid, bo.getEmpid());
        lqw.ge(ObjectUtils.isNotEmpty(params.get("beginDocdate")), IeExpressRegForms::getDocdate, params.get("beginDocdate"));
        lqw.le(ObjectUtils.isNotEmpty(params.get("endDocdate")), IeExpressRegForms::getDocdate, params.get("endDocdate"));

        if (null != bo.getDeptid()) {
            lqw.apply(tableAlias + ".deptid = {0}", bo.getDeptid());
        }

        if (null != bo.getEmployeeid()) {
            lqw.apply(tableAlias + ".employeeid = {0}", bo.getEmployeeid());
        }

        if (StringUtils.isNotEmpty(bo.getEmployeeno())) {
            lqw.apply(tableAlias + ".employeeno = {0}", bo.getEmployeeno());
        }

        return lqw;
    }

    /**
     * 新增国际快递登记
     *
     * @param bo 国际快递登记
     * @return 是否新增成功
     */
    @Override
    public Long insertByBo(IeExpressRegFormsBo bo) throws UnsupportedEncodingException {
        IeExpressRegForms add = MapstructUtils.convert(bo, IeExpressRegForms.class);
        validEntityBeforeSave(add);

        Object docno = commFuncServiceImpl.getNextObjno("SU10", "");
        if (ObjectUtils.isNotEmpty(docno)) {
            add.setDocno(docno.toString());
        }

        if (ObjectUtils.isNotEmpty(bo.getRemark())) {
            if (bo.getRemark().getBytes("GBK").length > 255) {
                throw new BaseException("备注长度不能超过255个字符");
            }
        }

        add.setEmpid(LoginHelper.getUserId());
        add.setExpressno(generateNo());
        baseMapper.insert(add);
        return add.getPkid();
    }

    /**
     * 修改国际快递登记
     *
     * @param bo 国际快递登记
     * @return 是否修改成功
     */
    @Override
    public Long updateByBo(IeExpressRegFormsBo bo) {
        IeExpressRegForms update = MapstructUtils.convert(bo, IeExpressRegForms.class);
        validEntityBeforeSave(update);
        baseMapper.updateById(update);
        return update.getPkid();
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeExpressRegForms entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除国际快递登记信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param IeExpressRegFormsBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeExpressRegFormsBo> IeExpressRegFormsBos) {
        List<IeExpressRegForms> IeExpressRegFormss = BeanUtil.copyToList(IeExpressRegFormsBos, IeExpressRegForms.class);
        return baseMapper.saveBatchCom(IeExpressRegFormss);
    }

    /**
     * 生成快递单号
     */
    public String generateNo() {
        String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String prefix = "KDDH" + date;
        LambdaQueryWrapper<IeExpressRegForms> wrapper = Wrappers.lambdaQuery(IeExpressRegForms.class)
            .select(IeExpressRegForms::getExpressno)
            .likeRight(IeExpressRegForms::getExpressno, prefix);

        List<IeExpressRegForms> maxExpressNoList = baseMapper.selectList(wrapper);
        if (!maxExpressNoList.isEmpty()) {
            String maxNo = maxExpressNoList.stream()
                .map(IeExpressRegForms::getExpressno)
                .max(String::compareTo)
                .orElse(null);

            if (StringUtils.isNotBlank(maxNo)) {
                int prefixNo = Integer.parseInt(maxNo.substring(12));
                prefixNo += 1;
                return prefix + String.format("%02d", prefixNo);
            }
        }

        return prefix + "01";
    }

    /**
     * 转换响应数据
     */
    public void convertData(List<IeExpressRegFormsVo> listre) {
        listre.forEach(item -> {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");
            if (ObjectUtils.isNotEmpty(item.getExpressdate())) {
                item.setExpressDateStr(simpleDateFormat.format(item.getExpressdate()));
            }
            if (ObjectUtils.isNotEmpty(item.getFeedate())) {
                item.setFeeDateStr(simpleDateFormat.format(item.getFeedate()));
            }
            if (ObjectUtils.isNotEmpty(item.getDocdate())) {
                item.setDocDateStr(simpleDateFormat.format(item.getDocdate()));
            }
        });
    }
}
