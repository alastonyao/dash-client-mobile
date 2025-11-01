package com.mobin.mobil.leaderparebrise.model;

import com.google.gson.annotations.SerializedName;

public class AppVersionResponse{

	@SerializedName("version")
	private String version;

	@SerializedName("apk")
	private String apk;

	public void setVersion(String version){
		this.version = version;
	}

	public String getVersion(){
		return version;
	}

	public void setApk(String apk){
		this.apk = apk;
	}

	public String getApk(){
		return apk;
	}

	@Override
 	public String toString(){
		return 
			"AppVersionResponse{" + 
			"version = '" + version + '\'' + 
			",apk = '" + apk + '\'' + 
			"}";
		}
}