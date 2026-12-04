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

import com.IncidentApp.domain.IncidentEvent;
import com.IncidentApp.dto.IncidentEventDTO;
import com.IncidentApp.dto.IncidentEventSearchDTO;
import com.IncidentApp.dto.IncidentEventPageDTO;
import com.IncidentApp.service.IncidentEventService;
import com.IncidentApp.dto.common.RequestDTO;
import com.IncidentApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/incidentEvent")
@RestController
public class IncidentEventController {

	private final static Logger logger = LoggerFactory.getLogger(IncidentEventController.class);

	@Autowired
	IncidentEventService incidentEventService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<IncidentEvent> getAll() {

		List<IncidentEvent> incidentEvents = incidentEventService.findAll();
		
		return incidentEvents;	
	}

	@GetMapping(value = "/{incidentEventId}")
	@ResponseBody
	public IncidentEventDTO getIncidentEvent(@PathVariable Integer incidentEventId) {
		
		return (incidentEventService.getIncidentEventDTOById(incidentEventId));
	}

 	@RequestMapping(value = "/addIncidentEvent", method = RequestMethod.POST)
	public ResponseEntity<?> addIncidentEvent(@RequestBody IncidentEventDTO incidentEventDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = incidentEventService.addIncidentEvent(incidentEventDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/incidentEvents")
	public ResponseEntity<IncidentEventPageDTO> getIncidentEvents(IncidentEventSearchDTO incidentEventSearchDTO) {
 
		return incidentEventService.getIncidentEvents(incidentEventSearchDTO);
	}	

	@RequestMapping(value = "/updateIncidentEvent", method = RequestMethod.POST)
	public ResponseEntity<?> updateIncidentEvent(@RequestBody IncidentEventDTO incidentEventDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = incidentEventService.updateIncidentEvent(incidentEventDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
