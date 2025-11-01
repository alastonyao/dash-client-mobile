package com.mobin.mobil.leaderparebrise.model;

import com.google.gson.annotations.SerializedName;

public class TeamCondition1{

	@SerializedName("content")
	private Content content;

	public void setContent(Content content){
		this.content = content;
	}

	public Content getContent(){
		return content;
	}

	@Override
 	public String toString(){
		return 
			"TeamCondition1{" + 
			"content = '" + content + '\'' + 
			"}";
		}
}