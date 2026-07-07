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

import com.tebtebreservationsoneoneone.domain.WatchingList;
import com.tebtebreservationsoneoneone.dto.WatchingListDTO;
import com.tebtebreservationsoneoneone.dto.WatchingListSearchDTO;
import com.tebtebreservationsoneoneone.dto.WatchingListPageDTO;
import com.tebtebreservationsoneoneone.service.WatchingListService;
import com.tebtebreservationsoneoneone.dto.common.RequestDTO;
import com.tebtebreservationsoneoneone.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/watchingList")
@RestController
public class WatchingListController {

	private final static Logger logger = LoggerFactory.getLogger(WatchingListController.class);

	@Autowired
	WatchingListService watchingListService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<WatchingList> getAll() {

		List<WatchingList> watchingLists = watchingListService.findAll();
		
		return watchingLists;	
	}

	@GetMapping(value = "/{watchingListId}")
	@ResponseBody
	public WatchingListDTO getWatchingList(@PathVariable Integer watchingListId) {
		
		return (watchingListService.getWatchingListDTOById(watchingListId));
	}

 	@RequestMapping(value = "/addWatchingList", method = RequestMethod.POST)
	public ResponseEntity<?> addWatchingList(@RequestBody WatchingListDTO watchingListDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = watchingListService.addWatchingList(watchingListDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/watchingLists")
	public ResponseEntity<WatchingListPageDTO> getWatchingLists(WatchingListSearchDTO watchingListSearchDTO) {
 
		return watchingListService.getWatchingLists(watchingListSearchDTO);
	}	

	@RequestMapping(value = "/updateWatchingList", method = RequestMethod.POST)
	public ResponseEntity<?> updateWatchingList(@RequestBody WatchingListDTO watchingListDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = watchingListService.updateWatchingList(watchingListDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
