package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.PubOperatorxBo;
import org.dromara.system.domain.vo.PubOperatorxVo;
import org.dromara.system.domain.PubOperatorx;
import org.dromara.system.mapper.PubOperatorxMapper;
import org.dromara.system.service.IPubOperatorxService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 账号登录信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-07-03
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class PubOperatorxServiceImpl extends ServiceImpl<PubOperatorxMapper, PubOperatorx> implements IPubOperatorxService {

    private final PubOperatorxMapper baseMapper;

    /**
     * 查询账号登录信息
     *
     * @param OperatorID 主键
     * @return 账号登录信息
     */
    @Override
    public PubOperatorxVo queryById(Long OperatorID){
        return baseMapper.selectVoById(OperatorID);
    }

    /**
     * 分页查询账号登录信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 账号登录信息分页列表
     */
    @Override
    public TableDataInfo<PubOperatorxVo> queryPageList(PubOperatorxBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PubOperatorx> lqw = buildQueryWrapper(bo);
        Page<PubOperatorxVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<PubOperatorxVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的账号登录信息列表
     *
     * @param bo 查询条件
     * @return 账号登录信息列表
     */
    @Override
    public List<PubOperatorxVo> queryList(PubOperatorxBo bo) {
        LambdaQueryWrapper<PubOperatorx> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PubOperatorx> buildQueryWrapper(PubOperatorxBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PubOperatorx> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getOperatorID() != null, PubOperatorx::getOperatorID, bo.getOperatorID());
        lqw.like(StringUtils.isNotBlank(bo.getLogName()), PubOperatorx::getLogName, bo.getLogName());
        lqw.eq(StringUtils.isNotBlank(bo.getOperatorNo()), PubOperatorx::getOperatorNo, bo.getOperatorNo());
        lqw.eq(bo.getEmployeeID() != null, PubOperatorx::getEmployeeID, bo.getEmployeeID());
        lqw.eq(StringUtils.isNotBlank(bo.getDescription()), PubOperatorx::getDescription, bo.getDescription());
        lqw.eq(StringUtils.isNotBlank(bo.getPassWord()), PubOperatorx::getPassWord, bo.getPassWord());
        lqw.like(StringUtils.isNotBlank(bo.getUserName()), PubOperatorx::getUserName, bo.getUserName());
        return lqw;
    }

    /**
     * 新增账号登录信息
     *
     * @param bo 账号登录信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PubOperatorxBo bo) {
        PubOperatorx add = MapstructUtils.convert(bo, PubOperatorx.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setOperatorID(add.getOperatorID());
        }
        return flag;
    }

    /**
     * 修改账号登录信息
     *
     * @param bo 账号登录信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PubOperatorxBo bo) {
        PubOperatorx update = MapstructUtils.convert(bo, PubOperatorx.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PubOperatorx entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除账号登录信息信息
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
     * @param PubOperatorxBos
     * @return
    */
    @Override
    public boolean insertBatch(List<PubOperatorxBo> PubOperatorxBos) {
        List<PubOperatorx> PubOperatorxs = BeanUtil.copyToList(PubOperatorxBos, PubOperatorx.class);
        return baseMapper.saveBatchCom(PubOperatorxs);
    }
}
