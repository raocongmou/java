package rao.congmou.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import rao.congmou.mapper.EmpMapper;
import rao.congmou.pojo.JobOption;
import rao.congmou.service.ReportService;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private EmpMapper empMapper;

    @Override
    public JobOption getEmpJobData() {
        // 调用mapper接口，获取统计数据
        List<Map<String, Object>> list = empMapper.countEmpJobData();
        log.info("list:{}", list);
        // 组装结果，并返回
        List<Object> jobList = list.stream().map(data -> data.get("pos")).toList();
        List<Object> dataList = list.stream().map(data -> data.get("num")).toList();
        log.info("pos: {}", jobList);
        log.info("num: {}", dataList);
        return new JobOption(jobList, dataList);
    }

    @Override
    public List<String> getEmpGenderData() {
        return empMapper.countEmpGenderData();
    }
}
