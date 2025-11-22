package com.mobin.mobil.leaderparebrise.subcontrollers;


import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.Location;
import android.os.Bundle;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.tasks.OnSuccessListener;
import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.DataBase.DatabaseHandler;
import com.mobin.mobil.leaderparebrise.adapters.BaseRecyclerAdaper;
import com.mobin.mobil.leaderparebrise.adapters.DatesAdapter;
import com.mobin.mobil.leaderparebrise.adapters.GeneralViewHolder;
import com.mobin.mobil.leaderparebrise.api.APIMobil;
import com.mobin.mobil.leaderparebrise.controllers.BaseActivity;
import com.mobin.mobil.leaderparebrise.controllers.JobDetailActivity;
import com.mobin.mobil.leaderparebrise.controllers.JobDetailActivityMission;
import com.mobin.mobil.leaderparebrise.interfaces.OnListingListener;
import com.mobin.mobil.leaderparebrise.interfaces.OnMissionStepCompleteListener;
import com.mobin.mobil.leaderparebrise.interfaces.OnUploadIntervationLocalDBListener;
import com.mobin.mobil.leaderparebrise.interfaces.OnUploadMissionLocalDBListener;
import com.mobin.mobil.leaderparebrise.model.PlumberCalendar;
//import com.mobin.mobil.leaderparebrise.model.PlumberJobs;
import com.mobin.mobil.leaderparebrise.model.PlumberJobs;
import com.mobin.mobil.leaderparebrise.model.beanJobs;
import com.mobin.mobil.leaderparebrise.utils.SLeekUI;
import com.mobin.mobil.leaderparebrise.utils.Util;
import com.mobin.mobil.leaderparebrise.utils.DownloadPDFTask;

import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

