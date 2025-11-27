package org.dromara.workflow.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboReference;
import org.dromara.common.core.enums.BusinessStatusEnum;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StreamUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.workflow.api.domain.RemoteWorkflowService;
import org.dromara.workflow.api.domain.event.ProcessEvent;
import org.dromara.workflow.api.domain.event.ProcessTaskEvent;
import org.dromara.workflow.domain.TestLeave;
import org.dromara.workflow.domain.vo.TestLeaveVo;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.dromara.workflow.domain.bo.AdCompanyBo;
import org.dromara.workflow.domain.vo.AdCompanyVo;
import org.dromara.workflow.domain.AdCompany;
import org.dromara.workflow.mapper.AdCompanyMapper;
import org.dromara.workflow.service.IAdCompanyService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 服务商审批Service业务层处理
 *
 * @author xsx
 * @date 2024-11-12
 */
@RequiredArgsConstructor
@Service
@Slf4j
public class AdCompanyServiceImpl implements IAdCompanyService {

    private final AdCompanyMapper baseMapper;
    @DubboReference
    private final RemoteWorkflowService workflowService;

    /**
     * 查询服务商审批
     *
     * @param id 主键
     * @return 服务商审批
     */
    @Override
    public AdCompanyVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询服务商审批列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 服务商审批分页列表
     */
    @Override
    public TableDataInfo<AdCompanyVo> queryPageList(AdCompanyBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AdCompany> lqw = buildQueryWrapper(bo);
        Page<AdCompanyVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的服务商审批列表
     *
     * @param bo 查询条件
     * @return 服务商审批列表
     */
    @Override
    public List<AdCompanyVo> queryList(AdCompanyBo bo) {
        LambdaQueryWrapper<AdCompany> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<AdCompany> buildQueryWrapper(AdCompanyBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<AdCompany> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getTitle()), AdCompany::getTitle, bo.getTitle());
        lqw.eq(StringUtils.isNotBlank(bo.getType()), AdCompany::getType, bo.getType());
        lqw.eq(StringUtils.isNotBlank(bo.getAddr()), AdCompany::getAddr, bo.getAddr());
        lqw.eq(StringUtils.isNotBlank(bo.getMobile()), AdCompany::getMobile, bo.getMobile());
        return lqw;
    }

    /**
     * 新增服务商审批
     *
     * @param bo 服务商审批
     * @return 是否新增成功
     */
    @Override
    public AdCompanyVo insertByBo(AdCompanyBo bo) {
        AdCompany add = MapstructUtils.convert(bo, AdCompany.class);
        if (StringUtils.isBlank(add.getStatus())) {
            add.setStatus(BusinessStatusEnum.DRAFT.getStatus());
        }
//        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return MapstructUtils.convert(add, AdCompanyVo.class);
    }

    /**
     * 修改服务商审批
     *
     * @param bo 服务商审批
     * @return 是否修改成功
     */
    @Override
    public AdCompanyVo updateByBo(AdCompanyBo bo) {
        AdCompany update = MapstructUtils.convert(bo, AdCompany.class);
//        validEntityBeforeSave(update);
        baseMapper.updateById(update);
        return MapstructUtils.convert(update, AdCompanyVo.class);
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(AdCompany entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除服务商审批信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        List<String> idList = StreamUtils.toList(ids, String::valueOf);
        workflowService.deleteRunAndHisInstance(idList);
        return baseMapper.deleteByIds(ids) > 0;
    }


    /**
     * 总体流程监听(例如: 提交 退回 撤销 终止 作废等)
     * 正常使用只需#processEvent.key=='leave1'
     * 示例为了方便则使用startsWith匹配了全部示例key
     *
     * @param processEvent 参数
     */
    @EventListener(condition = "#processEvent.key.startsWith('ad_company')")
    public void processHandler(ProcessEvent processEvent) {
        log.info("当前任务执行了{}", processEvent.toString());
        AdCompany adCompany = baseMapper.selectById(Long.valueOf(processEvent.getBusinessKey()));
        adCompany.setStatus(processEvent.getStatus());
        if (processEvent.isSubmit()) {
            adCompany.setStatus(BusinessStatusEnum.WAITING.getStatus());
            //发送一个站内消息
        }
        baseMapper.updateById(adCompany);
    }

    /**
     * 执行办理任务监听  和总体流程不能设置一样的内容，会重复执行
     * 示例：也可通过  @EventListener(condition = "#processTaskEvent.key=='leave1'")进行判断
     * 在方法中判断流程节点key
     * if ("xxx".equals(processTaskEvent.getTaskDefinitionKey())) {
     * //执行业务逻辑
     * }
     *
     * @param processTaskEvent 参数
     */
    @EventListener(condition = "#processTaskEvent.key =='leave1'")
    public void processTaskHandler(ProcessTaskEvent processTaskEvent) {
        if ("Activity_0feluaz".equals(processTaskEvent.getTaskDefinitionKey())) {
            //执行业务逻辑
            log.info("提交了一个申请，通知下一级{}", processTaskEvent.toString());
//            AdCompany adCompany = baseMapper.selectById(Long.valueOf(processTaskEvent.getBusinessKey()));
//            adCompany.setStatus(BusinessStatusEnum.WAITING.getStatus());
//            baseMapper.updateById(adCompany);

        }

    }
}
