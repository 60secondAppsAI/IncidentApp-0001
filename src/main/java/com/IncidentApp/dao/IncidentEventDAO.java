package com.IncidentApp.dao;

import java.util.List;
import java.util.Date;

import com.IncidentApp.dao.GenericDAO;
import com.IncidentApp.domain.IncidentEvent;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface IncidentEventDAO extends GenericDAO<IncidentEvent, Integer> {
  
	List<IncidentEvent> findAll();
	


}