public class MapFragment1 extends BaseFragment implements OnMapReadyCallback,OnListingListener,OnUploadIntervationLocalDBListener,
		OnMissionStepCompleteListener,OnUploadMissionLocalDBListener
{

	String TAG="MapFragment1";
	private FusedLocationProviderClient fusedLocationClient;
	public GoogleMap googleMap;
	MarkerOptions markerOptions;
	public SharedPreferences prefUpdate;

	double currentLatitude=0.0;
	double currentLongitude=0.0;

	View rootView;
	Activity activity=null;


	public TextView header;
	public RecyclerView rvCalander;
	int lastCheckedPosition=0;
	ArrayList<PlumberCalendar> list = null;
		DatesAdapter adapterCalander=null;

		ProgressDialog progresDialog;
	DatabaseHandler db;
	beanJobs objJobSingleModel;

	public MapFragment1()
	{

	}

//	public OnListingListener onJobsListener;
//	public void setOnJobsListener(OnListingListener onJobsListener)
//	{
//		this.onJobsListener = onJobsListener;
//	}

//	private void updateUI(List<PlumberJobs> plumberJobs)
//	{
//		onJobsListener.onListingReceived(plumberJobs);
//	}

	public static MapFragment1 newInstance()
	{
		MapFragment1 fragment = new MapFragment1();
		Log.e("Map newInstance", "1");
		return fragment;
	}


	@Override
	public void onCreate(@Nullable Bundle savedInstanceState) {//1
		super.onCreate(savedInstanceState);
		fusedLocationClient = LocationServices.getFusedLocationProviderClient(getMainActivity());
		prefUpdate= PreferenceManager.getDefaultSharedPreferences(getActivity());
		db=new DatabaseHandler(getActivity());
	}

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)//2
	{
		return inflater.inflate(R.layout.fragment_map, container, false);

	}

	@Override
	public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {//3
		super.onViewCreated(view, savedInstanceState);

		if (BaseActivity.hasLocationPermission(getMainActivity())) {
			SupportMapFragment mapFragment = (SupportMapFragment) getChildFragmentManager().findFragmentById(R.id.map);
			mapFragment.getMapAsync(this);
		}
		header=(TextView) view.findViewById(R.id.header);
		rvCalander=(RecyclerView)view.findViewById(R.id.rv);

		SLeekUI.initRecyclerView(getMainActivity(),rvCalander, false);
		//setDatesAdapter();

		Log.e("call onViewCreated","1");
	}


	@SuppressLint("MissingPermission")
	@Override
	public void onMapReady(GoogleMap googleMap1)//4
	{
		this.googleMap = googleMap1;
//        if(checkPermissions())
//        {
//            googleMap.setMyLocationEnabled(true);
//        }
		enableLocation();

		fusedLocationClient.getLastLocation().addOnSuccessListener(new OnSuccessListener<Location>() {
			@Override
			public void onSuccess(Location location) {

				if (location != null) {
					try {
						currentLatitude = location.getLatitude();
						currentLongitude = location.getLongitude();
//
						//currentLatitude = 48.63638529999999;
						//currentLongitude = 2.322571499999981;
						LatLng latLng = new LatLng(currentLatitude, currentLongitude);

						googleMap.moveCamera(CameraUpdateFactory.newLatLng(latLng));
						googleMap.animateCamera(CameraUpdateFactory.zoomTo(15));
						markerOptions = new MarkerOptions();
						markerOptions.title("My Location");
						markerOptions.position(latLng);
						markerOptions.icon(BitmapDescriptorFactory.fromResource(R.drawable.current_marker));
						googleMap.addMarker(markerOptions);

					} catch (Exception e) {

					}

				}
			}
		});
	}


	//@SuppressLint("MissingPermission")
	public void enableLocation()
	{
		if (BaseActivity.hasLocationPermission(getMainActivity()))
			googleMap.setMyLocationEnabled(true);
	}



	@Override
	public void setUserVisibleHint(boolean isVisibleToUser)
	{
		super.setUserVisibleHint(isVisibleToUser);
		if (isVisibleToUser)
		{
			Log.e("Map setUserVisibleHint", "1");
			try {
                if(activity!=null) {
                    setDatesAdapter();
                }
            }catch (Exception e)
            {

            }


		}
		else {
		}
	}

	public void setDatesAdapter()
	{
		list = new ArrayList<PlumberCalendar>();
		list.clear();

		Calendar currentTimeC = Calendar.getInstance();

		DateFormat dateFormat = new SimpleDateFormat("dd MMMM yyyy", Locale.FRANCE);

		Calendar localCalendar = Calendar.getInstance(TimeZone.getDefault());
		int currentDayOfWeek=localCalendar.get(Calendar.DAY_OF_WEEK);

		String frenchDate = dateFormat.format(currentTimeC.getTime());
		header.setText(SLeekUI.capWordFirstLetter(frenchDate));

		for (int i=0;i<=13;i++)
		{

			if (i == 0) {

				if (currentDayOfWeek == 1) {
					currentTimeC.add(Calendar.DATE, -6);
				} else if (currentDayOfWeek == 2) {
					currentTimeC.add(Calendar.DATE, 0);
				} else if (currentDayOfWeek == 3) {
					currentTimeC.add(Calendar.DATE, -1);
				} else if (currentDayOfWeek == 4) {
					currentTimeC.add(Calendar.DATE, -2);
				} else if (currentDayOfWeek == 5) {
					currentTimeC.add(Calendar.DATE, -3);
				} else if (currentDayOfWeek == 6) {
					currentTimeC.add(Calendar.DATE, -4);
				} else if (currentDayOfWeek == 7) {
					currentTimeC.add(Calendar.DATE, -5);
				}
			}
			else {
				currentTimeC.add(Calendar.DATE, 1);
			}

			String finaldate = Util.getdateyyyyMMdd(dateFormat.format(currentTimeC.getTime()));
			int dayofmonth=currentTimeC.get(Calendar.DAY_OF_MONTH);
			list.add(new PlumberCalendar(currentTimeC.getDisplayName(Calendar.DAY_OF_WEEK, Calendar.SHORT, Locale.FRANCE),dayofmonth,finaldate));
		}

		lastCheckedPosition= prefUpdate.getInt("selected_date_pos",0);
		if(lastCheckedPosition == 0)
		{
			if (currentDayOfWeek == 1) {
				lastCheckedPosition = 6;
			} else if (currentDayOfWeek == 2) {
				lastCheckedPosition = 0;
			} else if (currentDayOfWeek == 3) {
				lastCheckedPosition = 1;
			} else if (currentDayOfWeek == 4) {
				lastCheckedPosition = 2;
			} else if (currentDayOfWeek == 5) {
				lastCheckedPosition = 3;
			} else if (currentDayOfWeek == 6) {
				lastCheckedPosition = 4;
			} else if (currentDayOfWeek == 7) {
				lastCheckedPosition = 5;
			}

			SharedPreferences.Editor editor=prefUpdate.edit();
			editor.putInt("selected_date_pos",lastCheckedPosition);
			editor.commit();
		}


		list.get(lastCheckedPosition).setSelected(true);

		adapterCalander = new DatesAdapter(getActivity(),list);
		rvCalander.setAdapter(adapterCalander);
		hitListingAPI(lastCheckedPosition);


		adapterCalander.setOnItemClickListener(new BaseRecyclerAdaper.OnListClickListener() {
			@Override
			public void onItemClick(GeneralViewHolder generalViewHolder, int position) {

				Log.d("MapFragment1","Item click call");
				//list.get(lastCheckedPosition).isSelected() = false;
				list.get(lastCheckedPosition).setSelected(false);
				lastCheckedPosition=position;
				list.get(position).setSelected(true);
				adapterCalander.notifyDataSetChanged();
				hitListingAPI(position);
				SharedPreferences.Editor editor=prefUpdate.edit();
				editor.putInt("selected_date_pos",lastCheckedPosition);
				editor.commit();
			}


			@Override
			public boolean onItemLongClick(int position) {
				return false;
			}
		});

	}

	private void hitListingAPI(int position)
	{

		Util.selectedDate=list.get(position).getSelectedDate();
		Log.e("data=",""+Util.selectedDate);

		if(Util.isNetworkAvailable(activity))
		{
			List<beanJobs> arrUpdateToLive = db.getUpdateNeededForLive("update");

			if(arrUpdateToLive != null && arrUpdateToLive.size() > 0)
			{
				updateLocalDBtoLive(arrUpdateToLive);
			}else
			{
				progresDialog=new ProgressDialog(getActivity());
				progresDialog.setCancelable(false);
				progresDialog.setMessage(getResources().getString(R.string.loading));
				progresDialog.setIndeterminate(true);
				progresDialog.show();

				APIMobil.getListing(Util.selectedDate, this);
			}

		}else
		{

			List<beanJobs>  arrJobsLocalData = db.getJobsByDate(Util.selectedDate);
			if(arrJobsLocalData != null && arrJobsLocalData.size() > 0)
			{
				updateUI(arrJobsLocalData);
			}else
			{
				googleMap.clear();
				LatLng latLng = new LatLng(currentLatitude, currentLongitude);

				googleMap.moveCamera(CameraUpdateFactory.newLatLng(latLng));
				googleMap.animateCamera(CameraUpdateFactory.zoomTo(15));
				markerOptions = new MarkerOptions();
				markerOptions.title("My Location");
				markerOptions.position(latLng);
				markerOptions.icon(BitmapDescriptorFactory.fromResource(R.drawable.current_marker));
				googleMap.addMarker(markerOptions);
			}

			Log.e("HomeFragment=> "," Internet not available.");
		}

		//APIMobil.getListing(Dates, this);

	}

	@Override
	public void onListingReceived(List<PlumberJobs> plumberJobs)
	{
		if(progresDialog !=null)
		{
			progresDialog.dismiss();
		}

		try {
			if (plumberJobs != null && plumberJobs.size() > 0)
			{
				//updateUI(plumberJobs);

				List<beanJobs> arrJobsLocal = db.getJobsByDate(Util.selectedDate);

				if(arrJobsLocal != null && arrJobsLocal.size() > 0)
				{
					for (int i=0;i<arrJobsLocal.size();i++)
					{
						db.deleteJob(arrJobsLocal.get(i));
					}

				}

				for (int i=0;i<plumberJobs.size();i++)
				{
					String pdfname="";
					String pdfURL="";
					try
					{
						if(! plumberJobs.get(i).getAsBeforeDocList().get(0).getName().equals("") && plumberJobs.get(i).getAsBeforeDocList().get(0).getName()!=null)
						{
							pdfname= plumberJobs.get(i).getAsBeforeDocList().get(0).getName();
						}

						if(! plumberJobs.get(i).getAsBeforeDocList().get(0).getUrl().equals("") && plumberJobs.get(i).getAsBeforeDocList().get(0).getUrl() !=null)
						{
							pdfURL= plumberJobs.get(i).getAsBeforeDocList().get(0).getUrl();
							new DownloadPDFTask(activity, pdfURL);
						}
					}catch (Exception e)
					{

					}

					String strStartDate= SLeekUI.formattedDateYYYYMMDD(plumberJobs.get(i).getStart_date());

					String contactNo="";
					if(plumberJobs.get(i).getLog_type().equals("meeting"))
					{
						contactNo=plumberJobs.get(i).getContact().getPhone();
					}else
					{
						contactNo=plumberJobs.get(i).getPhone();
					}

					db.addJobs(new beanJobs( plumberJobs.get(i).getId(), plumberJobs.get(i).getUser_id(), plumberJobs.get(i).getType(), plumberJobs.get(i).getMessage(), plumberJobs.get(i).getLog_type(), plumberJobs.get(i).getStart_date(),
						plumberJobs.get(i).getEnd_date(), plumberJobs.get(i).getEvent_type(), plumberJobs.get(i).getTechnician_id(), plumberJobs.get(i).getCurrent_steps(), plumberJobs.get(i).getIs_other_event_work(),
						plumberJobs.get(i).getIs_technician_work(), plumberJobs.get(i).getVitrage_name(), plumberJobs.get(i).getExtra().getSchedule_title(), plumberJobs.get(i).getExtra().getLat(), plumberJobs.get(i).getExtra().getLng(),
						plumberJobs.get(i).getExtra().getDossier_id(), plumberJobs.get(i).getExtra().getAdresse_intervention(),plumberJobs.get(i).getContact().getFirst_name(), plumberJobs.get(i).getContact().getLast_name(), plumberJobs.get(i).getContact().getCompany(),
						plumberJobs.get(i).getContact().getEmail(), contactNo, plumberJobs.get(i).getContact().getStreet_1(), plumberJobs.get(i).getExtra().getVille(), plumberJobs.get(i).getContact().getState(),
						plumberJobs.get(i).getContact().getCountry(), plumberJobs.get(i).getExtraData().getImmatriculation(), plumberJobs.get(i).getExtraData().getMarque(), plumberJobs.get(i).getExtraData().getModele(),
						plumberJobs.get(i).getVerification().getId_intervention(), plumberJobs.get(i).getVerification().getGreen_card(), plumberJobs.get(i).getVerification().getGreen_card(), plumberJobs.get(i).getVerification().getAnother_document(),
						plumberJobs.get(i).getVerification().getAnother_document_value(), plumberJobs.get(i).getVerification().getGet_check(), plumberJobs.get(i).getVerification().getGet_check_value(), plumberJobs.get(i).getVerification().getCheck_desc(),
						plumberJobs.get(i).getVerification().getInsurance_number(), plumberJobs.get(i).getVerification().getInsurance_number_value(), pdfname, pdfURL,
						"" /*is_updatable*/, "" /*step1*/, "" /*step2*/, "" /*step3*/, "" /*step4*/, "" /*step5*/, "" /*km*/,"" /*month*/, "" /*year*/, "" /*comment*/, "" /*damge_image*/,
						""/*damge_image_arr*/, "" /*is_ras*/, ""/*is_date_requird*/,""/*is_signature_image*/, "" /*doc_image1*/, ""/*doc_image2*/,""/*doc_image3*/, "" /*doc_image4*/,""/*survey_date*/,
						strStartDate,""/*last_step_comment*/,""/*last_step_image*/,plumberJobs.get(i).getContact().getTitre(),plumberJobs.get(i).getExtra().getCode_postal(),plumberJobs.get(i).getVerification().getAssurance_desc(),""/*mission_images*/,
							"","","","","",""));
				}


				List<beanJobs> arrJobsLocalData = db.getJobsByDate(Util.selectedDate);
				if(arrJobsLocalData != null && arrJobsLocalData.size() > 0)
				{
					updateUI(arrJobsLocalData);
				}

			} else {
				googleMap.clear();
				LatLng latLng = new LatLng(currentLatitude, currentLongitude);

				googleMap.moveCamera(CameraUpdateFactory.newLatLng(latLng));
				googleMap.animateCamera(CameraUpdateFactory.zoomTo(15));
				markerOptions = new MarkerOptions();
				markerOptions.title("My Location");
				markerOptions.position(latLng);
				markerOptions.icon(BitmapDescriptorFactory.fromResource(R.drawable.current_marker));
				googleMap.addMarker(markerOptions);

			}
		}catch (Exception e)
		{

		}

	}

	@Override
	public void onListingFailed(String error)
	{
		if(progresDialog !=null)
		{
			progresDialog.dismiss();
		}

	}


	private void updateUI(final List<beanJobs> plumberJobs)
	{
		googleMap.clear();


		LatLngBounds.Builder builder = new LatLngBounds.Builder();

		int arrSize=(plumberJobs.size()+1);

		for(int i= 0; i< arrSize; i++)
		{
			LatLng latLng=null;

			if(i == (arrSize-1))
			{
				latLng = new LatLng(currentLatitude, currentLongitude);
				googleMap.moveCamera(CameraUpdateFactory.newLatLng(latLng));
				googleMap.animateCamera(CameraUpdateFactory.zoomTo(15));
				markerOptions = new MarkerOptions();
				markerOptions.title("My Location");
				//markerOptions.snippet(""+","+"");
				markerOptions.position(latLng);
				markerOptions.icon(BitmapDescriptorFactory.fromResource(R.drawable.current_marker));
				googleMap.addMarker(markerOptions);

				builder.include(latLng);

				Log.e("current Latitude", "="+String.valueOf(currentLatitude));
				Log.e("current Longitude", "="+String.valueOf(currentLongitude));

			}else
			{

				if(! plumberJobs.get(i).getLat().equalsIgnoreCase("") && ! plumberJobs.get(i).getLng().equalsIgnoreCase(""))
				{
					Log.i("Latitude", plumberJobs.get(i).getLat());
					Log.i("Longitude", plumberJobs.get(i).getLng());

					double lat = Double.parseDouble(plumberJobs.get(i).getLat());
					double lng = Double.parseDouble(plumberJobs.get(i).getLng());

					final String Header = plumberJobs.get(i).getSchedule_title();
					final String strStartDate = SLeekUI.formattedFrenchDate(plumberJobs.get(i).getStart_date());
					final String strEndDate = SLeekUI.formattedFrenchDate(plumberJobs.get(i).getEnd_date());

					//arrayListMarkerInfo.add(new beanMarkerInfo(Header,strStartDate,strEndDate));

					latLng = new LatLng(lat, lng);
					googleMap.moveCamera(CameraUpdateFactory.newLatLng(latLng));
					googleMap.animateCamera(CameraUpdateFactory.zoomTo(15));
					markerOptions = new MarkerOptions();
					markerOptions.title(Header);
					markerOptions.snippet(strStartDate + "," + strEndDate);
					markerOptions.position(latLng);
					markerOptions.icon(BitmapDescriptorFactory.fromResource(R.drawable.marker));
					//googleMap.addMarker(markerOptions).showInfoWindow();
					googleMap.addMarker(markerOptions);

					builder.include(latLng);
				}
			}



			googleMap.setInfoWindowAdapter(new GoogleMap.InfoWindowAdapter()
			{
				@Override
				public View getInfoWindow(Marker marker)
				{
					View layout=null;

					try
					{
						if(marker.getTitle().equalsIgnoreCase("My Location"))
						{

						}else
						{
							layout  = getLayoutInflater().inflate(R.layout.marker_window, null);

							TextView header=(TextView)layout.findViewById(R.id.header);
							TextView start=(TextView)layout.findViewById(R.id.start);
							TextView end=(TextView)layout.findViewById(R.id.end);

							header.setText(marker.getTitle());
							List<String> elephantList = Arrays.asList(marker.getSnippet().split(","));
							start.setText(elephantList.get(0));
							end.setText(elephantList.get(1));
						}


					}catch ( Exception e)
					{

					}

					return layout;
				}

				@Override
				public View getInfoContents(Marker marker) {


					return null;
				}
			});

			googleMap.setOnInfoWindowClickListener(new GoogleMap.OnInfoWindowClickListener()
			{
				@Override
				public void onInfoWindowClick(Marker marker) {
					// TODO Auto-generated method stub


					String strTitle=marker.getTitle();
					for(int i= 0; i< plumberJobs.size(); i++)
					{
						if(strTitle.equalsIgnoreCase(plumberJobs.get(i).getSchedule_title()))
						{
							if(plumberJobs.get(i).getLog_type().equalsIgnoreCase("meeting"))//Intervention
							{
								JobDetailActivity.plumberJobs=plumberJobs.get(i);
								Intent detail = new Intent(getMainActivity(), JobDetailActivity.class);
								startActivity(detail);
								break;
							}else if(plumberJobs.get(i).getLog_type().equalsIgnoreCase("piece"))//Missions
							{
								JobDetailActivityMission.plumberJobs=plumberJobs.get(i);
								Intent detail = new Intent(getMainActivity(), JobDetailActivityMission.class);
								startActivity(detail);
								break;
							}

						}
					}


				}
			});

		}


		LatLngBounds bounds = builder.build();

		int width = getResources().getDisplayMetrics().widthPixels;
		int height = getResources().getDisplayMetrics().heightPixels;
		int padding = (int) (width * 0.30); // offset from edges of the map 10% of screen

		CameraUpdate cu = CameraUpdateFactory.newLatLngBounds(bounds, width, height, padding);
		googleMap.moveCamera(cu);
		googleMap.setPadding(0, 100, 0, 0);
		googleMap.animateCamera(cu);

	}


	@Override
	public void onResume() {
		super.onResume();
//		if(Util.isAPIRefreshHomePage)
//		{
//			Util.isAPIRefreshHomePage=false;
//			setDatesAdapter();
//		}
	}



	@Override
	public void onAttach(Activity activity1)
	{
		super.onAttach(activity1);
		activity=activity1;
		Log.e("call onAttach","1");
	}


	@Override
	public void update(@NotNull Bundle data)
	{
		Log.e("call update","1");
	}


	public void updateLocalDBtoLive(List<beanJobs> arrPlumberJobsUpdate)
	{


		objJobSingleModel=arrPlumberJobsUpdate.get(0);
		String typea = objJobSingleModel.getLog_type().toString().trim();

		if(typea.equals("meeting"))
		{
			String step1 = objJobSingleModel.getStep1().toString().trim();
			String step2 = objJobSingleModel.getStep2().toString().trim();
			String step3 = objJobSingleModel.getStep3().toString().trim();
			String step4 = objJobSingleModel.getStep4().toString().trim();

			String startingSteps="1";
			String totalStepsComplited="";

			if(!step1.equalsIgnoreCase(""))
			{
				startingSteps="1";
			}else if(!step2.equalsIgnoreCase(""))
			{
				startingSteps="2";
			}else if(!step3.equalsIgnoreCase(""))
			{
				startingSteps="3";
			}else if(!step4.equalsIgnoreCase(""))
			{
				startingSteps="4";
			}

			if(!step1.equalsIgnoreCase(""))
			{
				totalStepsComplited="1";
			}
			if(!step2.equalsIgnoreCase(""))
			{
				totalStepsComplited="2";
			}

			if(!step3.equalsIgnoreCase(""))
			{
				totalStepsComplited="3";
			}

			if(!step4.equalsIgnoreCase(""))
			{
				totalStepsComplited="4";
			}

			progresDialog=new ProgressDialog(getActivity());
			progresDialog.setCancelable(false);
			progresDialog.setMessage(getResources().getString(R.string.loading));
			progresDialog.setIndeterminate(true);
			progresDialog.show();

			uploadIntervaionDocuments(startingSteps,totalStepsComplited);


		}else
		{

			String step1 = objJobSingleModel.getStep1().toString().trim();
			String step2 = objJobSingleModel.getStep2().toString().trim();

			String startingSteps="1";
			String totalStepsComplited="";

			if(!step1.equalsIgnoreCase(""))
			{
				startingSteps="1";
			}else if(!step2.equalsIgnoreCase(""))
			{
				startingSteps="2";
			}


			if(!step1.equalsIgnoreCase(""))
			{
				totalStepsComplited="1";
			}
			if(!step2.equalsIgnoreCase(""))
			{
				totalStepsComplited="2";
			}


			progresDialog=new ProgressDialog(getActivity());
			progresDialog.setCancelable(false);
			progresDialog.setMessage(getResources().getString(R.string.loading));
			progresDialog.setIndeterminate(true);
			progresDialog.show();

			uploadMissionDocuments(startingSteps,totalStepsComplited);


			//APIMobil.stepsApiMission(objJobSingleModel.getId(), 1, this);
		}

	}



	private void uploadIntervaionDocuments(String startingSteps ,String totalStepsComplited)
	{

		MultipartBody.Builder builder = new MultipartBody.Builder();
		builder.setType(MultipartBody.FORM);

		if(totalStepsComplited.equals("1"))
		{
			builder.addFormDataPart("starting_step",startingSteps);
			builder.addFormDataPart("total_completed_step",totalStepsComplited);
			builder.addFormDataPart("step1_lat_long",objJobSingleModel.getStep1());
			builder.addFormDataPart("steps1_times",objJobSingleModel.getSteps1_times());
			builder.addFormDataPart("id_customer_activities", objJobSingleModel.getId());
			builder.addFormDataPart("dossier_id", objJobSingleModel.getDossier_id());
			builder.addFormDataPart("technician_id", objJobSingleModel.getTechnician_id());
		}else if(totalStepsComplited.equals("2"))
		{
			builder.addFormDataPart("starting_step",startingSteps);
			builder.addFormDataPart("total_completed_step",totalStepsComplited);
			builder.addFormDataPart("step1_lat_long",objJobSingleModel.getStep1());
			builder.addFormDataPart("step2_lat_long",objJobSingleModel.getStep2());
			builder.addFormDataPart("steps1_times",objJobSingleModel.getSteps1_times());
			builder.addFormDataPart("steps2_times",objJobSingleModel.getSteps2_times());
			builder.addFormDataPart("id_customer_activities", objJobSingleModel.getId());
			builder.addFormDataPart("dossier_id", objJobSingleModel.getDossier_id());
			builder.addFormDataPart("technician_id", objJobSingleModel.getTechnician_id());

		}else if(totalStepsComplited.equals("3"))
		{
			builder.addFormDataPart("starting_step",startingSteps);
			builder.addFormDataPart("total_completed_step",totalStepsComplited);
			builder.addFormDataPart("step1_lat_long",objJobSingleModel.getStep1());
			builder.addFormDataPart("step2_lat_long",objJobSingleModel.getStep2());
			builder.addFormDataPart("step3_lat_long",objJobSingleModel.getStep3());

			builder.addFormDataPart("steps1_times",objJobSingleModel.getSteps1_times());
			builder.addFormDataPart("steps2_times",objJobSingleModel.getSteps2_times());
			builder.addFormDataPart("steps3_times",objJobSingleModel.getSteps3_times());

			builder.addFormDataPart("id_customer_activities", objJobSingleModel.getId());
			builder.addFormDataPart("dossier_id", objJobSingleModel.getDossier_id());
			builder.addFormDataPart("technician_id", objJobSingleModel.getTechnician_id());
			builder.addFormDataPart("kilometre", objJobSingleModel.getKm());
			builder.addFormDataPart("fuel", "");
			builder.addFormDataPart("ct_date", objJobSingleModel.getSarvay_date());
			builder.addFormDataPart("comment", objJobSingleModel.getComment());

			File fileDamgeImage = new File(objJobSingleModel.getDamge_image());
			builder.addFormDataPart("repair_img", fileDamgeImage.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), fileDamgeImage));

			File fileSignatureImage =new File(objJobSingleModel.getIs_signature_image());
			builder.addFormDataPart("signature_img", fileSignatureImage.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), fileSignatureImage));


			//------------------------------

			ArrayList<String> filePathRepair = new ArrayList<>();
			if (objJobSingleModel.getDamge_image_arr() != null && !objJobSingleModel.getDamge_image_arr().equalsIgnoreCase(""))
			{
				String strImageArray =objJobSingleModel.getDamge_image_arr().toString().trim();

				List<String> elephantList = Arrays.asList(strImageArray.split(","));
				for (int i = 0; i < elephantList.size(); i++)
				{
					String filePath=elephantList.get(i);
					String strFilePath  = filePath.replace("file://", "" );
					filePathRepair.add(strFilePath);
				}

			}

			for (int i = 0; i < filePathRepair.size(); i++)
			{
				File file = new File(filePathRepair.get(i));
				builder.addFormDataPart("car_damage_images[]", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file));
			}


			//------------------------------

			String isPamentReceived="0";

			//ArrayList<String> filePathsDocImage = new ArrayList<>();

			if (! objJobSingleModel.getDoc_image1().equalsIgnoreCase(""))
			{
				isPamentReceived="1";
				//filePathsDocImage.add(objJobSingleModel.getDoc_image1());
				File file1 = new File(objJobSingleModel.getDoc_image1());
				String strFileName = file1.getName();
				String strEextension = Util.getFileExtension(file1);
				String filename="Green_Card_"+System.currentTimeMillis()+"."+strEextension;
				builder.addFormDataPart("verification_images[]", filename, RequestBody.create(MediaType.parse("multipart/form-data"), file1));

			}
			if (! objJobSingleModel.getDoc_image2().equalsIgnoreCase(""))
			{
				isPamentReceived="1";
				//filePathsDocImage.add(objJobSingleModel.getDoc_image2());
				File file1 = new File(objJobSingleModel.getDoc_image2());
				String strEextension = Util.getFileExtension(file1);
				String filename="Gray_Card_"+System.currentTimeMillis()+"."+strEextension;
				builder.addFormDataPart("verification_images[]", filename, RequestBody.create(MediaType.parse("multipart/form-data"), file1));
			}
			if (! objJobSingleModel.getDoc_image3().equalsIgnoreCase(""))
			{
				isPamentReceived="1";
				//filePathsDocImage.add(objJobSingleModel.getDoc_image3());
				File file1 = new File(objJobSingleModel.getDoc_image3());
				String strEextension = Util.getFileExtension(file1);
				String filename="Another_Document_"+System.currentTimeMillis()+"."+strEextension;
				builder.addFormDataPart("verification_images[]", filename, RequestBody.create(MediaType.parse("multipart/form-data"), file1));
			}
			if (! objJobSingleModel.getDoc_image4().equalsIgnoreCase(""))
			{
				isPamentReceived="1";
				//filePathsDocImage.add(objJobSingleModel.getDoc_image4().toString());
				File file1 = new File(objJobSingleModel.getDoc_image4().toString());
				String strEextension = Util.getFileExtension(file1);
				String filename="Payment_"+System.currentTimeMillis()+"."+strEextension;
				builder.addFormDataPart("verification_images[]", filename, RequestBody.create(MediaType.parse("multipart/form-data"), file1));
			}

