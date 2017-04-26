package com.demshin.medpro.util;

import java.io.IOException;

public interface RecaptchaVerifierService {
    boolean verifyRecaptchaResponse(String response) throws IOException;
}
