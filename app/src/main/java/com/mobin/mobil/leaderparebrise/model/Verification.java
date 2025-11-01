package com.mobin.mobil.leaderparebrise.model;

import android.os.Parcel;
import android.os.Parcelable;

/**
 * Created by macbook on 23/11/2017.
 */

public class Verification implements Parcelable {

    public static final Creator<Verification> CREATOR = new Creator<Verification>() {
        @Override
        public Verification createFromParcel(Parcel source) {
            return new Verification(source);
        }

        @Override
        public Verification[] newArray(int size) {
            return new Verification[size];
        }
    };
    private String id = "";
    private String id_intervention = "";
    private String green_card = "";
    private String gray_card = "";
    private String another_document = "";
    private String another_document_value = "";
    private String get_check = "";
    private String get_check_value = "";
    private String check_desc = "";
    private String insurance_number = "";
    private String insurance_number_value = "";
    private String assurance_desc = "";


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId_intervention() {
        return id_intervention;
    }

    public void setId_intervention(String id_intervention) {
        this.id_intervention = id_intervention;
    }

    public String getGreen_card() {
        return green_card;
    }

    public void setGreen_card(String green_card) {
        this.green_card = green_card;
    }

    public String getGray_card() {
        return gray_card;
    }

    public void setGray_card(String gray_card) {
        this.gray_card = gray_card;
    }

    public String getAnother_document() {
        return another_document;
    }

    public void setAnother_document(String another_document) {
        this.another_document = another_document;
    }

    public String getAnother_document_value() {
        return another_document_value;
    }

    public void setAnother_document_value(String another_document_value) {
        this.another_document_value = another_document_value;
    }

    public String getGet_check() {
        return get_check;
    }

    public void setGet_check(String get_check) {
        this.get_check = get_check;
    }

    public String getGet_check_value() {
        return get_check_value;
    }

    public void setGet_check_value(String get_check_value) {
        this.get_check_value = get_check_value;
    }

    public String getCheck_desc() {
        return check_desc;
    }

    public void setCheck_desc(String check_desc) {
        this.check_desc = check_desc;
    }

    public String getInsurance_number() {
        return insurance_number;
    }

    public void setInsurance_number(String insurance_number) {
        this.insurance_number = insurance_number;
    }

    public String getInsurance_number_value() {
        return insurance_number_value;
    }

    public void setInsurance_number_value(String insurance_number_value) {
        this.insurance_number_value = insurance_number_value;
    }


    public String getAssurance_desc() {
        return assurance_desc;
    }

    public void setAssurance_desc(String assurance_desc) {
        this.assurance_desc = assurance_desc;
    }

    private Verification(Parcel in) {
        this.id = in.readString();
        this.id_intervention = in.readString();
        this.green_card = in.readString();
        this.gray_card = in.readString();
        this.another_document = in.readString();
        this.another_document_value = in.readString();
        this.get_check = in.readString();
        this.get_check_value = in.readString();
        this.check_desc= in.readString();
        this.insurance_number = in.readString();
        this.insurance_number_value = in.readString();
        this.assurance_desc = in.readString();

    }


    @Override
    public String toString() {
        return "ClassPojo [id = " + id + ", id_intervention = " + id_intervention + ", green_card = " + green_card + ", gray_card = " + gray_card + ", another_document = " + another_document + ", another_document_value = " + another_document_value + ", get_check = " + get_check + ", get_check_value = " + get_check_value+ ", check_desc = " + check_desc+ ",insurance_number = " + insurance_number+ ",insurance_number_value = " + insurance_number_value+ ",assurance_desc = " + assurance_desc + "]";//
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.id);
        dest.writeString(this.id_intervention);
        dest.writeString(this.green_card);
        dest.writeString(this.gray_card);
        dest.writeString(this.another_document);
        dest.writeString(this.another_document_value);
        dest.writeString(this.get_check);
        dest.writeString(this.get_check_value);
        dest.writeString(this.check_desc);
        dest.writeString(this.insurance_number);
        dest.writeString(this.insurance_number_value);
        dest.writeString(this.assurance_desc);


    }
}
