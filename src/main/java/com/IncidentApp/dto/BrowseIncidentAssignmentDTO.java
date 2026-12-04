package com.IncidentApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseIncidentAssignmentDTO {

	private Integer ownerId;

	private Integer incidentAssignmentId;

	private Integer incidentAssignmentStatus;
	
	private Integer nextOrPrevious;
}

