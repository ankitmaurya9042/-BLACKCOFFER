package com.bc.userinfo.responsedata.bean;

public class ResponseData {
	private String message; // null
	private String resultData; // null
	private boolean status; // false

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getResultData() {
		return resultData;
	}

	public void setResultData(String resultData) {
		this.resultData = resultData;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public boolean isSuccess() {
		// TODO Auto-generated method stub
		return false;
	}
	
	

}
