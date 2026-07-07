package com.tebtebreservationsoneoneone.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowsePaymentMethodDTO {

	private Integer ownerId;

	private Integer paymentMethodId;

	private Integer paymentMethodStatus;
	
	private Integer nextOrPrevious;
}

