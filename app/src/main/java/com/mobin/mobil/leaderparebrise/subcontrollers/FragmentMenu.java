package com.mobin.mobil.leaderparebrise.subcontrollers;


import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.adapters.MenuExpandableListAdapter;

import com.mobin.mobil.leaderparebrise.api.APIMobil;
import com.mobin.mobil.leaderparebrise.controllers.LoginActivity;
import com.mobin.mobil.leaderparebrise.controllers.ProfileActivity;
import com.mobin.mobil.leaderparebrise.helpers.AppPersistence;
import com.mobin.mobil.leaderparebrise.utils.ExpandableListMenu;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

import static com.mobin.mobil.leaderparebrise.helpers.AppPersistence.logoutUser;

public class FragmentMenu extends BaseFragment
{
	String TAG="FragmentMenu";

	Activity activity;
	private static final String ARG_SECTION_NUMBER = "section_number";
    SharedPreferences prefUpdate;

	public ImageView imgUserPhotos,imgEditIcon,imgRating;
	TextView textUsername;

    ExpandableListView expandableListView;
    MenuExpandableListAdapter expandableListAdapter;
    List<String> expandableListTitle;
    HashMap<String, List<String>> expandableListDetail;

	public FragmentMenu() {
	}

    @Override
    public void update(@NotNull Bundle data)
    {
        Log.e("call update","1");
    }

	public static FragmentMenu newInstance()
	{
		FragmentMenu fragment = new FragmentMenu();
//		Bundle args = new Bundle();
//		args.putInt(ARG_SECTION_NUMBER, sectionNumber);
//		fragment.setArguments(args);
		return fragment;
	}

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
    {
        return inflater.inflate(R.layout.fragment_menu, container, false);

    }

	@Override
    public void onViewCreated(@NonNull View rootView, @Nullable Bundle savedInstanceState)
    {
        super.onViewCreated(rootView, savedInstanceState);

		//rootView=inflater.inflate(R.layout.fragment_menu, container,false);
        prefUpdate= PreferenceManager.getDefaultSharedPreferences(getActivity());

		imgUserPhotos = (ImageView) rootView.findViewById(R.id.imgUserPhotos);
        imgEditIcon = (ImageView) rootView.findViewById(R.id.imgEditIcon);
        imgEditIcon.setVisibility(View.GONE);
        imgRating= (ImageView) rootView.findViewById(R.id.imgRating);

        imgRating.setImageResource(R.drawable.s3);


        textUsername = (TextView) rootView.findViewById(R.id.textUsername);

		expandableListView = (ExpandableListView) rootView.findViewById(R.id.expandableListView);

        expandableListDetail = ExpandableListMenu.getData();
        expandableListTitle = new ArrayList<>(expandableListDetail.keySet());
        expandableListAdapter = new MenuExpandableListAdapter(activity, expandableListTitle, expandableListDetail);
        expandableListView.setAdapter(expandableListAdapter);

        Collections.sort(expandableListTitle, new Comparator<String>()
        {
            @Override
            public int compare(String o1, String o2)
            {
                return o1.compareToIgnoreCase(o2);
            }
        });

        textUsername.setText(AppPersistence.first_name+" "+AppPersistence.last_name);
//        String UserId= prefUpdate.getString("user_id","");
//        if(!UserId.equalsIgnoreCase(""))
//        {
//            String email=prefUpdate.getString("email","");
//            String username=prefUpdate.getString("username","");
//            String profile_image=prefUpdate.getString("profile_image","");
//            String matri_id=prefUpdate.getString("matri_id","");
//
//            textUsername.setText(AppPersistence.first_name+" "+AppPersistence.last_name);
//            //textUserCode.setText(email);
//
//            if(!profile_image.equalsIgnoreCase(""))
//            {
//               // String finalImageURL= AppConstants.MAIN_URL+"profile_images/"+profile_image;
//
//               /* Bitmap bitmap= Bitmap2Base64.decodeBase64(profile_image);
//                Uri yourUri = AppConstants.getImageUri(activity,bitmap);*/
//
//                Picasso.with(activity)
//                        .load(profile_image)
//                        .transform(new CircleTransform())
//                        .placeholder(R.drawable.loadimage)
//                        .error(R.drawable.ic_profile)
//                        .into(imgUserPhotos);
//            }
//
//        }

        imgEditIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {

                //getMainActivity().finish();
            }
        });


        expandableListView.setOnGroupExpandListener(new ExpandableListView.OnGroupExpandListener()
        {
            @Override
            public void onGroupExpand(int groupPosition)
            {
                String selectedMenuName=expandableListTitle.get(groupPosition);
                if(selectedMenuName.equalsIgnoreCase("1Editer mon compte"))
                {
                    getMainActivity().startActivity(new Intent(getMainActivity(), ProfileActivity.class));
                }else if(selectedMenuName.equalsIgnoreCase("2FAQ Générale"))
                {
//                    activity.startActivity(new Intent(activity, ContactUsActivity.class).setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK));
//                    activity.finish();
                    Toast.makeText(getActivity(),"Prochainement",Toast.LENGTH_SHORT).show();
                }else if(selectedMenuName.equalsIgnoreCase("3News & événements"))
                {
//                    activity.startActivity(new Intent(activity, SettingActivity.class).setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK));
//                    activity.finish();
                    Toast.makeText(getActivity(),"Prochainement",Toast.LENGTH_SHORT).show();
                }else if(selectedMenuName.equalsIgnoreCase("4Commentaires"))
                {
                    Toast.makeText(getActivity(),"Prochainement",Toast.LENGTH_SHORT).show();
                }else if(selectedMenuName.equalsIgnoreCase("5Déconnexion"))
                {
                    LogoutAlert();
                }else if(selectedMenuName.equalsIgnoreCase("6Version installée"))
                {

                }
            }
        });

	}

	@Override
	public void onAttach(Activity activity1)
	{
		super.onAttach(activity1);
		activity=activity1;

		Log.e("call onAttach","1");
	}


    public void LogoutAlert()
    {
        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(activity);
        alertDialogBuilder.setTitle(activity.getResources().getString(R.string.app_name))
                .setMessage(getResources().getString(R.string.Are_you_sure_you_want_to_logout))
                .setCancelable(false)
                .setPositiveButton("Déconnexion",new DialogInterface.OnClickListener()
                {
                    public void onClick(DialogInterface dialog, int id)
                    {
                        logoutUser(activity);
                        Intent intentLogin = new Intent(getMainActivity(), LoginActivity.class);
                        startActivity(intentLogin);
                        getMainActivity().finish();
                    }
                })
                .setNegativeButton(getResources().getString(R.string.cancel),new DialogInterface.OnClickListener()
                {
                    public void onClick(DialogInterface dialog, int id)
                    {
                        dialog.dismiss();
                    }
                });

        AlertDialog alertDialog = alertDialogBuilder.create();
        alertDialog.show();
    }





}
