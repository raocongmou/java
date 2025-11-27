package com.powerbridge.tscp.filesystem.controller;

import java.io.FileInputStream;

import java.io.OutputStream;
import java.net.URLEncoder;

import javax.servlet.http.HttpServletRequest;

import javax.servlet.http.HttpServletResponse;

import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
//import org.apache.poi.hssf.usermodel.HSSFRow;
//
//import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class exportController {
        private static Logger log = LoggerFactory.getLogger(FileController.class);

@PostMapping("/exportExcel")
@ApiOperation(value = "导出",produces = "application/octet-stream")
public void exportExcel(HttpServletRequest request, HttpServletResponse response) {

        try {

        XSSFWorkbook wb = new XSSFWorkbook(new FileInputStream("/home/project/filePub/花名册模板.xlsx"));
//                XSSFWorkbook wb = new XSSFWorkbook( "/home/project/filePub/花名册模板.xlsx");

// 根据页面index 获取sheet页
//                SXSSFWorkbook workbook = new SXSSFWorkbook(wb,-1);
        Sheet sheet = wb.getSheetAt(0);
                int count = sheet.getLastRowNum();
log.info("abc");
log.info(Integer.toString(count));
//                Row row = sheet.getRow(4);
//                Cell cell = row.getCell(4);
//                cell.setCellValue("abc");
                Row row1 = sheet.getRow(1);
                short rowHeight = row1.getHeight();
        for (int i = 2; i < 100; i++) {

// 创建HSSFRow对象

//        Row row = sheet.getRow(i + 1);
                Row row = sheet.createRow(i + 1);
                row.setHeight(rowHeight);
// 创建HSSFCell对象 设置单元格的值
                if (row != null) {

                        row.createCell(0).setCellValue("张三" + i);

                        row.createCell(1).setCellValue(i);

                        row.createCell(2).setCellValue("男" + i);

                        row.createCell(3).setCellValue("科研" + i);
                }
        }

// 输出Excel文件

        OutputStream output = response.getOutputStream();

 //       response.reset();

// 设置文件头
response.setContentType("application/x-excel;charset=UTF-8");
                String excelName= URLEncoder.encode("人员信息","UTF-8");
                        response.setHeader("Content-disposition",
        "attachment;filename=\"" + new String(excelName.getBytes(), "ISO8859-1") +".xlsx\"");

      //  response.setContentType("application/msexcel");

        wb.write(output);

        wb.close();

        } catch (Exception e) {

        e.printStackTrace();

        }

        }

        }