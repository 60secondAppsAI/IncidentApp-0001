package com.IncidentApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.IncidentApp.domain.IncidentResolution;
import com.IncidentApp.dto.IncidentResolutionDTO;
import com.IncidentApp.dto.IncidentResolutionSearchDTO;
import com.IncidentApp.dto.IncidentResolutionPageDTO;
import com.IncidentApp.dto.IncidentResolutionConvertCriteriaDTO;
import com.IncidentApp.service.GenericService;
import com.IncidentApp.dto.common.RequestDTO;
import com.IncidentApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface IncidentResolutionService extends GenericService<IncidentResolution, Integer> {

	List<IncidentResolution> findAll();

	ResultDTO addIncidentResolution(IncidentResolutionDTO incidentResolutionDTO, RequestDTO requestDTO);

	ResultDTO updateIncidentResolution(IncidentResolutionDTO incidentResolutionDTO, RequestDTO requestDTO);

    Page<IncidentResolution> getAllIncidentResolutions(Pageable pageable);

    Page<IncidentResolution> getAllIncidentResolutions(Specification<IncidentResolution> spec, Pageable pageable);

	ResponseEntity<IncidentResolutionPageDTO> getIncidentResolutions(IncidentResolutionSearchDTO incidentResolutionSearchDTO);
	
	List<IncidentResolutionDTO> convertIncidentResolutionsToIncidentResolutionDTOs(List<IncidentResolution> incidentResolutions, IncidentResolutionConvertCriteriaDTO convertCriteria);

	IncidentResolutionDTO getIncidentResolutionDTOById(Integer incidentResolutionId);



	
}
