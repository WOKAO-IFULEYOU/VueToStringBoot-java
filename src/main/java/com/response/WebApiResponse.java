package com.response;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.builder.ToStringBuilder;

import com.model.Message;

/**
 * WEB-API のレスポンス共通クラス
 * @author ctc
 *
 * @param <T> 返却するボディ（DTO）の型
 */
public class WebApiResponse<T> implements Serializable {

	private List<Message> messages;

	private T responseBody;

	public List<Message> getMessages() {
		return messages;
	}

	public void setMessages(List<Message> messages) {
		this.messages = messages;

	}

	public void addMessage(Message message) {
		if (this.messages == null) {
			this.messages = new ArrayList<Message>();
		}
		this.messages.add(message);
	}

	public T getResponseBody() {
		return responseBody;
	}

	public void setResponseBody(T responseBody) {
		this.responseBody = responseBody;
	}

	@Override
	public String toString() {
		return ToStringBuilder.reflectionToString(this);
	}
}