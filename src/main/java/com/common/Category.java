package com.common;

public enum Category {

	CHENGSHI ("0000000001"),//城市
	GONGSI ("0000000002"),//公司
	FANGSHI ("0000000003"),//方式
	GUOJIA ("0000000005"),//国家
	MINGSHENG ("0000000006");//名胜古迹

	private final String code;

	Category(String code){
		this.code = code;
	}

	public String getCode() {
		return code;
	}
}
