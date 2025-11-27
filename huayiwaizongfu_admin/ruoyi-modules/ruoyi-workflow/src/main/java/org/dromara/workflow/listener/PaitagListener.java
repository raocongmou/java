package org.dromara.workflow.listener;

import cn.hutool.core.lang.Dict;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;
import org.flowable.bpmn.model.FlowElement;
import org.flowable.bpmn.model.UserTask;
import org.flowable.engine.delegate.DelegateExecution;
import org.flowable.engine.delegate.ExecutionListener;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * 排他网关监听器
 */
@Component
@Slf4j
public class PaitagListener implements ExecutionListener {
    @Override
    public void notify(DelegateExecution execution) {
        FlowElement element = execution.getCurrentFlowElement();
        //entity 里面保存前端传过来的变量
        String ctype = JSONUtil.parseObj(execution.getVariables()).getJSONObject("entity").getStr("type");
        execution.setVariable("ctype", ctype);
    }
}
