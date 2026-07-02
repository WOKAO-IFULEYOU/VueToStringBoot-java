package com.common;
/**
*
* 日付フォーマット。
*
* @author kimu
* @version 1.00 2018/07/23
*
*/
public enum DateFormat {

	YYYYMMDD("yyyy/MM/dd")// yyyy/MM/dd
	, YYYYMMDD_HHMM("yyyy/MM/dd HH:mm")// yyyy/MM/dd HH:mm
	, YYYYMMDD_HHMMSS("yyyy/MM/dd HH:mm:ss")// yyyy/MM/dd HH:mm:ss
	, YYYYMMDD_HHMMSSSSS("yyyy/MM/dd HH:mm:ss.SSS")// yyyy/MM/ddHH:mm:ss:SSS(Java書式)
	, YYYYMMDD_HH24MISSMS("yyyy/MM/dd HH24:MI:ss.MS") // yyyy/MM/ddHH24:MI:ss.MS(Postgres書式)
	, HHMMSSSSS("HHmmssSSS")// HHmmssSSS
	, YYYYMMDD_UNDERBAR_HHMMSS("yyyyMMdd_HHmmss") // yyyyMMdd_HHmmss
	;

	private final String code;

	DateFormat(String code) {
		this.code = code;
	}

	public String getCode() {
		return this.code;
	}
}
