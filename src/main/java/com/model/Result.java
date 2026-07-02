//package com.model;
//
//import java.util.Collections;
//import java.util.List;
//
///**
// *
// * 汎用結果モデル。
// *
// *
// */
//public class Result<T> {
//
//	public Result() {
//	}
//
//	public Result(T response) {
//		this.response = response;
//	}
//
//	public Result(Message message, T response) {
//		this.messages = Collections.singletonList(message);
//		this.response = response;
//	}
//
//	public Result(List<Message> messages, T response) {
//		this.messages = messages;
//		this.response = response;
//	}
//
//	public Result(ResultStatus status, List<Message> messages, T response) {
//		this.result = status.getMsg();
//		this.messages = messages;
//		this.response = response;
//	}
//
//	public Result(ResultStatus status, Message message, T response) {
//		this.result = status.getMsg();
//		this.messages = Collections.singletonList(message);
//		this.response = response;
//	}
//
//	public Result(ResultStatus status, Message message) {
//		this.result = status.getMsg();
//		this.messages = Collections.singletonList(message);
//	}
//
//	public Result(ResultStatus status, List<Message> messages) {
//		this.result = status.getMsg();
//		this.messages = messages;
//	}
//
//	public Result(ResultStatus status) {
//		this.result = status.getMsg();
//		this.messages = Collections.emptyList();
//	}
//
//	private String result = ResultStatus.Success.getMsg();
//	private List<Message> messages = Collections.emptyList();
//	private T response;
//
//	/**
//	 * TODO(メンバ変数和名)を返す。
//	 *
//	 * @return TODO(メンバ変数和名)
//	 */
//	public String getResult() {
//		return result;
//	}
//
//	/**
//	 * TODO(メンバ変数和名)を返す。
//	 *
//	 * @return TODO(メンバ変数和名)
//	 */
//	public List<Message> getMessages() {
//		return messages;
//	}
//
//	/**
//	 * TODO(メンバ変数和名)を返す。
//	 *
//	 * @return TODO(メンバ変数和名)
//	 */
//	public T getResponse() {
//		return response;
//	}
//
//	/**
//	 * TODO(変数和名)を設定する。
//	 *
//	 * @param result TODO(変数和名)
//	 */
//	public void setResult(String result) {
//		this.result = result;
//	}
//
//	/**
//	 * TODO(変数和名)を設定する。
//	 *
//	 * @param messages TODO(変数和名)
//	 */
//	public void setMessages(List<Message> messages) {
//		this.messages = messages;
//	}
//
//	/**
//	 * TODO(変数和名)を設定する。
//	 *
//	 * @param response TODO(変数和名)
//	 */
//	public void setResponse(T response) {
//		this.response = response;
//	}
//
//}