package com.preet.basic.model;

public class Response<T> {
	private T data;
	private String error;
	private boolean success;

	public Response(T data, String error, boolean success) {
		super();
		this.data = data;
		this.error = error;
		this.success = success;
	}

	public boolean isSuccess() {
		return success;
	}

	public T getData() {
		return data;
	}

	public String getError() {
		return error;
	}

}
