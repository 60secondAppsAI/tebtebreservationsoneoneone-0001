package com.tebtebreservationsoneoneone.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseShippingAddressDTO {

	private Integer ownerId;

	private Integer shippingAddressId;

	private Integer shippingAddressStatus;
	
	private Integer nextOrPrevious;
}

