package com.mobin.mobil.leaderparebrise.interfaces;

import com.mobin.mobil.leaderparebrise.adapters.BaseRecyclerAdaper;
import com.mobin.mobil.leaderparebrise.adapters.GeneralViewHolder;

/**
 * Created by macbook on 24/11/2017.
 */

public interface OnStepClickListener extends BaseRecyclerAdaper.OnListClickListener {
    void OnStepClicked(int stepNo, GeneralViewHolder holder);
}
