package com.report.util;

import java.io.ByteArrayOutputStream;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import com.report.entity.CitizenPlan;

@Component
public class ExcelGenerator {

    public byte[] generateExcel(List<CitizenPlan> plans) throws Exception {

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Citizen Plans");

        // Header row
        Row header = sheet.createRow(0);

        String[] columns = {
            "Citizen ID", "Citizen Name", "Gender",
            "Plan Name", "Plan Status", "Plan Start Date",
            "Plan End Date", "Benefit Amount", "Denial Reason",
            "Terminate Date", "Termination Reason"
        };

        for (int i = 0; i < columns.length; i++) {
            header.createCell(i).setCellValue(columns[i]);
        }

        // Data rows
        int rowNum = 1;

        for (CitizenPlan plan : plans) {

            Row row = sheet.createRow(rowNum++);

            row.createCell(0).setCellValue(plan.getCitizenId() == null ? 0 : plan.getCitizenId());

            row.createCell(1).setCellValue(safe(plan.getCitizenName()));

            row.createCell(2).setCellValue(safe(plan.getGender()));

            row.createCell(3).setCellValue(safe(plan.getPlanName()));

            row.createCell(4).setCellValue(safe(plan.getPlanStatus()));

            row.createCell(5).setCellValue(safe(plan.getPlanStartDate()));

            row.createCell(6).setCellValue(safe(plan.getPlanEndDate()));

            if (plan.getBenefitAmt() != null) {
                row.createCell(7).setCellValue(plan.getBenefitAmt());
            }

            row.createCell(8).setCellValue(safe(plan.getDenialReason()));

            row.createCell(9).setCellValue(safe(plan.getTerminateDate()));

            row.createCell(10).setCellValue(safe(plan.getTerminationReason()));
        }

        // Adjust column widths
        for (int i = 0; i < columns.length; i++) {
            sheet.autoSizeColumn(i);
        }

        ByteArrayOutputStream output = new ByteArrayOutputStream();

        workbook.write(output);
        workbook.close();

        return output.toByteArray();
    }

    private String safe(Object value) {
        return value == null ? "" : value.toString();
    }
}

