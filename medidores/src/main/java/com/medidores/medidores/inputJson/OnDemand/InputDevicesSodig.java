package com.medidores.medidores.inputJson.OnDemand;

import java.util.List;

public class InputDevicesSodig {
	private String deviceId;
	private String deviceType;
	private List<InputItemsSodig> data;

	public InputDevicesSodig() {
		// TODO Auto-generated constructor stub
	}

	public InputDevicesSodig(String deviceId, String deviceType, List<InputItemsSodig> data) {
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

	public List<InputItemsSodig> getData() {
		return data;
	}

	public void setData(List<InputItemsSodig> data) {
		this.data = data;
	}

	@Override
	public String toString() {
		return "InputDevices [deviceId=" + deviceId + ", deviceType=" + deviceType + ", data=" + data + "]";
	}

}
