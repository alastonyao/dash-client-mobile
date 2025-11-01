package com.mobin.mobil.leaderparebrise.model;

import com.mobin.mobil.leaderparebrise.gallaryclasses.CustomGallery;

import java.util.ArrayList;

/**
 * Created by macbook on 27/11/2017.
 */

public class JobPackage {

  private String JobId;
    private String DossierId;
    private String TechnicianId;
    private String fuel;
    private String km;
    private String report;
    private String date;
    private String comment;
    private long timeStamp;
    private String RepairImg;
    private String SignatureImg;

    public JobPackage(String JobId, String DossierId, String TechnicianId, String fuel, String km, String report, String date,
                      String comment, long timeStamp, String image, String SignatureImg)
    {
        this.JobId = JobId;
        this.DossierId = DossierId;
        this.TechnicianId = TechnicianId;
        this.fuel = fuel;
        this.km = km;
        this.report = report;
        this.date = date;
        this.comment = comment;
        this.timeStamp = timeStamp;
        this.RepairImg = image;
        this.SignatureImg=SignatureImg;

    }
    public String getJobId() {
        return JobId;
    }

    public void setJobId(String jobId) {
        JobId = jobId;
    }

    public String getDossierId() {
        return DossierId;
    }

    public void setDossierId(String dossierId) {
        DossierId = dossierId;
    }

    public String getTechnicianId() {
        return TechnicianId;
    }

    public void setTechnicianId(String technicianId) {
        TechnicianId = technicianId;
    }

    public String getFuel() {
        return fuel;
    }

    public void setFuel(String fuel) {
        this.fuel = fuel;
    }

    public String getKm() {
        return km;
    }

    public void setKm(String km) {
        this.km = km;
    }

    public String getReport() {
        return report;
    }

    public void setReport(String report) {
        this.report = report;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public long getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(long timeStamp) {
        this.timeStamp = timeStamp;
    }

    public String getRepairImg() {
        return RepairImg;
    }

    public void setRepairImg(String repairImg) {
        RepairImg = repairImg;
    }

    public String getSignatureImg() {
        return SignatureImg;
    }

    public void setSignatureImg(String signatureImg) {
        SignatureImg = signatureImg;
    }


}
