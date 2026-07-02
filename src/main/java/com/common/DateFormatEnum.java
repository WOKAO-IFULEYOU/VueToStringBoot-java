package com.common;

import java.text.SimpleDateFormat;

/**
 * 日付フォーマット定義の列挙
 *
 * @author pci
 * @version 1.00
 *
 */
public enum DateFormatEnum {
	YYYYMMDD("yyyy/MM/dd"), YYYYMMDDHHMM("yyyy/MM/dd HH:mm"), YYYYMMDDHHMMSS("yyyy/MM/dd HH:mm:ss"), YYYYMD("yyyy/M/d"),
	;
	/**
	 * 日付フォーマットパターン
	 */
	private String format;

	/**
	 * コンストラクタ
	 *
	 * @param format 日付フォーマットパターン
	 */
	private DateFormatEnum(String format) {
		this.format = format;
	}

	/**
	 * 日付フォーマッタ取得
	 *
	 * @return 日付フォーマッタ
	 */
	public SimpleDateFormat getFormatter() {
		return new SimpleDateFormat(this.format);
	}
}
