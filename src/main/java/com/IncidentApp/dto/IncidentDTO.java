package com.IncidentApp.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class IncidentDTO {

	private Integer incidentId;

	private String title;

	private String description;

	private String severity;

	private String status;

	private Date detectedAt;






}
