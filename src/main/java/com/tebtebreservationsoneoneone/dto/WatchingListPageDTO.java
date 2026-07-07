package com.tebtebreservationsoneoneone.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class WatchingListPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<WatchingListDTO> watchingLists;
}





