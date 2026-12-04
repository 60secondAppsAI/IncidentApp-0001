package com.IncidentApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseIncidentResolutionDTO {

	private Integer ownerId;

	private Integer incidentResolutionId;

	private Integer incidentResolutionStatus;
	
	private Integer nextOrPrevious;
}

