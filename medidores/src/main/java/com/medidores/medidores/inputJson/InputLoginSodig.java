package com.medidores.medidores.inputJson;

public class InputLoginSodig {
	private String interfaceCode;
	private String messageID;
	private String userName;
	private String password;

	public InputLoginSodig(String interfaceCode, String messageID, String userName, String password) {
		super();
		this.interfaceCode = interfaceCode;
		this.messageID = messageID;
		this.userName = userName;
		this.password = password;
	}

	public InputLoginSodig() {
		super();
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

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "InputLoginSodig [interfaceCode=" + interfaceCode + ", messageID=" + messageID + ", userName=" + userName
				+ ", password=" + password + "]";
	}

}
