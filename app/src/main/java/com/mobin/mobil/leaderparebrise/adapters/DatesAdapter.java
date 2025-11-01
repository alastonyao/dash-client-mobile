package com.mobin.mobil.leaderparebrise.adapters;

import android.app.Activity;
import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.model.PlumberCalendar;
import com.mobin.mobil.leaderparebrise.utils.Util;

import java.util.Calendar;
import java.util.List;

/**
 * Created by macbook on 22/11/2017.
 */

public class DatesAdapter extends BaseRecyclerAdaper {

    public Context context;
    private List<PlumberCalendar> calendar;

    public DatesAdapter(Activity context, List<PlumberCalendar> calendar) {
        this.context = context;
        this.calendar = calendar;
    }

    @Override
    public GeneralViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        GeneralViewHolder holder = new GeneralViewHolder(View.inflate(parent.getContext(), R.layout.adapter_layout, null), listener, GeneralViewHolder.AdapterType.dates);
        holder.setList(calendar);
        return holder;
    }

    @Override
    public void onBindViewHolder(GeneralViewHolder holder, int position) {
        PlumberCalendar plumberCalendar = calendar.get(position);

        //Log.d("DatesAdapter","select = "+plumberCalendar.isSelected());

        /*int a = Integer.parseInt(plumberCalendar.getDay());
        for (int i=1; i<=31; i++) {
            Log.d("DatesAdapter",""+i);
            if (i == a) {
                //holder.day.getText().
            }
        }*/
        if (plumberCalendar.isSelected()) {
            holder.line.setVisibility(View.VISIBLE);



            /*holder.day.setTextColor(ContextCompat.getColor(context, R.color.colorAccent));
            holder.dayName.setTextColor(ContextCompat.getColor(context, R.color.colorAccent));*/

//            holder.day.setTextColor(Color.WHITE);
//            holder.dayName.setTextColor(Color.WHITE);
        } else {
            holder.line.setVisibility(View.INVISIBLE);
//            holder.day.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.btn_color));
//            holder.dayName.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.btn_color));


        }

        holder.day.setText(plumberCalendar.getDay());
        holder.dayName.setText(plumberCalendar.getDayName().replace(".", ""));

        // get current date
        Calendar calendar = Calendar.getInstance();
        String day = String.valueOf(calendar.get(Calendar.DAY_OF_MONTH));

        if (day.equalsIgnoreCase(plumberCalendar.getDay())) {
            holder.linearMainbg.setBackgroundColor(ContextCompat.getColor(context, R.color.gray));
            //holder.day.setTextColor(ContextCompat.getColor(context, R.color.white));
            //holder.dayName.setTextColor(ContextCompat.getColor(context, R.color.white));
        } else {
            holder.linearMainbg.setBackgroundColor(ContextCompat.getColor(context, R.color.white));
        }

      //  Log.d("DatesAdapter","DAY = "+plumberCalendar.getDay());
      //  Log.d("DatesAdapter","dAY NAME = "+plumberCalendar.getDayName());
    }


    @Override
    public int getItemCount() {
        return calendar.size();
    }

}
