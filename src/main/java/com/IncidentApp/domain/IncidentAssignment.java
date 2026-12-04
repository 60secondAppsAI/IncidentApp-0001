package com.IncidentApp.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;

@Entity
@Table(name="incident_assignments")
@Getter @Setter @NoArgsConstructor
public class IncidentAssignment {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="incident_assignment_id")
	private Integer incidentAssignmentId;
    
  	@Column(name="incident_id")
	private Integer incidentId;
    
  	@Column(name="assigned_to")
	private String assignedTo;
    
  	@Column(name="assigned_at")
	private Date assignedAt;
    

}
