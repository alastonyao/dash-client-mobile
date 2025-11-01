package com.mobin.mobil.leaderparebrise.model;

import android.os.Parcel;
import android.os.Parcelable;

/**
 * Created by macbook on 23/11/2017.
 */

public class Extra_Data implements Parcelable
{

    public static final Creator<Extra_Data> CREATOR = new Creator<Extra_Data>() {
        @Override
        public Extra_Data createFromParcel(Parcel source) {
            return new Extra_Data(source);
        }

        @Override
        public Extra_Data[] newArray(int size) {
            return new Extra_Data[size];
        }
    };
    private String immatriculation = "";
    private String marque = "";
    private String modele = "";

    private Extra_Data(Parcel in) {
        this.immatriculation = in.readString();
        this.marque = in.readString();
        this.modele = in.readString();
    }


    public String getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    @Override
    public String toString() {
        return "ClassPojo [immatriculation = " + immatriculation + ", marque = " + marque + ", modele = " + modele + "]";
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.immatriculation);
        dest.writeString(this.marque);
        dest.writeString(this.modele);
    }
}
