package com.mobin.mobil.leaderparebrise.model;

/**
 * Created by macbook on 22/11/2017.
 */

public class beanMarkerInfo
{

    private String Title;
    private String StartDate, EndDate;

    public beanMarkerInfo() {
    }

    public beanMarkerInfo(String title, String startDate, String endDate) {
        Title = title;
        StartDate = startDate;
        EndDate = endDate;
    }

    public String getTitle() {
        return Title;
    }

    public void setTitle(String title) {
        Title = title;
    }

    public String getStartDate() {
        return StartDate;
    }

    public void setStartDate(String startDate) {
        StartDate = startDate;
    }

    public String getEndDate() {
        return EndDate;
    }

    public void setEndDate(String endDate) {
        EndDate = endDate;
    }

}
