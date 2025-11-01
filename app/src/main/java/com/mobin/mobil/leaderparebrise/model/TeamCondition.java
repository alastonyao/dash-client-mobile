package com.mobin.mobil.leaderparebrise.model;

import com.google.gson.annotations.SerializedName;

public class TeamCondition {

	@SerializedName("title")
	private String title;

	@SerializedName("content")
	private String content;

	@SerializedName("status")
	private String status;

	public void setTitle(String title){
		this.title = title;
	}

	public String getTitle(){
		return title;
	}

	public void setContent(String content){
		this.content = content;
	}

	public String getContent(){
		return content;
	}

	public void setStatus(String status){
		this.status = status;
	}

	public String getStatus(){
		return status;
	}

	@Override
 	public String toString(){
		return 
			"TeamCondition{" +
			"title = '" + title + '\'' + 
			",content = '" + content + '\'' + 
			",status = '" + status + '\'' + 
			"}";
		}
}