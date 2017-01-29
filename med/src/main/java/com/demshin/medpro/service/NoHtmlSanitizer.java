package com.demshin.medpro.service;

import org.owasp.html.HtmlPolicyBuilder;
import org.owasp.html.PolicyFactory;

public interface NoHtmlSanitizer {
	PolicyFactory policy = new HtmlPolicyBuilder().toFactory();

	public default String sanitize(String unsafeString) {
		return policy.sanitize(unsafeString);
	}
}
