package com.medidores.medidores.outputJson;

public class OutputLoginSodig {
	private String interfaceCode;
	private String messageID;
	private OutputParamLogin data;

	public OutputLoginSodig() {
		// TODO Auto-generated constructor stub
	}

	public OutputLoginSodig(String interfaceCode, String messageID, OutputParamLogin data) {
		super();
		this.interfaceCode = interfaceCode;
		this.messageID = messageID;
		this.data = data;
	}

	public String getInterfaceCode() {
		return interfaceCode;
	}

	public void setInterfaceCode(String interfaceCode) {
		this.interfaceCode = interfaceCode;
	}

	public String getMessageID() {
		return messageID;
	}

	public void setMessageID(String messageID) {
		this.messageID = messageID;
	}

	public OutputParamLogin getData() {
		return data;
	}

	public void setData(OutputParamLogin data) {
		this.data = data;
	}

}
