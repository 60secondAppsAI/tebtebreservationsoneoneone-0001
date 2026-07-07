package com.tebtebreservationsoneoneone.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.tebtebreservationsoneoneone.domain.ShippingAddress;
import com.tebtebreservationsoneoneone.dto.ShippingAddressDTO;
import com.tebtebreservationsoneoneone.dto.ShippingAddressSearchDTO;
import com.tebtebreservationsoneoneone.dto.ShippingAddressPageDTO;
import com.tebtebreservationsoneoneone.dto.ShippingAddressConvertCriteriaDTO;
import com.tebtebreservationsoneoneone.service.GenericService;
import com.tebtebreservationsoneoneone.dto.common.RequestDTO;
import com.tebtebreservationsoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ShippingAddressService extends GenericService<ShippingAddress, Integer> {

	List<ShippingAddress> findAll();

	ResultDTO addShippingAddress(ShippingAddressDTO shippingAddressDTO, RequestDTO requestDTO);

	ResultDTO updateShippingAddress(ShippingAddressDTO shippingAddressDTO, RequestDTO requestDTO);

    Page<ShippingAddress> getAllShippingAddresss(Pageable pageable);

    Page<ShippingAddress> getAllShippingAddresss(Specification<ShippingAddress> spec, Pageable pageable);

	ResponseEntity<ShippingAddressPageDTO> getShippingAddresss(ShippingAddressSearchDTO shippingAddressSearchDTO);
	
	List<ShippingAddressDTO> convertShippingAddresssToShippingAddressDTOs(List<ShippingAddress> shippingAddresss, ShippingAddressConvertCriteriaDTO convertCriteria);

	ShippingAddressDTO getShippingAddressDTOById(Integer shippingAddressId);



	
}
