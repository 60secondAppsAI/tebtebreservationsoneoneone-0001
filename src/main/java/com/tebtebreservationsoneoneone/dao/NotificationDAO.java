package com.tebtebreservationsoneoneone.dao;

import java.util.List;
import java.util.Date;

import com.tebtebreservationsoneoneone.dao.GenericDAO;
import com.tebtebreservationsoneoneone.domain.Notification;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface NotificationDAO extends GenericDAO<Notification, Integer> {
  
	List<Notification> findAll();
	


}

