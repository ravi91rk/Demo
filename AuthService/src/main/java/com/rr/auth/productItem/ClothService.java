package com.rr.auth.productItem;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.List;

import org.apache.hc.core5.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.rr.auth.dto.ClothDto;
import com.rr.auth.dto.JewelryDto;
import com.rr.auth.model.ClothItem;
import com.rr.auth.model.JewelryItem;
import com.rr.auth.payload.ApiResponse;
import com.rr.auth.payload.ClothPayload;
import com.rr.auth.repository.ClothRepositry;
import com.rr.auth.util.CommonService;

@Service
public class ClothService implements ClothImpService
{

	@Autowired
	private CommonService commonService;
	
	@Autowired
	private ClothRepositry clothRepositry;
	
	@Override
	public ApiResponse addClothItem(ClothPayload payload, String userId) 
	{
		// TODO Auto-generated method stub
		try {
			ClothItem clothItem= new ClothItem();
			clothItem.setClothName(payload.getClothName());
			clothItem.setUserId(userId);
			clothItem.setClothMaterialType(payload.getClothMaterialType());
			clothItem.setClothCategory(payload.getClothCategory());
			clothItem.setClothSubCategory(payload.getClothSubCategory());
			clothItem.setClothColors(payload.getClothColors());
			clothItem.setClothSize(payload.getClothSize());
			clothItem.setClothStock(payload.getClothStock());
			clothItem.setClothSellingPrice(payload.getClothSellingPrice());
			clothItem.setClothOfferPrice(payload.getClothOfferPrice());
			clothItem.setClothDescription(payload.getClothDescription());
			
			// Convert uploaded files → Base64
			if (payload.getProductImageList() != null && !payload.getProductImageList().isEmpty()) {
				int index = 0;
				for (MultipartFile file : payload.getProductImageList()) {
					if (file != null && !file.isEmpty()) {
						String base64 = Base64.getEncoder().encodeToString(file.getBytes());

						switch (index) {
						case 0 -> clothItem.setClothImage(base64);
						case 1 -> clothItem.setClothImage1(base64);
						case 2 -> clothItem.setClothImage2(base64);
						case 3 -> clothItem.setClothImage3(base64);
						case 4 -> clothItem.setClothImage4(base64);
						}
						index++;
					}
				}
			}
			clothRepositry.save(clothItem);
			return new ApiResponse(true, "SUCCESS", HttpStatus.SC_OK, "Successfully uploaded the product",
					Collections.emptyList());
		} catch (IOException e) {
			return new ApiResponse(false, "ERROR", HttpStatus.SC_INTERNAL_SERVER_ERROR,
					"Error reading image file: " + e.getMessage(), Collections.emptyList());
		} catch (Exception e) {
			return new ApiResponse(false, "ERROR", HttpStatus.SC_INTERNAL_SERVER_ERROR,
					"Exception while uploading product: " + e.getMessage(), Collections.emptyList());
		}
	}
    public ApiResponse fetchClothProduct() {
		List<ClothDto> response = new ArrayList<>();
		try {
			List<ClothItem> allClothProduct = clothRepositry.findAll();
			allClothProduct.forEach(product -> {
				ClothDto dto =new ClothDto();
				dto.setClothName(product.getClothName());
				dto.setClothCategory(product.getClothCategory());
				dto.setClothSubCategory(product.getClothSubCategory());
				dto.setClothMaterialType(product.getClothMaterialType());
				dto.setClothColors(product.getClothColors());
				dto.setClothDescription(product.getClothDescription());
				dto.setClothSellingPrice(product.getClothSellingPrice());
				dto.setClothOfferPrice(product.getClothOfferPrice());
				dto.setClothStock(product.getClothStock());
				dto.setClothSize(product.getClothSize());
				
				dto.setImage(commonService.convertBase64intoIMG(product.getClothImage()));
				dto.setImage1(commonService.convertBase64intoIMG(product.getClothImage1()));
				dto.setImage2(commonService.convertBase64intoIMG(product.getClothImage2()));
				dto.setImage3(commonService.convertBase64intoIMG(product.getClothImage3()));
				dto.setImage4(commonService.convertBase64intoIMG(product.getClothImage4()));
				response.add(dto);
			});
			return new ApiResponse(true, "SUCCESS", HttpStatus.SC_OK, response, Collections.emptyList());
		} catch (Exception e) {
			return new ApiResponse(false, "ERROR", HttpStatus.SC_OK, "Pr is not Present", Collections.emptyList());
		}

	}
    
    
    public ApiResponse fetchByCategory(String category) {
    	System.out.println("category"+category);
		List<ClothDto> response = new ArrayList<>();
		try {
			List<ClothItem> allClothProduct = clothRepositry.findByClothSubCategory(category);
			if (allClothProduct.isEmpty()) {
			    System.out.println("No records found!");
			} else {
			    System.out.println("Records found: " + allClothProduct.size());
			}
			allClothProduct.forEach(product -> {
				ClothDto dto =new ClothDto();
				dto.setClothName(product.getClothName());
				dto.setClothCategory(product.getClothCategory());
				dto.setClothSubCategory(product.getClothSubCategory());
				dto.setClothMaterialType(product.getClothMaterialType());
				dto.setClothColors(product.getClothColors());
				dto.setClothDescription(product.getClothDescription());
				dto.setClothSellingPrice(product.getClothSellingPrice());
				dto.setClothOfferPrice(product.getClothOfferPrice());
				dto.setClothStock(product.getClothStock());
				dto.setClothSize(product.getClothSize());
				
				dto.setImage(commonService.convertBase64intoIMG(product.getClothImage()));
				dto.setImage1(commonService.convertBase64intoIMG(product.getClothImage1()));
				dto.setImage2(commonService.convertBase64intoIMG(product.getClothImage2()));
				dto.setImage3(commonService.convertBase64intoIMG(product.getClothImage3()));
				dto.setImage4(commonService.convertBase64intoIMG(product.getClothImage4()));
				response.add(dto);
			});
			return new ApiResponse(true, "SUCCESS", HttpStatus.SC_OK, response, Collections.emptyList());
		} catch (Exception e) {
			return new ApiResponse(false, "ERROR", HttpStatus.SC_OK, "Pr is not Present", Collections.emptyList());
		}

	}

}
