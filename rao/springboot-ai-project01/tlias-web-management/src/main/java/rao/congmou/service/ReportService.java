package rao.congmou.service;

import rao.congmou.pojo.JobOption;

import java.util.List;

public interface ReportService {
    JobOption getEmpJobData();

    List<String> getEmpGenderData();
}
