package com.demshin.medpro.util;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.apache.http.HttpEntity;
import org.apache.http.NameValuePair;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RecaptchaVerifierServiceImpl implements RecaptchaVerifierService{

    private static final Logger logger = LoggerFactory.getLogger(RecaptchaVerifierServiceImpl.class);

    @Override
    public boolean verifyRecaptchaResponse(String response) throws IOException {
        CloseableHttpClient client = HttpClients.createDefault();
        HttpPost httpPost = new HttpPost(Constants.RECAPTCHA_SERVER);

        List<NameValuePair> params = new ArrayList<>();
        params.add(new BasicNameValuePair("secret", System.getProperty("RECAPTCHA_SECRET_KEY")));
        params.add(new BasicNameValuePair("response", response));
        httpPost.setEntity(new UrlEncodedFormEntity(params));

        CloseableHttpResponse serverResponse = client.execute(httpPost);
        HttpEntity entity = serverResponse.getEntity();

        if (entity != null) {
            String entityString = EntityUtils.toString(entity);
            logger.info("Received recaptcha response: {}", entityString);
            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> map = new HashMap<>();
            map = mapper.readValue(entityString, new TypeReference<Map<String, Object>>() {
            });
            if (Boolean.parseBoolean(map.get("success").toString())) {
                logger.info("Recaptcha passed.");
                return true;
            }
        }

        client.close();

        logger.info("Recaptcha didn't pass.");
        return false;
    }

//    public static void main (String... args) {
//        try {
//            new RecaptchaVerifierServiceImpl().verifyRecaptchaResponse("sample");
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
}
