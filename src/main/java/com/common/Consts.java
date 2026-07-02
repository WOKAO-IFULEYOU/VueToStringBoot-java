package com.common;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;

public class Consts {

	public static final Date MAX_END_DATE = Date
			.from(ZonedDateTime.of(LocalDateTime.of(9999,12,31,23,59,59), ZoneId.systemDefault()).toInstant());

	public static class DeleteFlg {
		public static final String ON = "0";
		public static final String OFF = "1";
	}
	public static class MESSEGE {
		public static final String ERROR = "太严重啦";
	}
}
