package com.IncidentApp.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.IncidentApp.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.IncidentApp.domain.IncidentResolution;
import com.IncidentApp.dto.IncidentResolutionDTO;
import com.IncidentApp.dto.IncidentResolutionSearchDTO;
import com.IncidentApp.dto.IncidentResolutionPageDTO;
import com.IncidentApp.service.IncidentResolutionService;
import com.IncidentApp.dto.common.RequestDTO;
import com.IncidentApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/incidentResolution")
@RestController
public class IncidentResolutionController {

	private final static Logger logger = LoggerFactory.getLogger(IncidentResolutionController.class);

	@Autowired
	IncidentResolutionService incidentResolutionService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<IncidentResolution> getAll() {

		List<IncidentResolution> incidentResolutions = incidentResolutionService.findAll();
		
		return incidentResolutions;	
	}

	@GetMapping(value = "/{incidentResolutionId}")
	@ResponseBody
	public IncidentResolutionDTO getIncidentResolution(@PathVariable Integer incidentResolutionId) {
		
		return (incidentResolutionService.getIncidentResolutionDTOById(incidentResolutionId));
	}

 	@RequestMapping(value = "/addIncidentResolution", method = RequestMethod.POST)
	public ResponseEntity<?> addIncidentResolution(@RequestBody IncidentResolutionDTO incidentResolutionDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = incidentResolutionService.addIncidentResolution(incidentResolutionDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/incidentResolutions")
	public ResponseEntity<IncidentResolutionPageDTO> getIncidentResolutions(IncidentResolutionSearchDTO incidentResolutionSearchDTO) {
 
		return incidentResolutionService.getIncidentResolutions(incidentResolutionSearchDTO);
	}	

	@RequestMapping(value = "/updateIncidentResolution", method = RequestMethod.POST)
	public ResponseEntity<?> updateIncidentResolution(@RequestBody IncidentResolutionDTO incidentResolutionDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = incidentResolutionService.updateIncidentResolution(incidentResolutionDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
