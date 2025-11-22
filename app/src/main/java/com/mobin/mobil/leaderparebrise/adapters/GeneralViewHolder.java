package com.mobin.mobil.leaderparebrise.adapters;

import androidx.recyclerview.widget.RecyclerView;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.interfaces.OnHelpClickListener;
import com.mobin.mobil.leaderparebrise.interfaces.OnStepClickListener;
import com.mobin.mobil.leaderparebrise.utils.Util;

import java.util.List;

/**
 * Created by macbook on 23/11/2017.
 */

public class GeneralViewHolder extends RecyclerView.ViewHolder {
    public TextView day, dayName, textAddress, address, jobCreatedAt, jobEndedAt, stepNo, customerName, jobDesc,tvLogType,tvStatus,
            textMarque,textModel,textImmatriculation,textPièces,textVerificationSteps/*,textAmount*/;
    LinearLayout linearMainbg,linDisc,linVerificationSteps/*,linAmount*/;
    RelativeLayout header;
    Button step, help;
    View line, line_bottom;
    private List<?> list;


    GeneralViewHolder(View itemView, final BaseRecyclerAdaper.OnListClickListener listener, AdapterType adapterType) {
        super(itemView);
        setClickListener(listener);

        switch (adapterType) {
            case dates:
                initDateViews();
                break;
            case jobs:
                initJobViews();
                break;
            case steps:
                initStepViews();
                break;
            default:
                initFAQViews();
                break;
        }

    }

    private void initFAQViews() {
        textAddress = itemView.findViewById(R.id.question);
        jobDesc = itemView.findViewById(R.id.answer);
    }

    private void initStepViews() {
        step = itemView.findViewById(R.id.name);
        help = itemView.findViewById(R.id.help);
        stepNo = itemView.findViewById(R.id.no);
        line = itemView.findViewById(R.id.line_top);
        line_bottom = itemView.findViewById(R.id.line_bottom);
        linearMainbg = itemView.findViewById(R.id.linearMainbg);
    }

    void setList(List<?> list) {
        this.list = list;
    }

    private void initDateViews() {
        day = itemView.findViewById(R.id.day);
        dayName = itemView.findViewById(R.id.dayName);
        line = itemView.findViewById(R.id.line);
        if(Util.screenWidth ==0)
        {
            line.setLayoutParams(new LinearLayout.LayoutParams(102, line.getHeight()+2));
        }else
        {
            line.setLayoutParams(new LinearLayout.LayoutParams(Util.screenWidth, line.getHeight()+2));
        }

        linearMainbg = itemView.findViewById(R.id.linearMainbg);
    }

    private void initJobViews() {
        textAddress = itemView.findViewById(R.id.textAddress);
        address = itemView.findViewById(R.id.detail);
        jobCreatedAt = itemView.findViewById(R.id.start);
        jobEndedAt = itemView.findViewById(R.id.end);
        customerName = itemView.findViewById(R.id.customerName);
        //textCompanyName = itemView.findViewById(R.id.textCompanyName);
        textMarque = itemView.findViewById(R.id.textMarque);
        textModel = itemView.findViewById(R.id.textModel);
        textImmatriculation = itemView.findViewById(R.id.textImmatriculation);
        textPièces = itemView.findViewById(R.id.textPièces);
        textVerificationSteps= itemView.findViewById(R.id.textVerificationSteps);
        //textAmount= itemView.findViewById(R.id.textAmount);
        tvLogType= itemView.findViewById(R.id.tvLogType);
        tvStatus= itemView.findViewById(R.id.tvStatus);
        linDisc=(LinearLayout)itemView.findViewById(R.id.linDisc);
        header=(RelativeLayout) itemView.findViewById(R.id.header);
        line = itemView.findViewById(R.id.line);
        linVerificationSteps=(LinearLayout)itemView.findViewById(R.id.linVerificationSteps);
        //linAmount=(LinearLayout)itemView.findViewById(R.id.linAmount);
    }

    private void setClickListener(final BaseRecyclerAdaper.OnListClickListener listener) {
        if (listener != null) {
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    listener.onItemClick(GeneralViewHolder.this, getAdapterPosition());
                }
            });
            itemView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View view) {
                    return listener.onItemLongClick(getAdapterPosition());
                }
            });
        }
    }

    void setCustomViewClickListener(View v, BaseRecyclerAdaper.OnListClickListener listener) {
        setClickListener(listener);
        if (listener != null) {

            if (v.getId() == help.getId()) {
                final OnHelpClickListener h = (OnHelpClickListener) listener;
                help.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        h.OnHelpButtonClicked();
                    }
                });
            } else {

                final OnStepClickListener s = (OnStepClickListener) listener;
                step.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        int i = getAdapterPosition();
                        s.OnStepClicked(++i, GeneralViewHolder.this);
                    }
                });
            }
        }
    }

    enum AdapterType {
        dates, jobs, steps, faqs
    }
}
