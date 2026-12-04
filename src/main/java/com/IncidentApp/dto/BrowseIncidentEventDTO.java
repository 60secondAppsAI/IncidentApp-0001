package com.IncidentApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseIncidentEventDTO {

	private Integer ownerId;

	private Integer incidentEventId;

	private Integer incidentEventStatus;
	
	private Integer nextOrPrevious;
}

