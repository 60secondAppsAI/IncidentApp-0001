package com.IncidentApp.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class IncidentResolutionSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer incidentResolutionId;
	
	private Integer incidentId;
	
	private String rootCause;
	
	private String resolution;
	
	private Date resolvedAt;
	
}
