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
import org.dromara.system.domain.bo.PubDatasharesExtendBo;
import org.dromara.system.domain.vo.PubDatasharesExtendVo;
import org.dromara.system.domain.PubDatasharesExtend;
import org.dromara.system.mapper.PubDatasharesExtendMapper;
import org.dromara.system.service.IPubDatasharesExtendService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 数据共享权限Service业务层处理
 *
 * @author Xsx
 * @date 2025-06-25
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class PubDatasharesExtendServiceImpl extends ServiceImpl<PubDatasharesExtendMapper, PubDatasharesExtend> implements IPubDatasharesExtendService {

    private final PubDatasharesExtendMapper baseMapper;

    /**
     * 查询数据共享权限
     *
     * @param pkid 主键
     * @return 数据共享权限
     */
    @Override
    public PubDatasharesExtendVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询数据共享权限列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 数据共享权限分页列表
     */
    @Override
    public TableDataInfo<PubDatasharesExtendVo> queryPageList(PubDatasharesExtendBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PubDatasharesExtend> lqw = buildQueryWrapper(bo);
        Page<PubDatasharesExtendVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<PubDatasharesExtendVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的数据共享权限列表
     *
     * @param bo 查询条件
     * @return 数据共享权限列表
     */
    @Override
    public List<PubDatasharesExtendVo> queryList(PubDatasharesExtendBo bo) {
        LambdaQueryWrapper<PubDatasharesExtend> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PubDatasharesExtend> buildQueryWrapper(PubDatasharesExtendBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PubDatasharesExtend> lqw = Wrappers.lambdaQuery();
        return lqw;
    }

    /**
     * 新增数据共享权限
     *
     * @param bo 数据共享权限
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PubDatasharesExtendBo bo) {
        PubDatasharesExtend add = MapstructUtils.convert(bo, PubDatasharesExtend.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改数据共享权限
     *
     * @param bo 数据共享权限
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PubDatasharesExtendBo bo) {
        PubDatasharesExtend update = MapstructUtils.convert(bo, PubDatasharesExtend.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PubDatasharesExtend entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除数据共享权限信息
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
     * @param PubDatasharesExtendBos
     * @return
    */
    @Override
    public boolean insertBatch(List<PubDatasharesExtendBo> PubDatasharesExtendBos) {
        List<PubDatasharesExtend> PubDatasharesExtends = BeanUtil.copyToList(PubDatasharesExtendBos, PubDatasharesExtend.class);
        return baseMapper.saveBatchCom(PubDatasharesExtends);
    }
}
