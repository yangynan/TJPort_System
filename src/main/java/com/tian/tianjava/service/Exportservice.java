package com.tian.tianjava.service;

import com.tian.tianjava.entity.Exportdate;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
/**
 * @ai-request 数据访问需求：
 * 1. 做一个多工作表的导出
 * 2. 需要分批异步处理处理（每页20条）
 * 3. 查询的mapper两个接口分别是Usermapper->User findByUsername(String username),Integer findUserIdByUsername(String username);;
 */
@Service

public class Exportservice {

    // 分页大小常量
    private static final int PAGE_SIZE = 20;

    /**
     * 导出数据到多个工作表
     * @param dataList 多页数据，每页作为一个sheet；可以从外部分批异步处理后汇聚调用
     * @param response HttpServletResponse
     * @throws IOException IO异常
     */
    public void exportToExcel(List<List<Exportdate>> dataList, HttpServletResponse response) throws IOException {
        try (XSSFWorkbook workbook = new XSSFWorkbook()) {
            int sheetNum = 1;
            for (List<Exportdate> pageData : dataList) {
                XSSFSheet sheet = workbook.createSheet("Sheet" + sheetNum++);
                createHeaderRow(sheet);
                int rowNum = 1;
                for (Exportdate data : pageData) {
                    Row row = sheet.createRow(rowNum++);
                    fillDataRow(row, data);
                }
            }
            String fileName = "export_" + LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE)
                    + "_" + LocalTime.now().format(DateTimeFormatter.ofPattern("HHmmss")) + ".xlsx";
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");
            workbook.write(response.getOutputStream());
        }
    }

    // 创建表头行
    private void createHeaderRow(XSSFSheet sheet) {
        Row header = sheet.createRow(0);
        // 假设Exportdate有字段 name 和 date，可以根据实际字段调整
        header.createCell(0).setCellValue("姓名");
        header.createCell(1).setCellValue("日期");
        // 如字段更多，则此处继续加表头
    }

    // 填充数据行
    private void fillDataRow(Row row, Exportdate data) {
        row.createCell(0).setCellValue(data.getName() == null ? "" : data.getName());
        row.createCell(1).setCellValue(data.getDate() == null ? "" : data.getDate().toString());
        // 这里也应根据Exportdate实际字段进行调整
    }

    /**
     * 按页异步获取分页数据示例（伪代码，具体需要结合异步框架或调度）
     */
    public List<List<Exportdate>> fetchDataByPageAsync(int totalRecords) {
        // 这里假设能知道总数据量
        int pageCount = (int)Math.ceil((double) totalRecords / PAGE_SIZE);
        List<List<Exportdate>> allPages = new ArrayList<>();
        for (int page = 0; page < pageCount; page++) {
            // TODO: 异步执行 fetchPageData(page), 并实际用线程池等方式并发获取
            List<Exportdate> pageData = fetchPageData(page, PAGE_SIZE);
            allPages.add(pageData);
        }
        return allPages;
    }

    // 此方法实际应调用对应Mapper分页查询
    private List<Exportdate> fetchPageData(int page, int size) {
        // TODO: 用MyBatis或其他方式分页查询导出数据
        return new ArrayList<>();
    }
}
