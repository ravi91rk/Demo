package com.rr.auth.productItem;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.List;

import org.apache.hc.core5.http.HttpStatus;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.rr.auth.dto.JewelryDto;
import com.rr.auth.model.JewelryItem;
import com.rr.auth.payload.ApiResponse;
import com.rr.auth.payload.JeweleryPayload;
import com.rr.auth.repository.JewelryItemRepository;
import com.rr.auth.util.CommonService;

@Service
public class JeweleryService implements JeweleryImpService{

    private final ModelMapper modelMapper;

	@Autowired
	private JewelryItemRepository jewelryItemRepository;
	
	@Autowired
	private CommonService commonService;

    JeweleryService(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }
	
	
	
    @Override
	public ApiResponse addJewelryItem(JeweleryPayload payload, String userId) {
    	try {
			JewelryItem product = new JewelryItem();
			product.setUserId(userId);
			product.setJewelryName(payload.getJewelryName());
			product.setCategory(payload.getCategory());
			product.setSubcategory(payload.getSubcategory());
			product.setMaterialType(payload.getMaterialType());
			product.setMetalPurity(payload.getMetalPurity());
			product.setWeight(payload.getWeight());
			product.setSellingPrice(payload.getSellingPrice());
			product.setOfferPrice(payload.getOfferPrice());
			product.setStockQuantity(payload.getStockQuantity());
			product.setStockQuantity(payload.getStockQuantity());
			product.setDescription(payload.getDescription());
			product.setCertification(payload.getCertification());
			
			

			// Convert uploaded files → Base64
			if (payload.getProductImageList() != null && !payload.getProductImageList().isEmpty()) {
				int index = 0;
				for (MultipartFile file : payload.getProductImageList()) {
					if (file != null && !file.isEmpty()) {
						String base64 = Base64.getEncoder().encodeToString(file.getBytes());

						switch (index) {
						case 0 -> product.setJewelryImage(base64);
						case 1 -> product.setJewelryImage1(base64);
						case 2 -> product.setJewelryImage2(base64);
						case 3 -> product.setJewelryImage3(base64);
						case 4 -> product.setJewelryImage4(base64);
						}
						index++;
					}
				}
			}

			jewelryItemRepository.save(product);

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
    
    
    public ApiResponse fetchAllProduct() {
		List<JewelryDto> response = new ArrayList<>();
		try {
			List<JewelryItem> allProduct = jewelryItemRepository.findAll();
			allProduct.forEach(product -> {
				JewelryDto dto = new JewelryDto();
				dto.setJewelryName(product.getJewelryName());
				dto.setCategory(product.getCategory());
				dto.setSubcategory(product.getSubcategory());
				dto.setMaterialType(product.getMaterialType());
				dto.setMetalPurity(product.getMetalPurity());
				dto.setWeight(product.getWeight());
				dto.setSellingPrice(product.getSellingPrice());
				dto.setOfferPrice(product.getOfferPrice());
				dto.setStockQuantity(product.getStockQuantity());
				dto.setDescription(product.getDescription());
				dto.setCertification(product.getCertification());
				
				
				dto.setImage(commonService.convertBase64intoIMG(product.getJewelryImage()));
				dto.setImage1(commonService.convertBase64intoIMG(product.getJewelryImage1()));
				dto.setImage2(commonService.convertBase64intoIMG(product.getJewelryImage2()));
				dto.setImage3(commonService.convertBase64intoIMG(product.getJewelryImage3()));
				dto.setImage4(commonService.convertBase64intoIMG(product.getJewelryImage4()));
				response.add(dto);
			});
			return new ApiResponse(true, "SUCCESS", HttpStatus.SC_OK, response, Collections.emptyList());
		} catch (Exception e) {
			return new ApiResponse(false, "ERROR", HttpStatus.SC_OK, "Pr is not Present", Collections.emptyList());
		}

	}



	public ApiResponse fetchJeweleryProduct(String category) 
	{
		List<JewelryDto> response = new ArrayList<>();
		System.out.println("fetchJeweleryProduct "+category);
		try {
			List<JewelryItem> allProduct = jewelryItemRepository.findByCategory(category.trim());
			System.out.println("fetchJeweleryProduct "+allProduct.size());
			allProduct.forEach(product -> {
				JewelryDto dto = new JewelryDto();
				dto.setJewelryName(product.getJewelryName());
				dto.setCategory(product.getCategory());
				dto.setSubcategory(product.getSubcategory());
				dto.setMaterialType(product.getMaterialType());
				dto.setMetalPurity(product.getMetalPurity());
				dto.setWeight(product.getWeight());
				dto.setSellingPrice(product.getSellingPrice());
				dto.setOfferPrice(product.getOfferPrice());
				dto.setStockQuantity(product.getStockQuantity());
				dto.setDescription(product.getDescription());
				dto.setCertification(product.getCertification());
				
				
				dto.setImage(commonService.convertBase64intoIMG(product.getJewelryImage()));
				dto.setImage1(commonService.convertBase64intoIMG(product.getJewelryImage1()));
				dto.setImage2(commonService.convertBase64intoIMG(product.getJewelryImage2()));
				dto.setImage3(commonService.convertBase64intoIMG(product.getJewelryImage3()));
				dto.setImage4(commonService.convertBase64intoIMG(product.getJewelryImage4()));
				response.add(dto);
			});
			return new ApiResponse(true, "SUCCESS", HttpStatus.SC_OK, response, Collections.emptyList());
		} catch (Exception e) {
			return new ApiResponse(false, "ERROR", HttpStatus.SC_OK, "Pr is not Present", Collections.emptyList());
		}
	}


}


		
	




	
