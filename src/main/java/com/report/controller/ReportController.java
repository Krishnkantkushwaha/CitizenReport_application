package com.report.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.report.dto.SearchRequestDto;
import com.report.service.ReportService;

@Controller

public class ReportController {

	@Autowired
	private ReportService service;
	
	@GetMapping("/")
	public String indexPage(Model model)
	
	{
		SearchRequestDto request=new SearchRequestDto();
		
		model.addAttribute("search", new SearchRequestDto());
		model.addAttribute("planNames", service.getPlanNames());
		model.addAttribute("planStatus", service.getPlanStatuses());
		
		model.addAttribute("plans", service.search(request));
		return "index";
		
	}
	
	@GetMapping("/search")
	public String search(@ModelAttribute("search") SearchRequestDto request, Model model) {
		
		model.addAttribute("search", request);
		
		model.addAttribute("planNames",service.getPlanNames());

        model.addAttribute("planStatuses",service.getPlanStatuses());
        
        model.addAttribute("plans", service.search(request));

        return "index";
	}
	
	@GetMapping("/export/excel")
	public ResponseEntity<byte[]> exportExcel() throws Exception {

	    byte[] data = service.exportExcel();

	    return ResponseEntity.ok()
	            .header(HttpHeaders.CONTENT_DISPOSITION,
	                    "attachment; filename=CitizenPlans.xlsx")
	            .contentType(MediaType.APPLICATION_OCTET_STREAM)
	            .body(data);
	}

	@GetMapping("/export/pdf")
	public ResponseEntity<byte[]> exportPdf() throws Exception {

	    byte[] data = service.exportPdf();

	    return ResponseEntity.ok()
	            .header(HttpHeaders.CONTENT_DISPOSITION,
	                    "attachment; filename=CitizenPlans.pdf")
	            .contentType(MediaType.APPLICATION_PDF)
	            .body(data);
	}

}
