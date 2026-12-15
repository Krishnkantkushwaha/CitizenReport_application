package com.report.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.report.dto.SearchRequestDto;
import com.report.entity.CitizenPlan;
import com.report.repository.CitizenPlanRepo;
import com.report.service.ReportService;
import com.report.util.ExcelGenerator;
import com.report.util.PdfGenerator;

@Service
public class ReportServiceImpl implements ReportService  {
	
	@Autowired
	private CitizenPlanRepo repo;
	
	@Autowired
	private ExcelGenerator excelG;
	
	@Autowired
	private PdfGenerator pdfG;

	public List<String> getPlanNames(){
		
		return repo.getPlanName();
		
	} 
	
	public List<String> getPlanStatuses()
	{
		return repo.getPlanStatus();
	}
	
	public List<CitizenPlan> search(SearchRequestDto request)
	{
		 return repo.searchPlans(
	                request.getPlanName(),
	                request.getPlanStatus(),
	                request.getGender(),
	                request.getStartDate(),
	                request.getEndDate()
	        );
	}
	
	public List<CitizenPlan> getAllPlans() {
	    return repo.findAll();
	}
	
	
	
	public byte[] exportExcel() throws Exception {
	    List<CitizenPlan> plans = repo.findAll();
	    return excelG.generateExcel(plans);
	}
	
	public byte[] exportPdf() throws Exception {
	    List<CitizenPlan> plans = repo.findAll();
	    return pdfG.generatePdf(plans);
	}
	
}
