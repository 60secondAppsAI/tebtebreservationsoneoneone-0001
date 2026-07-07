package com.tebtebreservationsoneoneone.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseWatchingListDTO {

	private Integer ownerId;

	private Integer watchingListId;

	private Integer watchingListStatus;
	
	private Integer nextOrPrevious;
}

