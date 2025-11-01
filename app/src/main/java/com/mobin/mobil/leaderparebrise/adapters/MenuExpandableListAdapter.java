package com.mobin.mobil.leaderparebrise.adapters;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.controllers.BaseActivity;

import java.util.HashMap;
import java.util.List;

public class MenuExpandableListAdapter extends BaseExpandableListAdapter {

    private Context context;
    private List<String> expandableListTitle;
    private HashMap<String, List<String>> expandableListDetail;

    public MenuExpandableListAdapter(Context context, List<String> expandableListTitle,
                                     HashMap<String, List<String>> expandableListDetail)
    {
        this.context = context;
        this.expandableListTitle = expandableListTitle;
        this.expandableListDetail = expandableListDetail;
    }

    @Override
    public Object getChild(int listPosition, int expandedListPosition)
    {
        return this.expandableListDetail.get(this.expandableListTitle.get(listPosition)).get(expandedListPosition);
    }

    @Override
    public long getChildId(int listPosition, int expandedListPosition)
    {
        return expandedListPosition;
    }

    @Override
    public View getChildView(int listPosition, final int expandedListPosition, boolean isLastChild, View convertView, ViewGroup parent)
    {
        final String expandedListText = (String) getChild(listPosition, expandedListPosition);

        if (convertView == null)
        {
            LayoutInflater layoutInflater = (LayoutInflater) this.context
                    .getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = layoutInflater.inflate(R.layout.item_menu_sub_item, null);
        }
        TextView expandedListTextView = (TextView) convertView.findViewById(R.id.expandedListItem);

        expandedListTextView.setText(expandedListText);

        return convertView;
    }

    @Override
    public int getChildrenCount(int listPosition)
    {
        return this.expandableListDetail.get(this.expandableListTitle.get(listPosition)).size();
    }

    @Override
    public Object getGroup(int listPosition) {
        return this.expandableListTitle.get(listPosition);
    }

    @Override
    public int getGroupCount() {
        return this.expandableListTitle.size();
    }

    @Override
    public long getGroupId(int listPosition) {
        return listPosition;
    }

    @Override
    public View getGroupView(int listPosition, boolean isExpanded, View convertView, ViewGroup parent)
    {
        String listTitle = (String) getGroup(listPosition);
        if (convertView == null)
        {
            LayoutInflater layoutInflater = (LayoutInflater) this.context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = layoutInflater.inflate(R.layout.item_menu_group, null);
        }
        ImageView imageIcons = (ImageView) convertView.findViewById(R.id.imageIcons);
        TextView listTitleTextView = (TextView) convertView.findViewById(R.id.listTitle);
        ImageView imgRightIcon = (ImageView) convertView.findViewById(R.id.imgRightIcon);
        TextView textVersion = (TextView) convertView.findViewById(R.id.textVersion);

        listTitleTextView.setText(removeFirstChar(listTitle));

        if(listPosition == 0)
        {
            imageIcons.setVisibility(View.VISIBLE);
            imageIcons.setBackgroundResource(R.drawable.ic_edit_pencil);
            imgRightIcon.setVisibility(View.VISIBLE);
            textVersion.setVisibility(View.GONE);
            listTitleTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }/*else if (listPosition ==1)
        {
            imageIcons.setVisibility(View.VISIBLE);
            imageIcons.setBackgroundResource(R.drawable.ic_online);
            imgRightIcon.setVisibility(View.VISIBLE);
            //listTitleTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_settings, 0);
        }*/else if (listPosition ==1)
        {
            imageIcons.setVisibility(View.VISIBLE);
            imageIcons.setBackgroundResource(R.drawable.ic_faq_general);
            imgRightIcon.setVisibility(View.VISIBLE);
            textVersion.setVisibility(View.GONE);
            //listTitleTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_settings, 0);
        }else if (listPosition ==2)
        {
            imageIcons.setVisibility(View.VISIBLE);
            imageIcons.setBackgroundResource(R.drawable.ic_news_events);
            imgRightIcon.setVisibility(View.VISIBLE);
            textVersion.setVisibility(View.GONE);
           // listTitleTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_settings, 0);
        }else if (listPosition ==3)
        {
            imageIcons.setVisibility(View.VISIBLE);
            imageIcons.setBackgroundResource(R.drawable.ic_comments);
            imgRightIcon.setVisibility(View.VISIBLE);
            textVersion.setVisibility(View.GONE);
            listTitleTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }/*else if (listPosition ==5)
        {
            imageIcons.setVisibility(View.VISIBLE);
            imageIcons.setBackgroundResource(R.drawable.ic_my_options);
            imgRightIcon.setVisibility(View.VISIBLE);
            listTitleTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }else if (listPosition ==6)
        {
            imageIcons.setVisibility(View.VISIBLE);
            imageIcons.setBackgroundResource(R.drawable.ic_my_availabilities);
            imgRightIcon.setVisibility(View.VISIBLE);
            listTitleTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }*/else if (listPosition ==4)
        {
            imageIcons.setVisibility(View.VISIBLE);
            imageIcons.setBackgroundResource(R.drawable.ic_logout1);
            imgRightIcon.setVisibility(View.GONE);
            textVersion.setVisibility(View.GONE);
            listTitleTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }else if (listPosition ==5)
        {
            imageIcons.setVisibility(View.GONE);
            //imageIcons.setBackgroundResource(R.drawable.ic_logout1);
            imgRightIcon.setVisibility(View.GONE);
            textVersion.setVisibility(View.VISIBLE);
            try {
                PackageInfo pInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                String currentAppVersionCode = pInfo.versionName;
                textVersion.setText(currentAppVersionCode+"-dev");

            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }


            listTitleTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }


        return convertView;
    }

    @Override
    public boolean hasStableIds() {
        return false;
    }

    @Override
    public boolean isChildSelectable(int listPosition, int expandedListPosition) {
        return true;
    }

    public String removeFirstChar(String str){
        return str.substring(1, str.length());
    }
}