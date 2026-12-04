package com.IncidentApp.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class IncidentEventDTO {

	private Integer incidentEventId;

	private Integer incidentId;

	private String eventType;

	private String description;

	private Date occurredAt;






}
