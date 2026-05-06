package com.medidores.medidores.inputJson.OnDemand;

public class OutputOnDemandWasion {
private int code;
private String transactionId;
private OutputOnDemandResultWasion data;
private String message;
private String time;
public OutputOnDemandWasion() {
	// TODO Auto-generated constructor stub
}
public OutputOnDemandWasion(int code, String transactionId, OutputOnDemandResultWasion data, String message,
		String time) {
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
public OutputOnDemandResultWasion getData() {
	return data;
}
public void setData(OutputOnDemandResultWasion data) {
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
	return "OutputOnDemandWasion [code=" + code + ", transactionId=" + transactionId + ", data=" + data + ", message="
			+ message + ", time=" + time + "]";
}



}