//			for (int i = 0; i < filePathsDocImage.size(); i++)
//			{
//				File file = new File(filePathsDocImage.get(i));
//				builder.addFormDataPart("verification_images[]", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file));
//			}

			builder.addFormDataPart("is_payment_received", isPamentReceived);

			//------------------------------

		}else if(totalStepsComplited.equals("4"))
		{
			builder.addFormDataPart("starting_step",startingSteps);
			builder.addFormDataPart("total_completed_step",totalStepsComplited);
			builder.addFormDataPart("step1_lat_long",objJobSingleModel.getStep1());
			builder.addFormDataPart("step2_lat_long",objJobSingleModel.getStep2());
			builder.addFormDataPart("step3_lat_long",objJobSingleModel.getStep3());
			builder.addFormDataPart("step4_lat_long",objJobSingleModel.getStep4());
			builder.addFormDataPart("last_step_comment", objJobSingleModel.getLast_step_comment());

			builder.addFormDataPart("steps1_times",objJobSingleModel.getSteps1_times());
			builder.addFormDataPart("steps2_times",objJobSingleModel.getSteps2_times());
			builder.addFormDataPart("steps3_times",objJobSingleModel.getSteps3_times());
			builder.addFormDataPart("steps4_times",objJobSingleModel.getSteps4_times());
			builder.addFormDataPart("review",objJobSingleModel.getSteps4_reviews());
			builder.addFormDataPart("rating",objJobSingleModel.getSteps4_rate());

			builder.addFormDataPart("id_customer_activities", objJobSingleModel.getId());
			builder.addFormDataPart("dossier_id", objJobSingleModel.getDossier_id());
			builder.addFormDataPart("technician_id", objJobSingleModel.getTechnician_id());
			builder.addFormDataPart("kilometre", objJobSingleModel.getKm());
			builder.addFormDataPart("fuel", "");
			builder.addFormDataPart("ct_date", objJobSingleModel.getSarvay_date());
			builder.addFormDataPart("comment", objJobSingleModel.getComment());

			File fileDamgeImage = new File(objJobSingleModel.getDamge_image());
			builder.addFormDataPart("repair_img", fileDamgeImage.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), fileDamgeImage));

			File fileSignatureImage =new File(objJobSingleModel.getIs_signature_image());
			builder.addFormDataPart("signature_img", fileSignatureImage.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), fileSignatureImage));


			//------------------------------

			ArrayList<String> filePathRepair = new ArrayList<>();
			if (objJobSingleModel.getDamge_image_arr() != null && !objJobSingleModel.getDamge_image_arr().equalsIgnoreCase(""))
			{
				String strImageArray =objJobSingleModel.getDamge_image_arr().toString().trim();

				List<String> elephantList = Arrays.asList(strImageArray.split(","));
				for (int i = 0; i < elephantList.size(); i++)
				{
					String filePath=elephantList.get(i);
					String strFilePath  = filePath.replace("file://", "" );
					filePathRepair.add(strFilePath);
				}

			}

			for (int i = 0; i < filePathRepair.size(); i++)
			{
				File file = new File(filePathRepair.get(i));
				builder.addFormDataPart("car_damage_images[]", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file));
			}

			//------------------------------

			String isPamentReceived="0";

			//ArrayList<String> filePathsDocImage = new ArrayList<>();

