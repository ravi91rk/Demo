package com.rr.admin.util;

import org.springframework.stereotype.Component;

@Component
public class CommonService {

	public String convertBase64intoIMG(String base64) {
		String imageTag;
		try {
			// Create HTML img tag using provided Base64 string
			//imageTag = "<img src='data:image/png;base64," + base64 + "' alt='Product Image' width='200' height='200'/>";
			imageTag = "data:image/png;base64," + base64;
		} catch (Exception e) {
			imageTag = "<p style='color:red;'>Invalid Base64 image data</p>";
		}

		// If you want to set this image in some response object (optional)
		// response.setProductImage(imageTag);

		return imageTag;
	}

}
