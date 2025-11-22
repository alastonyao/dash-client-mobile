package com.mobin.mobil.leaderparebrise.adapters;

import android.content.Context;
import android.net.Uri;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.DataBase.DatabaseHandler;
import com.mobin.mobil.leaderparebrise.controllers.JobDetailActivity;
import com.mobin.mobil.leaderparebrise.gallaryclasses.CustomGallery;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

/**
 * Created by macbook on 23/11/2017.
 */

public class SelecectedPhotoAdaper extends RecyclerView.Adapter<SelecectedPhotoAdaper.ViewHolder> {
    private ArrayList<CustomGallery> galleryList;
    private Context context;
    DatabaseHandler db;

    public SelecectedPhotoAdaper(Context context, ArrayList<CustomGallery> galleryList) {
        this.galleryList = galleryList;
        this.context = context;
        db=new DatabaseHandler(context);
    }

    @Override
    public SelecectedPhotoAdaper.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_photo_gallary, viewGroup, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(SelecectedPhotoAdaper.ViewHolder viewHolder, final int pos) {

        viewHolder.img.setImageURI(Uri.parse("file://"+galleryList.get(pos).sdcardPath.toString()));

        viewHolder.imgDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                galleryList.remove(pos);
                notifyDataSetChanged();

                String strDamageImagesArray="";
                if(galleryList.size()> 0)
                {
                    for (int i =0; i< galleryList.size();i++)
                    {
                        if(i == 0)
                        {
                            strDamageImagesArray=galleryList.get(i).sdcardPath.toString();
                        }else
                        {
                            strDamageImagesArray=strDamageImagesArray+","+galleryList.get(i).sdcardPath.toString();
                        }
                    }
                }

                JobDetailActivity.plumberJobs.setMission_images(strDamageImagesArray);
                db.updateJobs(JobDetailActivity.plumberJobs);
                db.updateSessionJobs(JobDetailActivity.plumberJobs);
            }
        });

    }

    @Override
    public int getItemCount() {
        return galleryList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder{
        private ImageView img,imgDelete;
        public ViewHolder(View view) {
            super(view);

            img = (ImageView) view.findViewById(R.id.img);
            imgDelete= (ImageView) view.findViewById(R.id.imgDelete);
        }
    }
}