//			if (! objJobSingleModel.getDoc_image1().equalsIgnoreCase(""))
//			{
//				isPamentReceived="1";
//				filePathsDocImage.add(objJobSingleModel.getDoc_image1());
//			}
//			if (! objJobSingleModel.getDoc_image2().equalsIgnoreCase(""))
//			{
//				isPamentReceived="1";
//				filePathsDocImage.add(objJobSingleModel.getDoc_image2());
//			}
//			if (! objJobSingleModel.getDoc_image3().equalsIgnoreCase(""))
//			{
//				isPamentReceived="1";
//				filePathsDocImage.add(objJobSingleModel.getDoc_image3());
//			}
//			if (! objJobSingleModel.getDoc_image4().equalsIgnoreCase(""))
//			{
//				isPamentReceived="1";
//				filePathsDocImage.add(objJobSingleModel.getDoc_image4().toString());
//			}
//
//			for (int i = 0; i < filePathsDocImage.size(); i++)
//			{
//				File file = new File(filePathsDocImage.get(i));
//				builder.addFormDataPart("verification_images[]", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file));
//			}

			if (! objJobSingleModel.getDoc_image1().equalsIgnoreCase(""))
			{
				isPamentReceived="1";
				//filePathsDocImage.add(objJobSingleModel.getDoc_image1());
				File file1 = new File(objJobSingleModel.getDoc_image1());
				String strFileName = file1.getName();
				String strEextension = Util.getFileExtension(file1);
				String filename="Green_Card_"+System.currentTimeMillis()+"."+strEextension;
				builder.addFormDataPart("verification_images[]", filename, RequestBody.create(MediaType.parse("multipart/form-data"), file1));

			}
			if (! objJobSingleModel.getDoc_image2().equalsIgnoreCase(""))
			{
				isPamentReceived="1";
				//filePathsDocImage.add(objJobSingleModel.getDoc_image2());
				File file1 = new File(objJobSingleModel.getDoc_image2());
				String strEextension = Util.getFileExtension(file1);
				String filename="Gray_Card_"+System.currentTimeMillis()+"."+strEextension;
				builder.addFormDataPart("verification_images[]", filename, RequestBody.create(MediaType.parse("multipart/form-data"), file1));
			}
			if (! objJobSingleModel.getDoc_image3().equalsIgnoreCase(""))
			{
				isPamentReceived="1";
				//filePathsDocImage.add(objJobSingleModel.getDoc_image3());
				File file1 = new File(objJobSingleModel.getDoc_image3());
				String strEextension = Util.getFileExtension(file1);
				String filename="Another_Document_"+System.currentTimeMillis()+"."+strEextension;
				builder.addFormDataPart("verification_images[]", filename, RequestBody.create(MediaType.parse("multipart/form-data"), file1));
			}
			if (! objJobSingleModel.getDoc_image4().equalsIgnoreCase(""))
			{
				isPamentReceived="1";
				//filePathsDocImage.add(objJobSingleModel.getDoc_image4().toString());
				File file1 = new File(objJobSingleModel.getDoc_image4().toString());
				String strEextension = Util.getFileExtension(file1);
				String filename="Payment_"+System.currentTimeMillis()+"."+strEextension;
				builder.addFormDataPart("verification_images[]", filename, RequestBody.create(MediaType.parse("multipart/form-data"), file1));
			}



			builder.addFormDataPart("is_payment_received", isPamentReceived);


			//------------------------------

			ArrayList<String> lastStepImageRepair = new ArrayList<>();
			if (objJobSingleModel.getLast_step_image() != null && !objJobSingleModel.getLast_step_image().equalsIgnoreCase(""))
			{
				String strImageArray =objJobSingleModel.getLast_step_image().toString().trim();

				List<String> elephantList = Arrays.asList(strImageArray.split(","));
				for (int i = 0; i < elephantList.size(); i++)
				{
					String filePath=elephantList.get(i);
					String strFilePath  = filePath.replace("file://", "" );
					lastStepImageRepair.add(strFilePath);
				}

			}

			for (int i = 0; i < lastStepImageRepair.size(); i++)
			{
				File file = new File(lastStepImageRepair.get(i));
				builder.addFormDataPart("last_step_img[]", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file));
			}

			//------------------------------

			//File file =new File(objJobSingleModel.getLast_step_image());
			//builder.addFormDataPart("last_step_img", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file));

		}

		MultipartBody requestBody = builder.build();
		APIMobil.updateIntervationLocalDatabase(requestBody, this);

	}


	@Override
	public void OnDocumentUploadSuccess(String step) {
		Log.e("HomeFragment","OnDocumentUploadSuccess");

		db.deleteJob(objJobSingleModel);
		if (progresDialog != null )
		{
			progresDialog.dismiss();
		}

		List<beanJobs> arrUpdateToLive = db.getUpdateNeededForLive("update");

		if(arrUpdateToLive != null && arrUpdateToLive.size() > 0)
		{
			updateLocalDBtoLive(arrUpdateToLive);
		}else
		{
			List<beanJobs> arrJobsLocal = db.getAllJobs();

			if(arrJobsLocal != null && arrJobsLocal.size() > 0)
			{
				for (int i = 0; i < arrJobsLocal.size(); i++)
				{
					db.deleteJob(arrJobsLocal.get(i));
				}
			}

			APIMobil.getListing(Util.selectedDate, this);
		}
	}

	@Override
	public void OnDocumentUploadFail(String step, String error) {

		Log.e("HomeFragment","OnDocumentUploadFail");
		if (progresDialog != null )
		{
			progresDialog.dismiss();
		}
	}





	//---------------------------------- Upload Mission DAta-------------------------------


	private void uploadMissionDocuments(String startingSteps ,String totalStepsComplited)
	{

		MultipartBody.Builder builder = new MultipartBody.Builder();
		builder.setType(MultipartBody.FORM);

		if(totalStepsComplited.equals("1"))
		{
			builder.addFormDataPart("starting_step",startingSteps);
			builder.addFormDataPart("total_completed_step",totalStepsComplited);
			builder.addFormDataPart("step1_lat_long",objJobSingleModel.getStep1());
			builder.addFormDataPart("steps1_times",objJobSingleModel.getSteps1_times());
			builder.addFormDataPart("appointment_id", objJobSingleModel.getId());
			builder.addFormDataPart("technician_id", objJobSingleModel.getTechnician_id());
		}else if(totalStepsComplited.equals("2"))
		{
			builder.addFormDataPart("starting_step",startingSteps);
			builder.addFormDataPart("total_completed_step",totalStepsComplited);
			builder.addFormDataPart("step1_lat_long",objJobSingleModel.getStep1());
			builder.addFormDataPart("step2_lat_long",objJobSingleModel.getStep2());
			builder.addFormDataPart("steps1_times",objJobSingleModel.getSteps1_times());
			builder.addFormDataPart("steps2_times",objJobSingleModel.getSteps2_times());
			builder.addFormDataPart("appointment_id", objJobSingleModel.getId());
			builder.addFormDataPart("technician_id", objJobSingleModel.getTechnician_id());
			//------------------------------

			ArrayList<String> fileMissionImage = new ArrayList<>();
			if (objJobSingleModel.getMission_images() != null && !objJobSingleModel.getMission_images().equalsIgnoreCase(""))
			{
				String strImageArray =objJobSingleModel.getMission_images().toString().trim();

				List<String> elephantList = Arrays.asList(strImageArray.split(","));
				for (int i = 0; i < elephantList.size(); i++)
				{
					String filePath=elephantList.get(i);
					String strFilePath  = filePath.replace("file://", "" );
					fileMissionImage.add(strFilePath);
				}

			}

			for (int i = 0; i < fileMissionImage.size(); i++)
			{
				File file = new File(fileMissionImage.get(i));
				builder.addFormDataPart("mission_images[]", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file));
			}

		}

		MultipartBody requestBody = builder.build();
		APIMobil.updateMissionLocalDatabase(requestBody, this);

	}


	@Override
	public void OnMissionDocumentUploadSuccess(String step) {
		Log.e("HomeFragment","OnMissionDocumentUploadSuccess");

		db.deleteJob(objJobSingleModel);
		if (progresDialog != null )
		{
			progresDialog.dismiss();
		}

		List<beanJobs> arrUpdateToLive = db.getUpdateNeededForLive("update");

		if(arrUpdateToLive != null && arrUpdateToLive.size() > 0)
		{
			updateLocalDBtoLive(arrUpdateToLive);
		}else
		{
			List<beanJobs> arrJobsLocal = db.getAllJobs();

			if(arrJobsLocal != null && arrJobsLocal.size() > 0)
			{
				for (int i = 0; i < arrJobsLocal.size(); i++)
				{
					db.deleteJob(arrJobsLocal.get(i));
				}
			}

			APIMobil.getListing(Util.selectedDate, this);
		}
	}

	@Override
	public void OnMissionDocumentUploadFail(String step, String error) {

		Log.e("HomeFragment","OnMissionDocumentUploadFail");
		if (progresDialog != null )
		{
			progresDialog.dismiss();
		}
	}






	@Override
	public void OnMissionStepCompleted(int step)
	{
		Log.e("HomeFragment","OnMissionStepCompleted");
		db.deleteJob(objJobSingleModel);
		if (progresDialog != null )
		{
			progresDialog.dismiss();
		}

		List<beanJobs> arrUpdateToLive = db.getUpdateNeededForLive("update");
		if(arrUpdateToLive != null && arrUpdateToLive.size() > 0)
		{
			updateLocalDBtoLive(arrUpdateToLive);
		}else
		{
			List<beanJobs> arrJobsLocal = db.getAllJobs();

			if(arrJobsLocal != null && arrJobsLocal.size() > 0)
			{
				for (int i = 0; i < arrJobsLocal.size(); i++)
				{
					db.deleteJob(arrJobsLocal.get(i));
				}
			}

			APIMobil.getListing(Util.selectedDate, this);
		}

	}

	@Override
	public void OnMissionStepFailed(int step, String error)
	{
		Log.e("HomeFragment","OnMissionStepFailed");
		if (progresDialog != null )
		{
			progresDialog.dismiss();
		}

	}


}
