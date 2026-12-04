package com.IncidentApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.IncidentApp.domain.IncidentEvent;
import com.IncidentApp.dto.IncidentEventDTO;
import com.IncidentApp.dto.IncidentEventSearchDTO;
import com.IncidentApp.dto.IncidentEventPageDTO;
import com.IncidentApp.dto.IncidentEventConvertCriteriaDTO;
import com.IncidentApp.service.GenericService;
import com.IncidentApp.dto.common.RequestDTO;
import com.IncidentApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface IncidentEventService extends GenericService<IncidentEvent, Integer> {

	List<IncidentEvent> findAll();

	ResultDTO addIncidentEvent(IncidentEventDTO incidentEventDTO, RequestDTO requestDTO);

	ResultDTO updateIncidentEvent(IncidentEventDTO incidentEventDTO, RequestDTO requestDTO);

    Page<IncidentEvent> getAllIncidentEvents(Pageable pageable);

    Page<IncidentEvent> getAllIncidentEvents(Specification<IncidentEvent> spec, Pageable pageable);

	ResponseEntity<IncidentEventPageDTO> getIncidentEvents(IncidentEventSearchDTO incidentEventSearchDTO);
	
	List<IncidentEventDTO> convertIncidentEventsToIncidentEventDTOs(List<IncidentEvent> incidentEvents, IncidentEventConvertCriteriaDTO convertCriteria);

	IncidentEventDTO getIncidentEventDTOById(Integer incidentEventId);



	
}
