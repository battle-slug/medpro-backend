package com.demshin.medpro.util;

import java.io.IOException;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

public class DateDeserializer extends JsonDeserializer<Date> {

	// This is temporary solution. Should be changed to global constant showing Lisbon.
	private final static String TIMEZONE = "UTC";

	private static ZoneId zoneId = ZoneId.of(TIMEZONE);
	private static DateTimeFormatter formatter = DateTimeFormatter
	        .ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'").withZone(zoneId);

	@Override
	public Date deserialize(JsonParser jp, DeserializationContext ctxt) throws IOException, JsonProcessingException {
		return Date.from(ZonedDateTime.parse(jp.getText(), formatter).toInstant());
	}
}
