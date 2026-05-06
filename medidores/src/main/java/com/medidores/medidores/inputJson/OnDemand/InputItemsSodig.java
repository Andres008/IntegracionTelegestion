package com.medidores.medidores.inputJson.OnDemand;

public class InputItemsSodig {
	private String dataType;

	public InputItemsSodig() {
		// TODO Auto-generated constructor stub
	}

	public InputItemsSodig(String dataType) {
		super();
		this.dataType = dataType;
	}

	public String getDataType() {
		return dataType;
	}

	public void setDataType(String dataType) {
		this.dataType = dataType;
	}

	@Override
	public String toString() {
		return "InputItemsSodig [dataType=" + dataType + "]";
	}

}
