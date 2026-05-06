package com.medidores.medidores.inputJson.OnDemand;

import java.util.List;

public class OutputOndemanDeviceSodig {
	private String deviceId;
	private String deviceType;
	private List<OutputOnDemandItemSodig> data;

	public OutputOndemanDeviceSodig() {
		// TODO Auto-generated constructor stub
	}

	public OutputOndemanDeviceSodig(String deviceId, String deviceType, List<OutputOnDemandItemSodig> data) {
		super();
		this.deviceId = deviceId;
		this.deviceType = deviceType;
		this.data = data;
	}

	public String getDeviceId() {
		return deviceId;
	}

	public void setDeviceId(String deviceId) {
		this.deviceId = deviceId;
	}

	public String getDeviceType() {
		return deviceType;
	}

	public void setDeviceType(String deviceType) {
		this.deviceType = deviceType;
	}

	public List<OutputOnDemandItemSodig> getData() {
		return data;
	}

	public void setData(List<OutputOnDemandItemSodig> data) {
		this.data = data;
	}

	@Override
	public String toString() {
		return "OutputOndemanDevice [deviceId=" + deviceId + ", deviceType=" + deviceType + ", data=" + data + "]";
	}

}
