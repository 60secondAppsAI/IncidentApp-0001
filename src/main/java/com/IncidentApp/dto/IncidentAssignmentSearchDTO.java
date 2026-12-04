package com.IncidentApp.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class IncidentAssignmentSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer incidentAssignmentId;
	
	private Integer incidentId;
	
	private String assignedTo;
	
	private Date assignedAt;
	
}
