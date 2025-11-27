package org.dromara.common.excel.core;

import com.alibaba.excel.write.handler.SheetWriteHandler;
import com.alibaba.excel.write.handler.WriteHandler;
import com.alibaba.excel.write.metadata.holder.WriteSheetHolder;
import com.alibaba.excel.write.metadata.holder.WriteWorkbookHolder;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class HeaderPrependWriteHandler implements SheetWriteHandler {
    private List<LinkedHashMap<String, String>> prependData; // 要插入的数据（例如：公司名称、日期等）
    public HeaderPrependWriteHandler(List<LinkedHashMap<String, String>> prependData) {
        this.prependData = prependData;
    }
    @Override
    public void afterSheetCreate(WriteWorkbookHolder writeWorkbookHolder,
                                 WriteSheetHolder writeSheetHolder) {
        Sheet sheet = writeSheetHolder.getSheet();
        Workbook workbook = writeWorkbookHolder.getWorkbook();

        int rowIndex = 0;

        for (LinkedHashMap<String, String> rowData : prependData) {
            Row row = sheet.createRow(rowIndex++);
            //循环遍历 Map对象
            int cellIndex = 0;
            for (Map.Entry<String, String> entry : rowData.entrySet()){
                row.createCell(cellIndex++).setCellValue(entry.getValue());
            }

        }

        // 调整标题行位置（原标题行下移）
        writeSheetHolder.setRelativeHeadRowIndex(rowIndex); // 将后续写入位置设为第1行
    }
}
