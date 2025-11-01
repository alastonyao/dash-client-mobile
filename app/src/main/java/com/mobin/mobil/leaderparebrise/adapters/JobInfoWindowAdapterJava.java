package com.mobin.mobil.leaderparebrise.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.Marker;
import com.mobin.mobil.leaderparebrise.model.JobMarkerInfo;
import com.leaderparebrise.R;

public class JobInfoWindowAdapterJava implements GoogleMap.InfoWindowAdapter {

    Context context;

    private JobMarkerInfo categoriesArrayList;

    public JobInfoWindowAdapterJava(Context ctx,JobMarkerInfo categoriesArrayList){
        this.context = ctx;
        this.categoriesArrayList = categoriesArrayList;
    }


    /*public JobInfoWindowAdapterJava(Context context, JobMarkerInfo categoriesArrayList) {
        super(context, 0, categoriesArrayList);
    }*/


    @Override
    public View getInfoWindow(Marker marker) {
        return null;
    }

    @Override
    public View getInfoContents(Marker marker) {


        JobMarkerInfo infoWindowData = (JobMarkerInfo) marker.getTag();

        View view = ((Activity)context).getLayoutInflater()
                .inflate(R.layout.marker_window, null);
        // Get the data item for this position

        // Lookup view for data population
        TextView tvName = (TextView) view.findViewById(R.id.header);

        // Populate the data into the template view using the data object
        tvName.setText(categoriesArrayList.getHeader());

        // Return the completed view to render on screen
        return view;
    }
}
