package com.mobin.mobil.leaderparebrise.interfaces;

import com.mobin.mobil.leaderparebrise.model.PlumberJobs;

import java.util.List;

/**
 * Created by macbook on 23/11/2017.
 */

public interface OnListingListener
{
    void onListingReceived(List<PlumberJobs> plumberJobs);

    void onListingFailed(String error);
}
