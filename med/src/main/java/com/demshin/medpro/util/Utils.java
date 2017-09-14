package com.demshin.medpro.util;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class Utils {

	// This is temporary solution. Should be changed to global constant showing Lisbon.
	private final static String TIMEZONE = "UTC";
	
	public Utils() {
		super();
		// TODO Auto-generated constructor stub
	}

	public static String formatDatePT(Date date, String pattern) {
		Instant instant = date.toInstant();
		ZoneId zoneId = ZoneId.of(TIMEZONE);
		ZonedDateTime zdt = ZonedDateTime.ofInstant(instant, zoneId);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern)
		        .withLocale(new Locale("pt", "PT"));
		String result = zdt.format(formatter);
		return result;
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

	private static final String AB = "23456789ABCDEFGHIJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz";
	private static SecureRandom rnd = new SecureRandom();

	public static String randomString(int len) {
		StringBuilder sb = new StringBuilder(len);
		for (int i = 0; i < len; i++)
			sb.append(AB.charAt(rnd.nextInt(AB.length())));
		return sb.toString();
	}

	/**
	 * The j.u.Date stores value as UTC without timezone. ToString gives
	 * formatting respecting local JVM time. This method disrespect local JVM
	 * time and always formats time with Lisbon time zone.
	 * Actually, now it will be still UTC.
	 */
	public static String dateToPTString(Date date) {
		Instant instant = date.toInstant();
		ZoneId zoneId = ZoneId.of(TIMEZONE);
		ZonedDateTime zdt = ZonedDateTime.ofInstant(instant, zoneId);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		String result = zdt.format(formatter);

		return result;
		
	}

	public static void main(String... args) {
		BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
		for (int i = 0; i < 4; i++) {
			String password = randomString(19);

			String encrypted = passwordEncoder.encode(password);
			System.out.println(password);
			System.out.println(encrypted);
		}
	}

}
