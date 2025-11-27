package org.dromara.workflow.service.impl;

import cn.hutool.json.JSONUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboReference;
import org.dromara.common.core.enums.BusinessStatusEnum;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.api.RemoteIePaymentsService;
import org.dromara.workflow.api.domain.RemoteWorkflowService;
import org.dromara.workflow.api.domain.event.ProcessEvent;
import org.dromara.workflow.api.domain.event.ProcessTaskEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.dromara.workflow.domain.bo.AdPaymentsBo;
import org.dromara.workflow.domain.vo.AdPaymentsVo;
import org.dromara.workflow.domain.AdPayments;
import org.dromara.workflow.mapper.AdPaymentsMapper;
import org.dromara.workflow.service.IAdPaymentsService;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 付款单流程审批Service业务层处理
 *
 * @author Xsx
 * @date 2024-11-27
 */
@RequiredArgsConstructor
@Service
@Slf4j
public class AdPaymentsServiceImpl implements IAdPaymentsService {

    private final AdPaymentsMapper baseMapper;

//    @DubboReference
//    private final RemoteWorkflowService workflowService;

    /**
     * 查询付款单流程审批
     *
     * @param id 主键
     * @return 付款单流程审批
     */
    @Override
    public AdPaymentsVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询付款单流程审批列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 付款单流程审批分页列表
     */
    @Override
    public TableDataInfo<AdPaymentsVo> queryPageList(AdPaymentsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AdPayments> lqw = buildQueryWrapper(bo);
        Page<AdPaymentsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的付款单流程审批列表
     *
     * @param bo 查询条件
     * @return 付款单流程审批列表
     */
    @Override
    public List<AdPaymentsVo> queryList(AdPaymentsBo bo) {
        LambdaQueryWrapper<AdPayments> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<AdPayments> buildQueryWrapper(AdPaymentsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<AdPayments> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), AdPayments::getStatus, bo.getStatus());
        lqw.eq(bo.getDocentry() != null, AdPayments::getDocentry, bo.getDocentry());
        lqw.eq(StringUtils.isNotBlank(bo.getPayno()), AdPayments::getPayno, bo.getPayno());
        lqw.eq(bo.getDueamount() != null, AdPayments::getDueamount, bo.getDueamount());
        return lqw;
    }

    /**
     * 新增付款单流程审批
     *
     * @param bo 付款单流程审批
     * @return 是否新增成功
     */
    @Override
    public AdPaymentsVo insertByBo(AdPaymentsBo bo) {
        AdPayments add = MapstructUtils.convert(bo, AdPayments.class);
//        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return MapstructUtils.convert(add, AdPaymentsVo.class);
    }

    /**
     * 修改付款单流程审批
     *
     * @param bo 付款单流程审批
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(AdPaymentsBo bo) {
        AdPayments update = MapstructUtils.convert(bo, AdPayments.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(AdPayments entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除付款单流程审批信息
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
    @DubboReference
    private RemoteIePaymentsService remoteIePaymentsService;
    /**
     * 总体流程监听(例如: 提交 退回 撤销 终止 作废等)
     * 正常使用只需#processEvent.key=='leave1'
     * 示例为了方便则使用startsWith匹配了全部示例key
     *
     * @param processEvent 参数
     */


    @EventListener(condition = "#processEvent.key.startsWith('ad_payments')")
    public void processHandler(ProcessEvent processEvent) {
        log.info("总体流程当前任务执行了{}", processEvent.toString());
        AdPayments adPayments = baseMapper.selectById(Long.valueOf(processEvent.getBusinessKey()));
        adPayments.setStatus(processEvent.getStatus());

        HashMap<String, Object> map = new HashMap<>();
        map.put("docentry",adPayments.getDocentry());
        map.put("auditstatus",processEvent.getStatus());
        map.put("payno",adPayments.getPayno());
        map.put("dueamount",adPayments.getDueamount());
        if (processEvent.isSubmit()) {
            adPayments.setStatus(BusinessStatusEnum.WAITING.getStatus());
            map.put("auditstatus",BusinessStatusEnum.WAITING.getStatus());

            log.info("总体流程提交执行了{}", map);

        }

        //回写审批状态
        remoteIePaymentsService.updateByBo(map);
        baseMapper.updateById(adPayments);
    }

    /**
     * 执行办理任务监听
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
            log.info("当前任务执行了{}", processTaskEvent.toString());
            AdPayments adPayments = baseMapper.selectById(Long.valueOf(processTaskEvent.getBusinessKey()));
            adPayments.setStatus(BusinessStatusEnum.WAITING.getStatus());
            baseMapper.updateById(adPayments);
        }

    }

}
