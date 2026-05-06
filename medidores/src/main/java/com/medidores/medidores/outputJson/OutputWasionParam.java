package com.medidores.medidores.outputJson;

public class OutputWasionParam {
	private int status;
	private String token;
	private String message;

	public OutputWasionParam() {
		// TODO Auto-generated constructor stub
	}

	public OutputWasionParam(int status, String token, String message) {
		super();
		this.status = status;
		this.token = token;
		this.message = message;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

}
