package com.medidores.medidores.inputJson.OnDemand;

public class OutputOnDemandItemSodig {
	private String dataType;
	private String value;

	public OutputOnDemandItemSodig() {
		// TODO Auto-generated constructor stub
	}

	public String getDataType() {
		return dataType;
	}

	public void setDataType(String dataType) {
		this.dataType = dataType;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	@Override
	public String toString() {
		return "OutputOnDemandItem [dataType=" + dataType + ", value=" + value + "]";
	}

}
