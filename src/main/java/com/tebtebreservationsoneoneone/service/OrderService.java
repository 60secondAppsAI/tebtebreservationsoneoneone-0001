package com.tebtebreservationsoneoneone.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.tebtebreservationsoneoneone.domain.Order;
import com.tebtebreservationsoneoneone.dto.OrderDTO;
import com.tebtebreservationsoneoneone.dto.OrderSearchDTO;
import com.tebtebreservationsoneoneone.dto.OrderPageDTO;
import com.tebtebreservationsoneoneone.dto.OrderConvertCriteriaDTO;
import com.tebtebreservationsoneoneone.service.GenericService;
import com.tebtebreservationsoneoneone.dto.common.RequestDTO;
import com.tebtebreservationsoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface OrderService extends GenericService<Order, Integer> {

	List<Order> findAll();

	ResultDTO addOrder(OrderDTO orderDTO, RequestDTO requestDTO);

	ResultDTO updateOrder(OrderDTO orderDTO, RequestDTO requestDTO);

    Page<Order> getAllOrders(Pageable pageable);

    Page<Order> getAllOrders(Specification<Order> spec, Pageable pageable);

	ResponseEntity<OrderPageDTO> getOrders(OrderSearchDTO orderSearchDTO);
	
	List<OrderDTO> convertOrdersToOrderDTOs(List<Order> orders, OrderConvertCriteriaDTO convertCriteria);

	OrderDTO getOrderDTOById(Integer orderId);



	
}
