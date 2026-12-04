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
import com.IncidentApp.dao.IncidentResolutionDAO;
import com.IncidentApp.domain.IncidentResolution;
import com.IncidentApp.dto.IncidentResolutionDTO;
import com.IncidentApp.dto.IncidentResolutionSearchDTO;
import com.IncidentApp.dto.IncidentResolutionPageDTO;
import com.IncidentApp.dto.IncidentResolutionConvertCriteriaDTO;
import com.IncidentApp.dto.common.RequestDTO;
import com.IncidentApp.dto.common.ResultDTO;
import com.IncidentApp.service.IncidentResolutionService;
import com.IncidentApp.util.ControllerUtils;


@Service
public class IncidentResolutionServiceImpl extends GenericServiceImpl<IncidentResolution, Integer> implements IncidentResolutionService {

    private final static Logger logger = LoggerFactory.getLogger(IncidentResolutionServiceImpl.class);

	@Autowired
	IncidentResolutionDAO incidentResolutionDao;

	

	@Override
	public GenericDAO<IncidentResolution, Integer> getDAO() {
		return (GenericDAO<IncidentResolution, Integer>) incidentResolutionDao;
	}
	
	public List<IncidentResolution> findAll () {
		List<IncidentResolution> incidentResolutions = incidentResolutionDao.findAll();
		
		return incidentResolutions;	
		
	}

	public ResultDTO addIncidentResolution(IncidentResolutionDTO incidentResolutionDTO, RequestDTO requestDTO) {

		IncidentResolution incidentResolution = new IncidentResolution();

		incidentResolution.setIncidentResolutionId(incidentResolutionDTO.getIncidentResolutionId());

		incidentResolution.setIncidentId(incidentResolutionDTO.getIncidentId());

		incidentResolution.setRootCause(incidentResolutionDTO.getRootCause());

		incidentResolution.setResolution(incidentResolutionDTO.getResolution());

		incidentResolution.setResolvedAt(incidentResolutionDTO.getResolvedAt());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		incidentResolution = incidentResolutionDao.save(incidentResolution);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<IncidentResolution> getAllIncidentResolutions(Pageable pageable) {
		return incidentResolutionDao.findAll(pageable);
	}

	public Page<IncidentResolution> getAllIncidentResolutions(Specification<IncidentResolution> spec, Pageable pageable) {
		return incidentResolutionDao.findAll(spec, pageable);
	}

	public ResponseEntity<IncidentResolutionPageDTO> getIncidentResolutions(IncidentResolutionSearchDTO incidentResolutionSearchDTO) {
	
			Integer incidentResolutionId = incidentResolutionSearchDTO.getIncidentResolutionId(); 
 			Integer incidentId = incidentResolutionSearchDTO.getIncidentId(); 
 			String rootCause = incidentResolutionSearchDTO.getRootCause(); 
 			String resolution = incidentResolutionSearchDTO.getResolution(); 
 			Date resolvedAt = incidentResolutionSearchDTO.getResolvedAt();
 			String sortBy = incidentResolutionSearchDTO.getSortBy();
			String sortOrder = incidentResolutionSearchDTO.getSortOrder();
			String searchQuery = incidentResolutionSearchDTO.getSearchQuery();
			Integer page = incidentResolutionSearchDTO.getPage();
			Integer size = incidentResolutionSearchDTO.getSize();

	        Specification<IncidentResolution> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, incidentResolutionId, "incidentResolutionId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, incidentId, "incidentId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, rootCause, "rootCause"); 
			
			spec = ControllerUtils.andIfNecessary(spec, resolution, "resolution"); 
			
			spec = ControllerUtils.andIfNecessary(spec, resolvedAt, "resolvedAt");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("rootCause")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("resolution")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<IncidentResolution> incidentResolutions = this.getAllIncidentResolutions(spec, pageable);
		
		//System.out.println(String.valueOf(incidentResolutions.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(incidentResolutions.getTotalPages()));
		
		List<IncidentResolution> incidentResolutionsList = incidentResolutions.getContent();
		
		IncidentResolutionConvertCriteriaDTO convertCriteria = new IncidentResolutionConvertCriteriaDTO();
		List<IncidentResolutionDTO> incidentResolutionDTOs = this.convertIncidentResolutionsToIncidentResolutionDTOs(incidentResolutionsList,convertCriteria);
		
		IncidentResolutionPageDTO incidentResolutionPageDTO = new IncidentResolutionPageDTO();
		incidentResolutionPageDTO.setIncidentResolutions(incidentResolutionDTOs);
		incidentResolutionPageDTO.setTotalElements(incidentResolutions.getTotalElements());
		return ResponseEntity.ok(incidentResolutionPageDTO);
	}

	public List<IncidentResolutionDTO> convertIncidentResolutionsToIncidentResolutionDTOs(List<IncidentResolution> incidentResolutions, IncidentResolutionConvertCriteriaDTO convertCriteria) {
		
		List<IncidentResolutionDTO> incidentResolutionDTOs = new ArrayList<IncidentResolutionDTO>();
		
		for (IncidentResolution incidentResolution : incidentResolutions) {
			incidentResolutionDTOs.add(convertIncidentResolutionToIncidentResolutionDTO(incidentResolution,convertCriteria));
		}
		
		return incidentResolutionDTOs;

	}
	
	public IncidentResolutionDTO convertIncidentResolutionToIncidentResolutionDTO(IncidentResolution incidentResolution, IncidentResolutionConvertCriteriaDTO convertCriteria) {
		
		IncidentResolutionDTO incidentResolutionDTO = new IncidentResolutionDTO();

		incidentResolutionDTO.setIncidentResolutionId(incidentResolution.getIncidentResolutionId());

		incidentResolutionDTO.setIncidentId(incidentResolution.getIncidentId());

		incidentResolutionDTO.setRootCause(incidentResolution.getRootCause());

		incidentResolutionDTO.setResolution(incidentResolution.getResolution());

		incidentResolutionDTO.setResolvedAt(incidentResolution.getResolvedAt());
		
		return incidentResolutionDTO;
	}

	public ResultDTO updateIncidentResolution(IncidentResolutionDTO incidentResolutionDTO, RequestDTO requestDTO) {
		
		IncidentResolution incidentResolution = incidentResolutionDao.getById(incidentResolutionDTO.getIncidentResolutionId());
		
		incidentResolution.setIncidentResolutionId(ControllerUtils.setValue(incidentResolution.getIncidentResolutionId(), incidentResolutionDTO.getIncidentResolutionId()));
		
		incidentResolution.setIncidentId(ControllerUtils.setValue(incidentResolution.getIncidentId(), incidentResolutionDTO.getIncidentId()));
		
		incidentResolution.setRootCause(ControllerUtils.setValue(incidentResolution.getRootCause(), incidentResolutionDTO.getRootCause()));
		
		incidentResolution.setResolution(ControllerUtils.setValue(incidentResolution.getResolution(), incidentResolutionDTO.getResolution()));
		
		incidentResolution.setResolvedAt(ControllerUtils.setValue(incidentResolution.getResolvedAt(), incidentResolutionDTO.getResolvedAt()));

        incidentResolution = incidentResolutionDao.save(incidentResolution);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public IncidentResolutionDTO getIncidentResolutionDTOById(Integer incidentResolutionId) {
	
		IncidentResolution incidentResolution = incidentResolutionDao.getById(incidentResolutionId);
		
		IncidentResolutionConvertCriteriaDTO convertCriteria = new IncidentResolutionConvertCriteriaDTO();
		return(this.convertIncidentResolutionToIncidentResolutionDTO(incidentResolution,convertCriteria));
	}

}
