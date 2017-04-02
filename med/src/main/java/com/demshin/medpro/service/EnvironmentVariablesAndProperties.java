package com.demshin.medpro.service;

public interface EnvironmentVariablesAndProperties {
	String getDeployment();

	String getCssFolder();

	String getServiceImagesFolder();

	String getUserImagesFolder();

	String getUserImagesBucket();

	String getJsFolder();
}
