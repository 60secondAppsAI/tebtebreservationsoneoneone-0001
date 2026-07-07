package com.tebtebreservationsoneoneone.dao;

import java.util.List;
import java.util.Date;

import com.tebtebreservationsoneoneone.dao.GenericDAO;
import com.tebtebreservationsoneoneone.domain.Category;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface CategoryDAO extends GenericDAO<Category, Integer> {
  
	List<Category> findAll();
	


}

