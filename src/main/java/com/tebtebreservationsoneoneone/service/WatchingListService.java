package com.tebtebreservationsoneoneone.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.tebtebreservationsoneoneone.domain.WatchingList;
import com.tebtebreservationsoneoneone.dto.WatchingListDTO;
import com.tebtebreservationsoneoneone.dto.WatchingListSearchDTO;
import com.tebtebreservationsoneoneone.dto.WatchingListPageDTO;
import com.tebtebreservationsoneoneone.dto.WatchingListConvertCriteriaDTO;
import com.tebtebreservationsoneoneone.service.GenericService;
import com.tebtebreservationsoneoneone.dto.common.RequestDTO;
import com.tebtebreservationsoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface WatchingListService extends GenericService<WatchingList, Integer> {

	List<WatchingList> findAll();

	ResultDTO addWatchingList(WatchingListDTO watchingListDTO, RequestDTO requestDTO);

	ResultDTO updateWatchingList(WatchingListDTO watchingListDTO, RequestDTO requestDTO);

    Page<WatchingList> getAllWatchingLists(Pageable pageable);

    Page<WatchingList> getAllWatchingLists(Specification<WatchingList> spec, Pageable pageable);

	ResponseEntity<WatchingListPageDTO> getWatchingLists(WatchingListSearchDTO watchingListSearchDTO);
	
	List<WatchingListDTO> convertWatchingListsToWatchingListDTOs(List<WatchingList> watchingLists, WatchingListConvertCriteriaDTO convertCriteria);

	WatchingListDTO getWatchingListDTOById(Integer watchingListId);



	
}
