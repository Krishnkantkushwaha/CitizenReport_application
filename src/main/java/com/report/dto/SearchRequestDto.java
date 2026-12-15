package com.report.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class SearchRequestDto {

	private String planName;
	
	private String planStatus;
	
	private String gender;
	
	private LocalDate startDate;
	
	private LocalDate endDate;
}
