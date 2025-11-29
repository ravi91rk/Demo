package com.rr.auth.productItem;

import com.rr.auth.payload.ApiResponse;
import com.rr.auth.payload.ClothPayload;

public interface ClothImpService {
	
	public ApiResponse addClothItem(ClothPayload payload, String userId);
}
