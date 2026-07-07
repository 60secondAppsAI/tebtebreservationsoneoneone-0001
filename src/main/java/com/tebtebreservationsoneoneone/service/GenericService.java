package com.tebtebreservationsoneoneone.service;

import com.tebtebreservationsoneoneone.dao.GenericDAO;

public interface GenericService<T, ID> {

    abstract GenericDAO<T, ID> getDAO();

    T getById(Integer id) ;

}