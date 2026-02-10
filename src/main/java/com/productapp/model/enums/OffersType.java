package com.productapp.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;


public enum OffersType {
	CB("CASH BACK"),
	NCE("NO COST EMI"),
	BO("BANK OFFER"),
	PO("PARTNER OFFER");

	public String getOfferName() {
		return offerName;
	}

	OffersType(String offerName) {
		this.offerName = offerName;
	}

	private String offerName;
//	public String getOfferName() {
//		return offerName;
//	}
}
