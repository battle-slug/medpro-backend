package com.demshin.medpro.util;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

import org.springframework.stereotype.Component;

@Component
public class Utils {

	public static final String GOOGLE = "https://www.google.com/maps/embed/v1/place?key=AIzaSyDZfQSO6WYiBPXi2ouQ6cmzu7JY8P95hQM&q=";
	
	public Utils() {
		super();
		// TODO Auto-generated constructor stub
	}

	public static String encodeUrl(String url) {
		String mapUri = "";
		try {
			mapUri = URLEncoder.encode(url, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return mapUri;
	}

}
