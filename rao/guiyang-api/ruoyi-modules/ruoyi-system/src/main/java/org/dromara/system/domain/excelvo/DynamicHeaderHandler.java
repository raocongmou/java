package org.dromara.system.domain.excelvo;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import org.dromara.system.domain.excelvo.IaEmployeexExcelVo;

import java.util.*;

public class DynamicHeaderHandler extends AnalysisEventListener<IaEmployeexExcelVo> {
    private List<IaEmployeexExcelVo> dataList = new ArrayList<>();
    private Set<String> dynamicHeaders = new LinkedHashSet<>(); // 收集动态列头

    @Override
    public void invoke(IaEmployeexExcelVo data, AnalysisContext context) {
        dataList.add(data);
//        dynamicHeaders.addAll(data.getDynamicData().keySet()); // 收集所有动态key
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        // 不需要实现
    }

    public List<List<String>> buildFullHeader(List<String>  dynamichead) {
        // 固定表头部分
        List<List<String>> head = new ArrayList<>();
        head.add(Collections.singletonList("合作方编码"));
        head.add(Collections.singletonList("合作方名称"));
        head.add(Collections.singletonList("单位名称"));
        head.add(Collections.singletonList("合作方类型"));
        head.add(Collections.singletonList("冻结"));
        head.add(Collections.singletonList("部门"));
        head.add(Collections.singletonList("指定结算员"));
        head.add(Collections.singletonList("交接日期"));
        head.add(Collections.singletonList("备注"));

        // 动态表头部分
        for (String header : dynamichead) {
            head.add(Collections.singletonList(header));
        }
        dynamicHeaders.addAll(dynamichead);
        return head;
    }

    public List<List<Object>> buildDataList() {
        List<List<Object>> data = new ArrayList<>();
        for (IaEmployeexExcelVo item : dataList) {
            List<Object> row = new ArrayList<>();
            row.add(item.getEmployeeno());
            row.add(item.getEmployeename());
            row.add(item.getWeakness());
            row.add(item.getHealthidtext());
            row.add(item.getJgcityidtext());
            row.add(item.getDeptname());
            row.add(item.getSettleempname());
            row.add("");//交接日期
            row.add("");//备注
            // 按动态表头顺序添加数据
            for (int i = 0; i < dynamicHeaders.size(); i++) {
                row.add(item.getDynamicData().getOrDefault("work"+i, ""));
            }
            data.add(row);
        }
        return data;
    }
}
