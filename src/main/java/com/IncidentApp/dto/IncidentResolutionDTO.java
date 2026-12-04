package com.IncidentApp.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class IncidentResolutionDTO {

	private Integer incidentResolutionId;

	private Integer incidentId;

	private String rootCause;

	private String resolution;

	private Date resolvedAt;






}
