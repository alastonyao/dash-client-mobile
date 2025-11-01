package com.mobin.mobil.leaderparebrise.model;

import java.util.List;
import com.google.gson.annotations.SerializedName;

public class DocumentPdf{

	@SerializedName("as_before_doc_list")
	private List<AsBeforeDocListItem> asBeforeDocList;

	public void setAsBeforeDocList(List<AsBeforeDocListItem> asBeforeDocList){
		this.asBeforeDocList = asBeforeDocList;
	}

	public List<AsBeforeDocListItem> getAsBeforeDocList(){
		return asBeforeDocList;
	}

	@Override
 	public String toString(){
		return 
			"DocumentPdf{" + 
			"as_before_doc_list = '" + asBeforeDocList + '\'' + 
			"}";
		}
}