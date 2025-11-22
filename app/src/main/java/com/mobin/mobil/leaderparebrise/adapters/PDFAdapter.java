package com.mobin.mobil.leaderparebrise.adapters;

import android.content.Context;
import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.controllers.WebviewPDFActivity;
import com.mobin.mobil.leaderparebrise.model.AsBeforeDocListItem;

import java.util.List;

public class PDFAdapter extends RecyclerView.Adapter<PDFAdapter.MyViewHolder> {

    public Context context;
    List<AsBeforeDocListItem> arrMembershipPlan;

    public class MyViewHolder extends RecyclerView.ViewHolder
    {
        public TextView tv_title;
        public LinearLayout cardView;

        public MyViewHolder(View view)
        {
            super(view);
            tv_title = (TextView) view.findViewById(R.id.tv_title);
            cardView = (LinearLayout) view.findViewById(R.id.cardView);

        }
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType)
    {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pdf, parent, false);
        return new MyViewHolder(itemView);
    }

    public PDFAdapter(Context context, List<AsBeforeDocListItem> fields_list) {

        this.context = context;
        this.arrMembershipPlan = fields_list;

    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, final int position)
    {
        final AsBeforeDocListItem objCity = arrMembershipPlan.get(position);

        if (objCity.getName() != null)
        {
            holder.tv_title.setText(objCity.getName());
        }
//
//        if (objCity.getInformation() != null)
//        {
//            holder.tv_information.setText(objCity.getInformation());
//        }


        holder.cardView.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                WebviewPDFActivity.pdfPDFTitle=objCity.getName().trim();
                WebviewPDFActivity.pdfURL=objCity.getUrl().trim();
                Intent newintent= new Intent(context,WebviewPDFActivity.class);
                context.startActivity(newintent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return arrMembershipPlan.size();
    }




}
