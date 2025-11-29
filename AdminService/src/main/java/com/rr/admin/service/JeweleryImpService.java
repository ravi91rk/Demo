package com.rr.admin.service;

import com.rr.admin.payload.ApiResponse;
import com.rr.admin.payload.JeweleryPayload;

public interface JeweleryImpService {

	public ApiResponse addJewelryItem(JeweleryPayload payload, String userId);
}
