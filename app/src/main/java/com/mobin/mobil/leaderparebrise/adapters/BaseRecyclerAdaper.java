package com.mobin.mobil.leaderparebrise.adapters;

import androidx.recyclerview.widget.RecyclerView;

/**
 * Created by macbook on 23/11/2017.
 */

public abstract class BaseRecyclerAdaper extends RecyclerView.Adapter<GeneralViewHolder> {

    OnListClickListener listener;

    public void setOnItemClickListener(OnListClickListener listener) {
        this.listener = listener;
    }

    public interface OnListClickListener {
        void onItemClick(GeneralViewHolder generalViewHolder, int position);

        boolean onItemLongClick(int position);

    }
}
