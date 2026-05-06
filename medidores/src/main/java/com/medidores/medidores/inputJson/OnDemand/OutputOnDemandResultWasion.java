package com.medidores.medidores.inputJson.OnDemand;

public class OutputOnDemandResultWasion {
	private String meterNo;
	private String time;
	private String result;

	public OutputOnDemandResultWasion() {
		// TODO Auto-generated constructor stub
	}

	public OutputOnDemandResultWasion(String meterNo, String time, String result) {
		super();
		this.meterNo = meterNo;
		this.time = time;
		this.result = result;
	}

	public String getMeterNo() {
		return meterNo;
	}

	public void setMeterNo(String meterNo) {
		this.meterNo = meterNo;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	@Override
	public String toString() {
		return "OutputOnDemandResultWasion [meterNo=" + meterNo + ", time=" + time + ", result=" + result + "]";
	}

}
