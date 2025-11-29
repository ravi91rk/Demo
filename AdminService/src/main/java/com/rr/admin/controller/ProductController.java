package com.rr.admin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rr.admin.payload.ApiResponse;
import com.rr.admin.payload.ClothPayload;
import com.rr.admin.payload.ClothService;
import com.rr.admin.payload.JeweleryPayload;
import com.rr.admin.service.JeweleryService;

@RestController
@RequestMapping("/product")
public class ProductController {

	
	@Autowired
	private ClothService clothService;
	@Autowired
	private JeweleryService jeweleryService;
	
	
	@GetMapping("/fetchAllProduct")
	public ApiResponse fetchAllProduct() {
		return jeweleryService.fetchAllProduct();
	}
	
	@GetMapping("/fetchJeweleryProduct")
	public ApiResponse fetchJeweleryProduct(@RequestParam String category) {
		return jeweleryService.fetchJeweleryProduct(category);
	}
	
	@PostMapping(value = "/uploadProduct", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ApiResponse uploadProduct(@ModelAttribute JeweleryPayload payload, @RequestHeader("userId") String userId) {
		return jeweleryService.addJewelryItem(payload, userId);

	}
	
	@PostMapping(value = "/uploadClothProduct", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ApiResponse uploadClothProduct(@ModelAttribute ClothPayload payload, @RequestHeader("userId") String userId)
	{
		return clothService.addClothItem(payload, userId);

	}
	
	@GetMapping("/fetchClothProduct")
	public ApiResponse fetchClothProduct() {
		return clothService.fetchClothProduct();
	}
	
	
	@GetMapping("/fetchClothByCategory")
	public ApiResponse fetchByCategory(@RequestParam String category) {
	    return clothService.fetchByCategory(category);
	}

}
