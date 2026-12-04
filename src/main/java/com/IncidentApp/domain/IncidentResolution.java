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
@Table(name="incident_resolutions")
@Getter @Setter @NoArgsConstructor
public class IncidentResolution {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="incident_resolution_id")
	private Integer incidentResolutionId;
    
  	@Column(name="incident_id")
	private Integer incidentId;
    
  	@Column(name="root_cause")
	private String rootCause;
    
  	@Column(name="resolution")
	private String resolution;
    
  	@Column(name="resolved_at")
	private Date resolvedAt;
    

}
