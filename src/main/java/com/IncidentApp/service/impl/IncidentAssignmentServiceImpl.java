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
import com.IncidentApp.dao.IncidentAssignmentDAO;
import com.IncidentApp.domain.IncidentAssignment;
import com.IncidentApp.dto.IncidentAssignmentDTO;
import com.IncidentApp.dto.IncidentAssignmentSearchDTO;
import com.IncidentApp.dto.IncidentAssignmentPageDTO;
import com.IncidentApp.dto.IncidentAssignmentConvertCriteriaDTO;
import com.IncidentApp.dto.common.RequestDTO;
import com.IncidentApp.dto.common.ResultDTO;
import com.IncidentApp.service.IncidentAssignmentService;
import com.IncidentApp.util.ControllerUtils;


@Service
public class IncidentAssignmentServiceImpl extends GenericServiceImpl<IncidentAssignment, Integer> implements IncidentAssignmentService {

    private final static Logger logger = LoggerFactory.getLogger(IncidentAssignmentServiceImpl.class);

	@Autowired
	IncidentAssignmentDAO incidentAssignmentDao;

	

	@Override
	public GenericDAO<IncidentAssignment, Integer> getDAO() {
		return (GenericDAO<IncidentAssignment, Integer>) incidentAssignmentDao;
	}
	
	public List<IncidentAssignment> findAll () {
		List<IncidentAssignment> incidentAssignments = incidentAssignmentDao.findAll();
		
		return incidentAssignments;	
		
	}

	public ResultDTO addIncidentAssignment(IncidentAssignmentDTO incidentAssignmentDTO, RequestDTO requestDTO) {

		IncidentAssignment incidentAssignment = new IncidentAssignment();

		incidentAssignment.setIncidentAssignmentId(incidentAssignmentDTO.getIncidentAssignmentId());

		incidentAssignment.setIncidentId(incidentAssignmentDTO.getIncidentId());

		incidentAssignment.setAssignedTo(incidentAssignmentDTO.getAssignedTo());

		incidentAssignment.setAssignedAt(incidentAssignmentDTO.getAssignedAt());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		incidentAssignment = incidentAssignmentDao.save(incidentAssignment);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<IncidentAssignment> getAllIncidentAssignments(Pageable pageable) {
		return incidentAssignmentDao.findAll(pageable);
	}

	public Page<IncidentAssignment> getAllIncidentAssignments(Specification<IncidentAssignment> spec, Pageable pageable) {
		return incidentAssignmentDao.findAll(spec, pageable);
	}

	public ResponseEntity<IncidentAssignmentPageDTO> getIncidentAssignments(IncidentAssignmentSearchDTO incidentAssignmentSearchDTO) {
	
			Integer incidentAssignmentId = incidentAssignmentSearchDTO.getIncidentAssignmentId(); 
 			Integer incidentId = incidentAssignmentSearchDTO.getIncidentId(); 
 			String assignedTo = incidentAssignmentSearchDTO.getAssignedTo(); 
 			Date assignedAt = incidentAssignmentSearchDTO.getAssignedAt();
 			String sortBy = incidentAssignmentSearchDTO.getSortBy();
			String sortOrder = incidentAssignmentSearchDTO.getSortOrder();
			String searchQuery = incidentAssignmentSearchDTO.getSearchQuery();
			Integer page = incidentAssignmentSearchDTO.getPage();
			Integer size = incidentAssignmentSearchDTO.getSize();

	        Specification<IncidentAssignment> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, incidentAssignmentId, "incidentAssignmentId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, incidentId, "incidentId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, assignedTo, "assignedTo"); 
			
			spec = ControllerUtils.andIfNecessary(spec, assignedAt, "assignedAt");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("assignedTo")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<IncidentAssignment> incidentAssignments = this.getAllIncidentAssignments(spec, pageable);
		
		//System.out.println(String.valueOf(incidentAssignments.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(incidentAssignments.getTotalPages()));
		
		List<IncidentAssignment> incidentAssignmentsList = incidentAssignments.getContent();
		
		IncidentAssignmentConvertCriteriaDTO convertCriteria = new IncidentAssignmentConvertCriteriaDTO();
		List<IncidentAssignmentDTO> incidentAssignmentDTOs = this.convertIncidentAssignmentsToIncidentAssignmentDTOs(incidentAssignmentsList,convertCriteria);
		
		IncidentAssignmentPageDTO incidentAssignmentPageDTO = new IncidentAssignmentPageDTO();
		incidentAssignmentPageDTO.setIncidentAssignments(incidentAssignmentDTOs);
		incidentAssignmentPageDTO.setTotalElements(incidentAssignments.getTotalElements());
		return ResponseEntity.ok(incidentAssignmentPageDTO);
	}

