package com.medidores.medidores.outputJson;

public class OutputLoginWasion {
	private int code;
	private String transactionId;
	private OutputWasionParam data;
	private String message;
	private String time;

	public OutputLoginWasion() {
		// TODO Auto-generated constructor stub
	}

	public OutputLoginWasion(int code, String transactionId, OutputWasionParam data, String message, String time) {
		super();
		this.code = code;
		this.transactionId = transactionId;
		this.data = data;
		this.message = message;
		this.time = time;
	}

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public OutputWasionParam getData() {
		return data;
	}

	public void setData(OutputWasionParam data) {
		this.data = data;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	@Override
	public String toString() {
		return "OutputLoginWasion [code=" + code + ", transactionId=" + transactionId + ", data=" + data + ", message="
				+ message + ", time=" + time + "]";
	}

}
