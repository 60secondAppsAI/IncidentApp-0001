package com.IncidentApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.IncidentApp.domain.IncidentAssignment;
import com.IncidentApp.dto.IncidentAssignmentDTO;
import com.IncidentApp.dto.IncidentAssignmentSearchDTO;
import com.IncidentApp.dto.IncidentAssignmentPageDTO;
import com.IncidentApp.dto.IncidentAssignmentConvertCriteriaDTO;
import com.IncidentApp.service.GenericService;
import com.IncidentApp.dto.common.RequestDTO;
import com.IncidentApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface IncidentAssignmentService extends GenericService<IncidentAssignment, Integer> {

	List<IncidentAssignment> findAll();

	ResultDTO addIncidentAssignment(IncidentAssignmentDTO incidentAssignmentDTO, RequestDTO requestDTO);

	ResultDTO updateIncidentAssignment(IncidentAssignmentDTO incidentAssignmentDTO, RequestDTO requestDTO);

    Page<IncidentAssignment> getAllIncidentAssignments(Pageable pageable);

    Page<IncidentAssignment> getAllIncidentAssignments(Specification<IncidentAssignment> spec, Pageable pageable);

	ResponseEntity<IncidentAssignmentPageDTO> getIncidentAssignments(IncidentAssignmentSearchDTO incidentAssignmentSearchDTO);
	
	List<IncidentAssignmentDTO> convertIncidentAssignmentsToIncidentAssignmentDTOs(List<IncidentAssignment> incidentAssignments, IncidentAssignmentConvertCriteriaDTO convertCriteria);

	IncidentAssignmentDTO getIncidentAssignmentDTOById(Integer incidentAssignmentId);



	
}