	public List<IncidentAssignmentDTO> convertIncidentAssignmentsToIncidentAssignmentDTOs(List<IncidentAssignment> incidentAssignments, IncidentAssignmentConvertCriteriaDTO convertCriteria) {
		
		List<IncidentAssignmentDTO> incidentAssignmentDTOs = new ArrayList<IncidentAssignmentDTO>();
		
		for (IncidentAssignment incidentAssignment : incidentAssignments) {
			incidentAssignmentDTOs.add(convertIncidentAssignmentToIncidentAssignmentDTO(incidentAssignment,convertCriteria));
		}
		
		return incidentAssignmentDTOs;

	}
	
	public IncidentAssignmentDTO convertIncidentAssignmentToIncidentAssignmentDTO(IncidentAssignment incidentAssignment, IncidentAssignmentConvertCriteriaDTO convertCriteria) {
		
		IncidentAssignmentDTO incidentAssignmentDTO = new IncidentAssignmentDTO();

		incidentAssignmentDTO.setIncidentAssignmentId(incidentAssignment.getIncidentAssignmentId());

		incidentAssignmentDTO.setIncidentId(incidentAssignment.getIncidentId());

		incidentAssignmentDTO.setAssignedTo(incidentAssignment.getAssignedTo());

		incidentAssignmentDTO.setAssignedAt(incidentAssignment.getAssignedAt());
		
		return incidentAssignmentDTO;
	}

	public ResultDTO updateIncidentAssignment(IncidentAssignmentDTO incidentAssignmentDTO, RequestDTO requestDTO) {
		
		IncidentAssignment incidentAssignment = incidentAssignmentDao.getById(incidentAssignmentDTO.getIncidentAssignmentId());
		
		incidentAssignment.setIncidentAssignmentId(ControllerUtils.setValue(incidentAssignment.getIncidentAssignmentId(), incidentAssignmentDTO.getIncidentAssignmentId()));
		
		incidentAssignment.setIncidentId(ControllerUtils.setValue(incidentAssignment.getIncidentId(), incidentAssignmentDTO.getIncidentId()));
		
		incidentAssignment.setAssignedTo(ControllerUtils.setValue(incidentAssignment.getAssignedTo(), incidentAssignmentDTO.getAssignedTo()));
		
		incidentAssignment.setAssignedAt(ControllerUtils.setValue(incidentAssignment.getAssignedAt(), incidentAssignmentDTO.getAssignedAt()));

        incidentAssignment = incidentAssignmentDao.save(incidentAssignment);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public IncidentAssignmentDTO getIncidentAssignmentDTOById(Integer incidentAssignmentId) {
	
		IncidentAssignment incidentAssignment = incidentAssignmentDao.getById(incidentAssignmentId);
		
		IncidentAssignmentConvertCriteriaDTO convertCriteria = new IncidentAssignmentConvertCriteriaDTO();
		return(this.convertIncidentAssignmentToIncidentAssignmentDTO(incidentAssignment,convertCriteria));
	}

}
