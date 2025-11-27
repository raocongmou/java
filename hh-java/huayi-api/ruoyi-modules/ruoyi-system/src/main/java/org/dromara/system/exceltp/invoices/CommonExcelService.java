package org.dromara.system.exceltp.invoices;

import jakarta.servlet.http.HttpServletResponse;

import java.util.Map;

public interface CommonExcelService {
    void exportExcel(Map<String, String> map, HttpServletResponse response);
}
