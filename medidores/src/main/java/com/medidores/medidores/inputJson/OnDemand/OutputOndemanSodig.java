package com.medidores.medidores.inputJson.OnDemand;

import java.util.List;

public class OutputOndemanSodig {
	private String interfaceCode;
	private String messageID;
	private List<OutputOndemanDeviceSodig> list;

	public OutputOndemanSodig() {
		// TODO Auto-generated constructor stub
	}

	public OutputOndemanSodig(String interfaceCode, String messageID, List<OutputOndemanDeviceSodig> list) {
		super();
		this.interfaceCode = interfaceCode;
		this.messageID = messageID;
		this.list = list;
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

	public List<OutputOndemanDeviceSodig> getList() {
		return list;
	}

	public void setList(List<OutputOndemanDeviceSodig> list) {
		this.list = list;
	}

	@Override
	public String toString() {
		return "OutputOndemanSodig [interfaceCode=" + interfaceCode + ", messageID=" + messageID + ", list=" + list
				+ "]";
	}

}
