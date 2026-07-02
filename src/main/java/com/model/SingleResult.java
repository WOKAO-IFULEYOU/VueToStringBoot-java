package com.model;

/**
 * 結果ステータスのみ返すモデル
 */
public class SingleResult {

	private String result;

	public SingleResult(String result) {
		this.result = result;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}
}