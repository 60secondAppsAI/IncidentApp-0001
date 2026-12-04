package com.IncidentApp.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class IncidentSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer incidentId;
	
	private String title;
	
	private String description;
	
	private String severity;
	
	private String status;
	
	private Date detectedAt;
	
}
