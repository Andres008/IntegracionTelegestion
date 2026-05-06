package com.medidores.medidores.inputJson.OnDemand;

public class InputOnDemandWasion {
	private String meterNo;
	private String type;

	public InputOnDemandWasion() {
		// TODO Auto-generated constructor stub
	}

	public InputOnDemandWasion(String meterNo, String type) {
		super();
		this.meterNo = meterNo;
		this.type = type;
	}

	public String getMeterNo() {
		return meterNo;
	}

	public void setMeterNo(String meterNo) {
		this.meterNo = meterNo;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	@Override
	public String toString() {
		return "InputOnDemandWasion [meterNo=" + meterNo + ", type=" + type + "]";
	}

}
