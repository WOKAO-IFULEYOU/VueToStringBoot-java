package com.common;

import java.util.List;

import com.entity.Test;
import com.entity.TestEntity;

public class WebResponse<T> {

	private T response;
	private List<Test> test;
	private List<TestEntity> testEntity;

	public T getResponse() {
		return response;
	}

	public void setResponse(T response) {
		this.response = response;
	}

	public List<Test> getTest() {
		return test;
	}

	public void setTest(List<Test> test) {
		this.test = test;
	}

	public List<TestEntity> getTestEntity() {
		return testEntity;
	}

	public void setTestEntity(List<TestEntity> testEntity) {
		this.testEntity = testEntity;
	}
}
