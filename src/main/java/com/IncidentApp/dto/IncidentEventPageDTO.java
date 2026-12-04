package com.IncidentApp.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class IncidentEventPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<IncidentEventDTO> incidentEvents;
}





