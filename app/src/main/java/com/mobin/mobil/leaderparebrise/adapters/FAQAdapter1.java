package com.mobin.mobil.leaderparebrise.adapters;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.model.Question;

import java.util.List;

/**
 * Created by macbook on 23/11/2017.
 */

public class FAQAdapter1 extends BaseRecyclerAdaper {

    private List<Question> list;

    public FAQAdapter1(List<Question> list) {
        this.list = list;
    }

    @Override
    public GeneralViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        GeneralViewHolder holder = new GeneralViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_questions, parent, false), listener, GeneralViewHolder.AdapterType.faqs);
        holder.setList(list);
        return holder;
    }

    @Override
    public void onBindViewHolder(GeneralViewHolder holder, int position) {
        Question question = list.get(position);
        String answer = question.getAnswer().getAnswer();

        try {
            holder.textAddress.setText(question.getAnswer().toString());

            if (TextUtils.isEmpty(answer)) {
                holder.jobDesc.setVisibility(View.GONE);

            } else {
                holder.jobDesc.setVisibility(View.VISIBLE);
                holder.jobDesc.setText(answer);
            }

        }catch (Exception e)
        {

        }


    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
