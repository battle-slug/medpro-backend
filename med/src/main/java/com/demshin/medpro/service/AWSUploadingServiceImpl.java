package com.demshin.medpro.service;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;

import javax.transaction.Transactional;
import javax.xml.bind.DatatypeConverter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.util.Base64;
import com.demshin.medpro.util.Utils;

@Service
@Transactional
public class AWSUploadingServiceImpl implements AWSUploadingService {
	@Autowired
	AmazonS3 s3client;

	@Override
	public String upload(String file) throws IOException {
		String fileNameInS3 = Utils.randomString(20);

		String picFolder = System.getProperty("AWS_PIC_FOLDER");

		String delims = "[,]";
		String[] parts = file.split(delims);
		String imageString = parts[1];
		byte[] imageByteArray = Base64.decode(imageString);

		InputStream is = new ByteArrayInputStream(imageByteArray);

		// Find out image type
		String mimeType = null;
		String fileExtension = null;

		mimeType = URLConnection.guessContentTypeFromStream(is);
		String delimiter = "[/]";
		String[] tokens = mimeType.split(delimiter);
		fileExtension = tokens[1];

		ByteArrayInputStream bis = new ByteArrayInputStream(
		        DatatypeConverter.parseBase64Binary(file));
		ObjectMetadata meta = new ObjectMetadata();
		meta.setContentType(mimeType);
		meta.setContentLength(imageByteArray.length);
		meta.setHeader("filename", fileNameInS3 + fileExtension);

		s3client.putObject(new PutObjectRequest(picFolder, fileNameInS3, is, meta)
		        .withCannedAcl(CannedAccessControlList.PublicRead));
		return fileNameInS3;
	}

}
