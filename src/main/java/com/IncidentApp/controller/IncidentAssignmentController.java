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

import com.IncidentApp.domain.IncidentAssignment;
import com.IncidentApp.dto.IncidentAssignmentDTO;
import com.IncidentApp.dto.IncidentAssignmentSearchDTO;
import com.IncidentApp.dto.IncidentAssignmentPageDTO;
import com.IncidentApp.service.IncidentAssignmentService;
import com.IncidentApp.dto.common.RequestDTO;
import com.IncidentApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/incidentAssignment")
@RestController
public class IncidentAssignmentController {

	private final static Logger logger = LoggerFactory.getLogger(IncidentAssignmentController.class);

	@Autowired
	IncidentAssignmentService incidentAssignmentService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<IncidentAssignment> getAll() {

		List<IncidentAssignment> incidentAssignments = incidentAssignmentService.findAll();
		
		return incidentAssignments;	
	}

	@GetMapping(value = "/{incidentAssignmentId}")
	@ResponseBody
	public IncidentAssignmentDTO getIncidentAssignment(@PathVariable Integer incidentAssignmentId) {
		
		return (incidentAssignmentService.getIncidentAssignmentDTOById(incidentAssignmentId));
	}

 	@RequestMapping(value = "/addIncidentAssignment", method = RequestMethod.POST)
	public ResponseEntity<?> addIncidentAssignment(@RequestBody IncidentAssignmentDTO incidentAssignmentDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = incidentAssignmentService.addIncidentAssignment(incidentAssignmentDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/incidentAssignments")
	public ResponseEntity<IncidentAssignmentPageDTO> getIncidentAssignments(IncidentAssignmentSearchDTO incidentAssignmentSearchDTO) {
 
		return incidentAssignmentService.getIncidentAssignments(incidentAssignmentSearchDTO);
	}	

	@RequestMapping(value = "/updateIncidentAssignment", method = RequestMethod.POST)
	public ResponseEntity<?> updateIncidentAssignment(@RequestBody IncidentAssignmentDTO incidentAssignmentDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = incidentAssignmentService.updateIncidentAssignment(incidentAssignmentDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
