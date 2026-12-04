package com.IncidentApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseIncidentDTO {

	private Integer ownerId;

	private Integer incidentId;

	private Integer incidentStatus;
	
	private Integer nextOrPrevious;
}

