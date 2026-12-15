package com.report.util;

import java.io.ByteArrayOutputStream;
import java.util.List;

import org.springframework.stereotype.Component;

import com.lowagie.text.Document;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import com.report.entity.CitizenPlan;

@Component
public class PdfGenerator {

	public byte[] generatePdf(List<CitizenPlan> plans) throws Exception
	{
		 ByteArrayOutputStream output = new ByteArrayOutputStream();

	        Document document = new Document(PageSize.A3.rotate());

	        PdfWriter.getInstance(document, output);

	        document.open();

	        document.add(new Paragraph("Citizen Plan Report"));
	        document.add(new Paragraph(" "));

	        PdfPTable table = new PdfPTable(11);
	        table.setWidthPercentage(100);

	        String[] headers = {
	            "ID", "Name", "Gender", "Plan Name",
	            "Status", "Start Date", "End Date",
	            "Benefit", "Denial Reason", "Terminate Date",
	            "Termination Reason"
	        };

	        for (String header : headers) {
	            table.addCell(header);
	        }

	        for (CitizenPlan plan : plans) {

	            table.addCell(safe(plan.getCitizenId()));
	            table.addCell(safe(plan.getCitizenName()));
	            table.addCell(safe(plan.getGender()));
	            table.addCell(safe(plan.getPlanName()));
	            table.addCell(safe(plan.getPlanStatus()));
	            table.addCell(safe(plan.getPlanStartDate()));
	            table.addCell(safe(plan.getPlanEndDate()));
	            table.addCell(safe(plan.getBenefitAmt()));
	            table.addCell(safe(plan.getDenialReason()));
	            table.addCell(safe(plan.getTerminateDate()));
	            table.addCell(safe(plan.getTerminationReason()));
	        }

	        document.add(table);
	        document.close();

	        return output.toByteArray();
	    }

		private String safe(Object value) {
			
			return value == null ? "" : value.toString();
		}
	
}
