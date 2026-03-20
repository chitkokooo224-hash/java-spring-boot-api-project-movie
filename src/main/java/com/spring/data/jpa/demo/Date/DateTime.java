package com.spring.data.jpa.demo.Date;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

public class DateTime {
	public Date createDate(int year, int month, int day) {
		
		ZoneId defaultZoneId = ZoneId.systemDefault();
		
		LocalDate localDate = LocalDate.of(year, month, day);

		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		return date;
	}
}
