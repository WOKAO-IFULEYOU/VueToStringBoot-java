package com.common;

import java.util.ArrayList;
import java.util.List;

import com.model.Message;

/**
 * 業務例外共通クラス
 *
 * @author ctc
 */
public class ApplicationException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	private List<Message> messages = null;

	/**
	 * コンストラクタ
	 *
	 * @param message メッセージ
	 */
	public ApplicationException(Message message) {
		super(message.toString());
		this.messages = new ArrayList<Message>();
		this.messages.add(message);
	}

	/**
	 * コンストラクタ
	 *
	 * @param message メッセージ
	 */
	public ApplicationException(List<Message> messages) {
		super(messages.toString());
		this.messages = new ArrayList<Message>();
		this.messages = messages;
	}

	/**
	 * メッセージを返却します。
	 *
	 * @return メッセージ
	 */
	public Message getMessageInternal() {
		return messages.get(0);
	}


	/**
	 * メッセージのリストを返却します。
	 *
	 * @return メッセージのリスト
	 */
	public List<Message> getMessages() {
		return this.messages;
	}
}
