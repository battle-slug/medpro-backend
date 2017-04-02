package com.demshin.medpro.service;

import org.springframework.stereotype.Service;

@Service
public class EnvironmentVariablesAndPropertiesImpl implements EnvironmentVariablesAndProperties {

	private static final String deployment = System.getProperty("DEPLOYMENT");
	private static final String cssFolder = System.getProperty("AWS_CSS_FOLDER");
	private static final String serviceImagesFolder = System
	        .getProperty("AWS_SERVICE_IMAGES_FOLDER");
	private static final String userImagesFolder = System.getProperty("AWS_USER_IMAGES_FOLDER");
	private static final String userImagesBucket = System.getProperty("AWS_USER_IMAGES_BUCKET");
	private static final String jsFolder = System.getProperty("AWS_JS_FOLDER");

	@Override
	public String getDeployment() {
		return deployment;
	}

	@Override
	public String getCssFolder() {
		return cssFolder;
	}

	@Override
	public String getServiceImagesFolder() {
		return serviceImagesFolder;
	}

	@Override
	public String getUserImagesFolder() {
		return userImagesFolder;
	}

	@Override
	public String getJsFolder() {
		return jsFolder;
	}

	@Override
	public String getUserImagesBucket() {
		return userImagesBucket;
	}

}
