package com.IncidentApp.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class IncidentEventSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer incidentEventId;
	
	private Integer incidentId;
	
	private String eventType;
	
	private String description;
	
	private Date occurredAt;
	
}
