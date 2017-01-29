package com.demshin.medpro.util;

import org.owasp.html.HtmlPolicyBuilder;
import org.owasp.html.PolicyFactory;

public class TestSanitizer {
	public static String sanitize(String unsafeString) {
		PolicyFactory policy = new HtmlPolicyBuilder()
		        .toFactory();
		String safeHTML = policy.sanitize(unsafeString);
		return safeHTML;
	}

	public static void main(String[] args) {
		String test1 = "no email@email.ru unsafe http://www.ya.ru text at all 6742864cHHGJKHJK аололваваол уйшкг ?ÇÇ¨º¿¿OPºº(-)¨ºPPOOI:ÑLÑ";
		String test2 = "some text before <script>some text inside tags</script> and other text here";
		System.out.println(test1);
		System.out.println(sanitize(test1));
		System.out.println(test1.equals(sanitize(test1)));
		System.out.println(test2);
		System.out.println(sanitize(test2));
		System.out.println(test2.equals(sanitize(test2)));
	}

}
