package com.tebtebreservationsoneoneone.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.tebtebreservationsoneoneone.util.Util;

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

import com.tebtebreservationsoneoneone.domain.ShippingAddress;
import com.tebtebreservationsoneoneone.dto.ShippingAddressDTO;
import com.tebtebreservationsoneoneone.dto.ShippingAddressSearchDTO;
import com.tebtebreservationsoneoneone.dto.ShippingAddressPageDTO;
import com.tebtebreservationsoneoneone.service.ShippingAddressService;
import com.tebtebreservationsoneoneone.dto.common.RequestDTO;
import com.tebtebreservationsoneoneone.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/shippingAddress")
@RestController
public class ShippingAddressController {

	private final static Logger logger = LoggerFactory.getLogger(ShippingAddressController.class);

	@Autowired
	ShippingAddressService shippingAddressService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ShippingAddress> getAll() {

		List<ShippingAddress> shippingAddresss = shippingAddressService.findAll();
		
		return shippingAddresss;	
	}

	@GetMapping(value = "/{shippingAddressId}")
	@ResponseBody
	public ShippingAddressDTO getShippingAddress(@PathVariable Integer shippingAddressId) {
		
		return (shippingAddressService.getShippingAddressDTOById(shippingAddressId));
	}

 	@RequestMapping(value = "/addShippingAddress", method = RequestMethod.POST)
	public ResponseEntity<?> addShippingAddress(@RequestBody ShippingAddressDTO shippingAddressDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = shippingAddressService.addShippingAddress(shippingAddressDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/shippingAddresss")
	public ResponseEntity<ShippingAddressPageDTO> getShippingAddresss(ShippingAddressSearchDTO shippingAddressSearchDTO) {
 
		return shippingAddressService.getShippingAddresss(shippingAddressSearchDTO);
	}	

	@RequestMapping(value = "/updateShippingAddress", method = RequestMethod.POST)
	public ResponseEntity<?> updateShippingAddress(@RequestBody ShippingAddressDTO shippingAddressDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = shippingAddressService.updateShippingAddress(shippingAddressDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
