package com.rr.auth.productItem;

import com.rr.auth.payload.ApiResponse;
import com.rr.auth.payload.JeweleryPayload;

public interface JeweleryImpService {
	
	public ApiResponse addJewelryItem(JeweleryPayload payload, String userId);
}
