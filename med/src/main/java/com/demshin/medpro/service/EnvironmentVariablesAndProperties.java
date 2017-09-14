package com.demshin.medpro.service;

public interface EnvironmentVariablesAndProperties {
	String getDeployment();

	String getCssFolder();

	String getServiceImagesFolder();

	String getUserImagesFolder();

	String getUserImagesBucket();

	String getJsFolder();

	String getEmailToSendFrom();

	String getEmailToSendFromAliasSupport();

	String getEmailToSendFromAliasSupportName();

	String getPasswordToSendFrom();

	String getHostToSendFrom();

	String getPortToSendFrom();

	String getEmailFromProtocol();

	String getEmailsToSendFromFormFeedback();
}
