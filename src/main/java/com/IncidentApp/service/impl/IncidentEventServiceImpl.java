package com.IncidentApp.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.IncidentApp.dao.GenericDAO;
import com.IncidentApp.service.GenericService;
import com.IncidentApp.service.impl.GenericServiceImpl;
import com.IncidentApp.dao.IncidentEventDAO;
import com.IncidentApp.domain.IncidentEvent;
import com.IncidentApp.dto.IncidentEventDTO;
import com.IncidentApp.dto.IncidentEventSearchDTO;
import com.IncidentApp.dto.IncidentEventPageDTO;
import com.IncidentApp.dto.IncidentEventConvertCriteriaDTO;
import com.IncidentApp.dto.common.RequestDTO;
import com.IncidentApp.dto.common.ResultDTO;
import com.IncidentApp.service.IncidentEventService;
import com.IncidentApp.util.ControllerUtils;


@Service
public class IncidentEventServiceImpl extends GenericServiceImpl<IncidentEvent, Integer> implements IncidentEventService {

    private final static Logger logger = LoggerFactory.getLogger(IncidentEventServiceImpl.class);

	@Autowired
	IncidentEventDAO incidentEventDao;

	

	@Override
	public GenericDAO<IncidentEvent, Integer> getDAO() {
		return (GenericDAO<IncidentEvent, Integer>) incidentEventDao;
	}
	
	public List<IncidentEvent> findAll () {
		List<IncidentEvent> incidentEvents = incidentEventDao.findAll();
		
		return incidentEvents;	
		
	}

	public ResultDTO addIncidentEvent(IncidentEventDTO incidentEventDTO, RequestDTO requestDTO) {

		IncidentEvent incidentEvent = new IncidentEvent();

		incidentEvent.setIncidentEventId(incidentEventDTO.getIncidentEventId());

		incidentEvent.setIncidentId(incidentEventDTO.getIncidentId());

		incidentEvent.setEventType(incidentEventDTO.getEventType());

		incidentEvent.setDescription(incidentEventDTO.getDescription());

		incidentEvent.setOccurredAt(incidentEventDTO.getOccurredAt());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		incidentEvent = incidentEventDao.save(incidentEvent);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<IncidentEvent> getAllIncidentEvents(Pageable pageable) {
		return incidentEventDao.findAll(pageable);
	}

	public Page<IncidentEvent> getAllIncidentEvents(Specification<IncidentEvent> spec, Pageable pageable) {
		return incidentEventDao.findAll(spec, pageable);
	}

	public ResponseEntity<IncidentEventPageDTO> getIncidentEvents(IncidentEventSearchDTO incidentEventSearchDTO) {
	
			Integer incidentEventId = incidentEventSearchDTO.getIncidentEventId(); 
 			Integer incidentId = incidentEventSearchDTO.getIncidentId(); 
 			String eventType = incidentEventSearchDTO.getEventType(); 
 			String description = incidentEventSearchDTO.getDescription(); 
 			Date occurredAt = incidentEventSearchDTO.getOccurredAt();
 			String sortBy = incidentEventSearchDTO.getSortBy();
			String sortOrder = incidentEventSearchDTO.getSortOrder();
			String searchQuery = incidentEventSearchDTO.getSearchQuery();
			Integer page = incidentEventSearchDTO.getPage();
			Integer size = incidentEventSearchDTO.getSize();

	        Specification<IncidentEvent> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, incidentEventId, "incidentEventId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, incidentId, "incidentId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, eventType, "eventType"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			
			spec = ControllerUtils.andIfNecessary(spec, occurredAt, "occurredAt");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("eventType")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<IncidentEvent> incidentEvents = this.getAllIncidentEvents(spec, pageable);
		
		//System.out.println(String.valueOf(incidentEvents.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(incidentEvents.getTotalPages()));
		
		List<IncidentEvent> incidentEventsList = incidentEvents.getContent();
		
		IncidentEventConvertCriteriaDTO convertCriteria = new IncidentEventConvertCriteriaDTO();
		List<IncidentEventDTO> incidentEventDTOs = this.convertIncidentEventsToIncidentEventDTOs(incidentEventsList,convertCriteria);
		
		IncidentEventPageDTO incidentEventPageDTO = new IncidentEventPageDTO();
		incidentEventPageDTO.setIncidentEvents(incidentEventDTOs);
		incidentEventPageDTO.setTotalElements(incidentEvents.getTotalElements());
		return ResponseEntity.ok(incidentEventPageDTO);
	}

	public List<IncidentEventDTO> convertIncidentEventsToIncidentEventDTOs(List<IncidentEvent> incidentEvents, IncidentEventConvertCriteriaDTO convertCriteria) {
		
		List<IncidentEventDTO> incidentEventDTOs = new ArrayList<IncidentEventDTO>();
		
		for (IncidentEvent incidentEvent : incidentEvents) {
			incidentEventDTOs.add(convertIncidentEventToIncidentEventDTO(incidentEvent,convertCriteria));
		}
		
		return incidentEventDTOs;

	}
	
	public IncidentEventDTO convertIncidentEventToIncidentEventDTO(IncidentEvent incidentEvent, IncidentEventConvertCriteriaDTO convertCriteria) {
		
		IncidentEventDTO incidentEventDTO = new IncidentEventDTO();

		incidentEventDTO.setIncidentEventId(incidentEvent.getIncidentEventId());

		incidentEventDTO.setIncidentId(incidentEvent.getIncidentId());

		incidentEventDTO.setEventType(incidentEvent.getEventType());

		incidentEventDTO.setDescription(incidentEvent.getDescription());

		incidentEventDTO.setOccurredAt(incidentEvent.getOccurredAt());
		
		return incidentEventDTO;
	}

	public ResultDTO updateIncidentEvent(IncidentEventDTO incidentEventDTO, RequestDTO requestDTO) {
		
		IncidentEvent incidentEvent = incidentEventDao.getById(incidentEventDTO.getIncidentEventId());
		
		incidentEvent.setIncidentEventId(ControllerUtils.setValue(incidentEvent.getIncidentEventId(), incidentEventDTO.getIncidentEventId()));
		
		incidentEvent.setIncidentId(ControllerUtils.setValue(incidentEvent.getIncidentId(), incidentEventDTO.getIncidentId()));
		
		incidentEvent.setEventType(ControllerUtils.setValue(incidentEvent.getEventType(), incidentEventDTO.getEventType()));
		
		incidentEvent.setDescription(ControllerUtils.setValue(incidentEvent.getDescription(), incidentEventDTO.getDescription()));
		
		incidentEvent.setOccurredAt(ControllerUtils.setValue(incidentEvent.getOccurredAt(), incidentEventDTO.getOccurredAt()));

        incidentEvent = incidentEventDao.save(incidentEvent);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public IncidentEventDTO getIncidentEventDTOById(Integer incidentEventId) {
	
		IncidentEvent incidentEvent = incidentEventDao.getById(incidentEventId);
		
		IncidentEventConvertCriteriaDTO convertCriteria = new IncidentEventConvertCriteriaDTO();
		return(this.convertIncidentEventToIncidentEventDTO(incidentEvent,convertCriteria));
	}

}
