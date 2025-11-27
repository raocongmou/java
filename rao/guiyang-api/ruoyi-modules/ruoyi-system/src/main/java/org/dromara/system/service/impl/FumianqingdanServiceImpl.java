package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.base.BaseException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.Fumianqingdan;
import org.dromara.system.domain.bo.FumianqingdanBo;
import org.dromara.system.domain.vo.FumianqingdanVo;
import org.dromara.system.enums.QiYeTypeEnum;
import org.dromara.system.enums.ZiZhiEnum;
import org.dromara.system.mapper.FumianqingdanMapper;
import org.dromara.system.service.IFumianqingdanService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * 负面清单Service业务层处理
 *
 * @author Xsx
 * @date 2025-07-28
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class FumianqingdanServiceImpl extends ServiceImpl<FumianqingdanMapper, Fumianqingdan> implements IFumianqingdanService {

    private final FumianqingdanMapper baseMapper;

    /**
     * 查询负面清单
     *
     * @param id 主键
     * @return 负面清单
     */
    @Override
    public FumianqingdanVo queryById(Long id){
        FumianqingdanVo vo = baseMapper.selectVoById(id);
        transition(List.of(vo));
        return vo;
    }

    /**
     * 分页查询负面清单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 负面清单分页列表
     */
    @Override
    public TableDataInfo<FumianqingdanVo> queryPageList(FumianqingdanBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Fumianqingdan> lqw = buildQueryWrapper(bo);
        Page<FumianqingdanVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<FumianqingdanVo> listre = result.getRecords();

        transition(listre);

        return TableDataInfo.build(result);
    }

    private void transition(List<FumianqingdanVo> listre) {
        listre.forEach(item -> {
            if (StringUtils.isNotEmpty(item.getQiyetype())) {
                item.setQiyetypeName(QiYeTypeEnum.getInfoByCode(item.getQiyetype()));
            }
            if (StringUtils.isNotEmpty(item.getZizhi())) {
                item.setZizhiName(ZiZhiEnum.getInfoByCode(item.getZizhi()));
            }
            if (StringUtils.isNotEmpty(item.getChufa())) {
                item.setChufaName(ObjectUtil.equal("1", item.getChufa()) ? "有" : "无");
            }
        });
    }

    /**
     * 查询符合条件的负面清单列表
     *
     * @param bo 查询条件
     * @return 负面清单列表
     */
    @Override
    public List<FumianqingdanVo> queryList(FumianqingdanBo bo) {
        LambdaQueryWrapper<Fumianqingdan> lqw = buildQueryWrapper(bo);
        List<FumianqingdanVo> voList = baseMapper.selectVoList(lqw);
        transition(voList);
        return voList;
    }

    private LambdaQueryWrapper<Fumianqingdan> buildQueryWrapper(FumianqingdanBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<Fumianqingdan> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getId() != null, Fumianqingdan::getId, bo.getId());
        lqw.eq(StringUtils.isNotEmpty(bo.getCname()), Fumianqingdan::getCname, bo.getCname());
        lqw.eq(StringUtils.isNotEmpty(bo.getCode()), Fumianqingdan::getCode, bo.getCode());
        lqw.eq(bo.getStartdate() != null, Fumianqingdan::getStartdate, bo.getStartdate());
        lqw.eq(ObjectUtil.isNotEmpty(bo.getAmount()), Fumianqingdan::getAmount, bo.getAmount());
        lqw.eq(bo.getQiyetype() != null, Fumianqingdan::getQiyetype, bo.getQiyetype());
        lqw.eq(bo.getZizhi() != null, Fumianqingdan::getZizhi, bo.getZizhi());
        lqw.eq(StringUtils.isNotEmpty(bo.getChufa()), Fumianqingdan::getChufa, bo.getChufa());
        lqw.eq(StringUtils.isNotEmpty(bo.getNslevel()), Fumianqingdan::getNslevel, bo.getNslevel());
        lqw.in(CollectionUtils.isNotEmpty(bo.getExportIdList()), Fumianqingdan::getId, bo.getExportIdList());

        if (ObjectUtil.isNotEmpty(params.get("beginstartdateList")) && ObjectUtil.isNotEmpty(params.get("endstartdateList"))) {
            lqw.between(Fumianqingdan::getStartdate, params.get("beginstartdateList"), params.get("endstartdateList"));
        }

        lqw.orderByDesc(Fumianqingdan::getCreateTime);
        return lqw;
    }

    /**
     * 新增负面清单
     *
     * @param bo 负面清单
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(FumianqingdanBo bo) {
        Fumianqingdan add = MapstructUtils.convert(bo, Fumianqingdan.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改负面清单
     *
     * @param bo 负面清单
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(FumianqingdanBo bo) {
        Fumianqingdan update = MapstructUtils.convert(bo, Fumianqingdan.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(Fumianqingdan entity){
        //TODO 做一些数据校验,如唯一约束
        LambdaQueryWrapper<Fumianqingdan> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(Fumianqingdan::getCname, entity.getCname());
        FumianqingdanVo vo = baseMapper.selectVoOne(wrapper);
        if (ObjectUtil.isNotEmpty(vo)) {
            throw new BaseException("企业名称已存在");
        }

        if (!Pattern.compile("^[0-9ABCDEFGHJKLMNPQRTUWXY]{18}$").matcher(entity.getCode()).matches()) {
            throw new BaseException("统一社会信用代码必须为18位大写字母或数字组合");
        }
    }

    /**
     * 校验并批量删除负面清单信息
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
     * @param FumianqingdanBos
     * @return
    */
    @Override
    public boolean insertBatch(List<FumianqingdanBo> FumianqingdanBos) {
        List<Fumianqingdan> Fumianqingdans = BeanUtil.copyToList(FumianqingdanBos, Fumianqingdan.class);
        return baseMapper.saveBatchCom(Fumianqingdans);
    }

    @Override
    public void importData(MultipartFile file) throws IOException {
        List<FumianqingdanVo> voList = ExcelUtil.importExcel(file.getInputStream(), FumianqingdanVo.class);

        List<String> cnameList = new ArrayList<>();

        voList.forEach(vo -> cnameList.add(vo.getCname()));

        LambdaQueryWrapper<Fumianqingdan> wrapper = Wrappers.lambdaQuery();
        wrapper.in(Fumianqingdan::getCname, cnameList);
        Long count = baseMapper.selectCount(wrapper);
        if (count > 0) {
            throw new BaseException("企业名称已存在");
        }

        List<Fumianqingdan> list = new ArrayList<>();
        voList.forEach(vo -> {
            Fumianqingdan bean = BeanUtil.toBean(vo, Fumianqingdan.class);
            if (StringUtils.isNotEmpty(vo.getQiyetypeName())) {
                bean.setQiyetype(QiYeTypeEnum.getCodeByText(vo.getQiyetypeName()));
            }
            if (StringUtils.isNotEmpty(vo.getZizhiName())) {
                bean.setZizhi(ZiZhiEnum.getCodeByText(vo.getZizhiName()));
            }
            if (StringUtils.isNotEmpty(vo.getChufaName())) {
                bean.setChufa(ObjectUtil.equal("1", vo.getChufa()) ? "有" : "无");
            }
            if (ObjectUtil.isEmpty(bean.getCname())) {
                throw new BaseException("企业名称不能为空");
            }
            if (ObjectUtil.isEmpty(bean.getCode())) {
                throw new BaseException("统一社会信用代码不能为空");
            }
            if (!Pattern.compile("^[0-9ABCDEFGHJKLMNPQRTUWXY]{18}$").matcher(bean.getCode()).matches()) {
                throw new BaseException("统一社会信用代码必须为18位大写字母或数字组合");
            }
            if (ObjectUtil.isEmpty(bean.getStartdate())) {
                throw new BaseException("成立时间不能为空");
            }
            if (ObjectUtil.isEmpty(bean.getAmount())) {
                throw new BaseException("注册资本不能为空");
            }
            if (ObjectUtil.isEmpty(bean.getQiyetype())) {
                throw new BaseException("企业类型不能为空");
            }
            if (ObjectUtil.isEmpty(bean.getZizhi())) {
                throw new BaseException("纳税人资质不能为空");
            }
            if (ObjectUtil.isEmpty(bean.getChufa())) {
                throw new BaseException("行政处罚不能为空");
            }
            if (ObjectUtil.isEmpty(bean.getNslevel())) {
                throw new BaseException("纳税信用等级不能为空");
            }
            list.add(bean);
        });

        baseMapper.insertBatch(list);
    }
}
