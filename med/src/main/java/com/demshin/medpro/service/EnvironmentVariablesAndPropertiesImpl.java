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
	private static final String emailToSendFrom = System.getProperty("EMAIL_FROM");
	private static final String emailToSendFromAliasSupport = System.getProperty("EMAIL_FROM_ALIAS_SUPPORT");
	// This is not email but human readable name to be shown in the message, e.g. "MedPro Support"
	private static final String emailToSendFromAliasSupportName = System.getProperty("EMAIL_FROM_ALIAS_SUPPORT_NAME");

	private static final String passwordToSendFrom = System.getProperty("EMAIL_PASSWORD_FROM");
	private static final String hostToSendFrom = System.getProperty("EMAIL_HOST_FROM");
	private static final String portToSendFrom = System.getProperty("EMAIL_PORT_FROM");
	private static final String protocolToSendFrom = System.getProperty("EMAIL_PROTOCOL_FROM");
	private static final String emailsToSendFromFormFeedback = System.getProperty("EMAILS_TO_SEND_FROM_FORM_FEEDBACK");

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
	public String getEmailToSendFrom() {
		return emailToSendFrom;
	}

    @Override
    public String getEmailToSendFromAliasSupport() {
        return emailToSendFromAliasSupport;
    }

    @Override
    public String getEmailToSendFromAliasSupportName() {
        return emailToSendFromAliasSupportName;
    }

    @Override
	public String getPasswordToSendFrom() {
		return passwordToSendFrom;
	}

	@Override
	public String getHostToSendFrom() {
		return hostToSendFrom;
	}

    @Override
	public String getPortToSendFrom() {
		return portToSendFrom;
	}

	@Override
	public String getEmailFromProtocol() {
		return protocolToSendFrom;
	}

	@Override
	public String getEmailsToSendFromFormFeedback() {
		return emailsToSendFromFormFeedback;
	}

	@Override
	public String getUserImagesBucket() {
		return userImagesBucket;
	}

}
