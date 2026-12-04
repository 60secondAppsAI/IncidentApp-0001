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
import com.IncidentApp.dao.IncidentDAO;
import com.IncidentApp.domain.Incident;
import com.IncidentApp.dto.IncidentDTO;
import com.IncidentApp.dto.IncidentSearchDTO;
import com.IncidentApp.dto.IncidentPageDTO;
import com.IncidentApp.dto.IncidentConvertCriteriaDTO;
import com.IncidentApp.dto.common.RequestDTO;
import com.IncidentApp.dto.common.ResultDTO;
import com.IncidentApp.service.IncidentService;
import com.IncidentApp.util.ControllerUtils;


@Service
public class IncidentServiceImpl extends GenericServiceImpl<Incident, Integer> implements IncidentService {

    private final static Logger logger = LoggerFactory.getLogger(IncidentServiceImpl.class);

	@Autowired
	IncidentDAO incidentDao;

	

	@Override
	public GenericDAO<Incident, Integer> getDAO() {
		return (GenericDAO<Incident, Integer>) incidentDao;
	}
	
	public List<Incident> findAll () {
		List<Incident> incidents = incidentDao.findAll();
		
		return incidents;	
		
	}

	public ResultDTO addIncident(IncidentDTO incidentDTO, RequestDTO requestDTO) {

		Incident incident = new Incident();

		incident.setIncidentId(incidentDTO.getIncidentId());

		incident.setTitle(incidentDTO.getTitle());

		incident.setDescription(incidentDTO.getDescription());

		incident.setSeverity(incidentDTO.getSeverity());

		incident.setStatus(incidentDTO.getStatus());

		incident.setDetectedAt(incidentDTO.getDetectedAt());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		incident = incidentDao.save(incident);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Incident> getAllIncidents(Pageable pageable) {
		return incidentDao.findAll(pageable);
	}

	public Page<Incident> getAllIncidents(Specification<Incident> spec, Pageable pageable) {
		return incidentDao.findAll(spec, pageable);
	}

	public ResponseEntity<IncidentPageDTO> getIncidents(IncidentSearchDTO incidentSearchDTO) {
	
			Integer incidentId = incidentSearchDTO.getIncidentId(); 
 			String title = incidentSearchDTO.getTitle(); 
 			String description = incidentSearchDTO.getDescription(); 
 			String severity = incidentSearchDTO.getSeverity(); 
 			String status = incidentSearchDTO.getStatus(); 
 			Date detectedAt = incidentSearchDTO.getDetectedAt();
 			String sortBy = incidentSearchDTO.getSortBy();
			String sortOrder = incidentSearchDTO.getSortOrder();
			String searchQuery = incidentSearchDTO.getSearchQuery();
			Integer page = incidentSearchDTO.getPage();
			Integer size = incidentSearchDTO.getSize();

	        Specification<Incident> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, incidentId, "incidentId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, title, "title"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			
			spec = ControllerUtils.andIfNecessary(spec, severity, "severity"); 
			
			spec = ControllerUtils.andIfNecessary(spec, status, "status"); 
			
			spec = ControllerUtils.andIfNecessary(spec, detectedAt, "detectedAt");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("title")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("severity")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("status")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Incident> incidents = this.getAllIncidents(spec, pageable);
		
		//System.out.println(String.valueOf(incidents.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(incidents.getTotalPages()));
		
		List<Incident> incidentsList = incidents.getContent();
		
		IncidentConvertCriteriaDTO convertCriteria = new IncidentConvertCriteriaDTO();
		List<IncidentDTO> incidentDTOs = this.convertIncidentsToIncidentDTOs(incidentsList,convertCriteria);
		
		IncidentPageDTO incidentPageDTO = new IncidentPageDTO();
		incidentPageDTO.setIncidents(incidentDTOs);
		incidentPageDTO.setTotalElements(incidents.getTotalElements());
		return ResponseEntity.ok(incidentPageDTO);
	}

	public List<IncidentDTO> convertIncidentsToIncidentDTOs(List<Incident> incidents, IncidentConvertCriteriaDTO convertCriteria) {
		
		List<IncidentDTO> incidentDTOs = new ArrayList<IncidentDTO>();
		
		for (Incident incident : incidents) {
			incidentDTOs.add(convertIncidentToIncidentDTO(incident,convertCriteria));
		}
		
		return incidentDTOs;

	}
	
	public IncidentDTO convertIncidentToIncidentDTO(Incident incident, IncidentConvertCriteriaDTO convertCriteria) {
		
		IncidentDTO incidentDTO = new IncidentDTO();

		incidentDTO.setIncidentId(incident.getIncidentId());

		incidentDTO.setTitle(incident.getTitle());

		incidentDTO.setDescription(incident.getDescription());

		incidentDTO.setSeverity(incident.getSeverity());

		incidentDTO.setStatus(incident.getStatus());

		incidentDTO.setDetectedAt(incident.getDetectedAt());
		
		return incidentDTO;
	}

	public ResultDTO updateIncident(IncidentDTO incidentDTO, RequestDTO requestDTO) {
		
		Incident incident = incidentDao.getById(incidentDTO.getIncidentId());
		
		incident.setIncidentId(ControllerUtils.setValue(incident.getIncidentId(), incidentDTO.getIncidentId()));
		
		incident.setTitle(ControllerUtils.setValue(incident.getTitle(), incidentDTO.getTitle()));
		
		incident.setDescription(ControllerUtils.setValue(incident.getDescription(), incidentDTO.getDescription()));
		
		incident.setSeverity(ControllerUtils.setValue(incident.getSeverity(), incidentDTO.getSeverity()));
		
		incident.setStatus(ControllerUtils.setValue(incident.getStatus(), incidentDTO.getStatus()));
		
		incident.setDetectedAt(ControllerUtils.setValue(incident.getDetectedAt(), incidentDTO.getDetectedAt()));

        incident = incidentDao.save(incident);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public IncidentDTO getIncidentDTOById(Integer incidentId) {
	
		Incident incident = incidentDao.getById(incidentId);
		
		IncidentConvertCriteriaDTO convertCriteria = new IncidentConvertCriteriaDTO();
		return(this.convertIncidentToIncidentDTO(incident,convertCriteria));
	}

}
