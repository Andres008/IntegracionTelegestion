package com.medidores.medidores.outputJson;

public class OutputParamLogin {
	private String expiredDate;
	private String token_id;

	public OutputParamLogin() {
		// TODO Auto-generated constructor stub
	}

	public OutputParamLogin(String expiredDate, String token_id) {
		super();
		this.expiredDate = expiredDate;
		this.token_id = token_id;
	}

	public String getExpiredDate() {
		return expiredDate;
	}

	public void setExpiredDate(String expiredDate) {
		this.expiredDate = expiredDate;
	}

	public String getToken_id() {
		return token_id;
	}

	public void setToken_id(String token_id) {
		this.token_id = token_id;
	}

}
