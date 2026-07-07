package com.tebtebreservationsoneoneone.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.tebtebreservationsoneoneone.dao.GenericDAO;
import com.tebtebreservationsoneoneone.service.GenericService;
import com.tebtebreservationsoneoneone.service.impl.GenericServiceImpl;
import com.tebtebreservationsoneoneone.dao.WatchingListDAO;
import com.tebtebreservationsoneoneone.domain.WatchingList;
import com.tebtebreservationsoneoneone.dto.WatchingListDTO;
import com.tebtebreservationsoneoneone.dto.WatchingListSearchDTO;
import com.tebtebreservationsoneoneone.dto.WatchingListPageDTO;
import com.tebtebreservationsoneoneone.dto.WatchingListConvertCriteriaDTO;
import com.tebtebreservationsoneoneone.dto.common.RequestDTO;
import com.tebtebreservationsoneoneone.dto.common.ResultDTO;
import com.tebtebreservationsoneoneone.service.WatchingListService;
import com.tebtebreservationsoneoneone.util.ControllerUtils;


@Service
public class WatchingListServiceImpl extends GenericServiceImpl<WatchingList, Integer> implements WatchingListService {

    private final static Logger logger = LoggerFactory.getLogger(WatchingListServiceImpl.class);

	@Autowired
	WatchingListDAO watchingListDao;

	

	@Override
	public GenericDAO<WatchingList, Integer> getDAO() {
		return (GenericDAO<WatchingList, Integer>) watchingListDao;
	}
	
	public List<WatchingList> findAll () {
		List<WatchingList> watchingLists = watchingListDao.findAll();
		
		return watchingLists;	
		
	}

	public ResultDTO addWatchingList(WatchingListDTO watchingListDTO, RequestDTO requestDTO) {

		WatchingList watchingList = new WatchingList();

		watchingList.setWatchingListId(watchingListDTO.getWatchingListId());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		watchingList = watchingListDao.save(watchingList);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<WatchingList> getAllWatchingLists(Pageable pageable) {
		return watchingListDao.findAll(pageable);
	}

	public Page<WatchingList> getAllWatchingLists(Specification<WatchingList> spec, Pageable pageable) {
		return watchingListDao.findAll(spec, pageable);
	}

	public ResponseEntity<WatchingListPageDTO> getWatchingLists(WatchingListSearchDTO watchingListSearchDTO) {
	
			Integer watchingListId = watchingListSearchDTO.getWatchingListId(); 
 			String sortBy = watchingListSearchDTO.getSortBy();
			String sortOrder = watchingListSearchDTO.getSortOrder();
			String searchQuery = watchingListSearchDTO.getSearchQuery();
			Integer page = watchingListSearchDTO.getPage();
			Integer size = watchingListSearchDTO.getSize();

	        Specification<WatchingList> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, watchingListId, "watchingListId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<WatchingList> watchingLists = this.getAllWatchingLists(spec, pageable);
		
		//System.out.println(String.valueOf(watchingLists.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(watchingLists.getTotalPages()));
		
		List<WatchingList> watchingListsList = watchingLists.getContent();
		
		WatchingListConvertCriteriaDTO convertCriteria = new WatchingListConvertCriteriaDTO();
		List<WatchingListDTO> watchingListDTOs = this.convertWatchingListsToWatchingListDTOs(watchingListsList,convertCriteria);
		
		WatchingListPageDTO watchingListPageDTO = new WatchingListPageDTO();
		watchingListPageDTO.setWatchingLists(watchingListDTOs);
		watchingListPageDTO.setTotalElements(watchingLists.getTotalElements());
		return ResponseEntity.ok(watchingListPageDTO);
	}

	public List<WatchingListDTO> convertWatchingListsToWatchingListDTOs(List<WatchingList> watchingLists, WatchingListConvertCriteriaDTO convertCriteria) {
		
		List<WatchingListDTO> watchingListDTOs = new ArrayList<WatchingListDTO>();
		
		for (WatchingList watchingList : watchingLists) {
			watchingListDTOs.add(convertWatchingListToWatchingListDTO(watchingList,convertCriteria));
		}
		
		return watchingListDTOs;

	}
	
	public WatchingListDTO convertWatchingListToWatchingListDTO(WatchingList watchingList, WatchingListConvertCriteriaDTO convertCriteria) {
		
		WatchingListDTO watchingListDTO = new WatchingListDTO();

		watchingListDTO.setWatchingListId(watchingList.getWatchingListId());
		
		return watchingListDTO;
	}

	public ResultDTO updateWatchingList(WatchingListDTO watchingListDTO, RequestDTO requestDTO) {
		
		WatchingList watchingList = watchingListDao.getById(watchingListDTO.getWatchingListId());
		
		watchingList.setWatchingListId(ControllerUtils.setValue(watchingList.getWatchingListId(), watchingListDTO.getWatchingListId()));

        watchingList = watchingListDao.save(watchingList);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public WatchingListDTO getWatchingListDTOById(Integer watchingListId) {
	
		WatchingList watchingList = watchingListDao.getById(watchingListId);
		
		WatchingListConvertCriteriaDTO convertCriteria = new WatchingListConvertCriteriaDTO();
		return(this.convertWatchingListToWatchingListDTO(watchingList,convertCriteria));
	}

}
