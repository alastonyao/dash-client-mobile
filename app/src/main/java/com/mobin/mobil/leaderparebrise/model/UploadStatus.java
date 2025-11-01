package com.mobin.mobil.leaderparebrise.model;


import com.google.gson.annotations.SerializedName;

public class UploadStatus{

	@SerializedName("msg")
	private String msg;

	@SerializedName("status")
	private boolean status;

	public void setMsg(String msg){
		this.msg = msg;
	}

	public String getMsg(){
		return msg;
	}

	public void setStatus(boolean status){
		this.status = status;
	}

	public boolean isStatus(){
		return status;
	}

	@Override
 	public String toString(){
		return 
			"UploadStatus{" + 
			"msg = '" + msg + '\'' +
			",status = '" + status + '\'' +
			"}";
		}
}