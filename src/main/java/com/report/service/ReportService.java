package com.report.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.report.dto.SearchRequestDto;
import com.report.entity.CitizenPlan;

@Service
public interface ReportService {
	
	public List<String> getPlanNames();
	
	public List<String> getPlanStatuses();
	
	public List<CitizenPlan> search(SearchRequestDto request);
	
	List<CitizenPlan> getAllPlans();

	byte[] exportExcel() throws Exception;

	byte[] exportPdf() throws Exception;
	

}
