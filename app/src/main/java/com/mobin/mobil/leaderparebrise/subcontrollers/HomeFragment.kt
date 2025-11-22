package com.mobin.mobil.leaderparebrise.subcontrollers


import android.app.ProgressDialog
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.os.Handler
import android.preference.PreferenceManager
import androidx.fragment.app.Fragment
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import android.util.DisplayMetrics
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.leaderparebrise.R
import com.leaderparebrise.databinding.AdapterStepsBinding
import com.leaderparebrise.databinding.FragmentHomeBinding
import com.mobin.mobil.leaderparebrise.DataBase.DatabaseHandler
import com.mobin.mobil.leaderparebrise.adapters.BaseRecyclerAdaper
import com.mobin.mobil.leaderparebrise.adapters.DatesAdapter
import com.mobin.mobil.leaderparebrise.adapters.GeneralViewHolder
import com.mobin.mobil.leaderparebrise.adapters.JobsAdapter
import com.mobin.mobil.leaderparebrise.api.APIMobil
import com.mobin.mobil.leaderparebrise.controllers.JobDetailActivity
import com.mobin.mobil.leaderparebrise.model.PlumberCalendar
import com.mobin.mobil.leaderparebrise.model.PlumberJobs
import com.mobin.mobil.leaderparebrise.utils.SLeekUI
import java.text.SimpleDateFormat
import java.util.*
import com.mobin.mobil.leaderparebrise.controllers.JobDetailActivityMission
import com.mobin.mobil.leaderparebrise.interfaces.*
import com.mobin.mobil.leaderparebrise.model.beanJobs
import com.mobin.mobil.leaderparebrise.utils.DownloadPDFTask
import com.mobin.mobil.leaderparebrise.utils.Util
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import java.io.File


/**
 * A simple [Fragment] subclass.
 * Use the [HomeFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class HomeFragment : BaseFragment(), OnListingListener, SwipeRefreshLayout.OnRefreshListener, /*OnStepCompleteListener, OnDocumentUploadListener,*/ OnUploadIntervationLocalDBListener, OnMissionStepCompleteListener,OnUploadMissionLocalDBListener {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    var prefUpdate: SharedPreferences?=null;
    var handler: Handler?=null
    var myRunnable: Runnable?=null
    var db: DatabaseHandler?=null

    var  objJobSingleModel: beanJobs?=null
    var progresDialog: ProgressDialog?=null
    var lastCheckedPosition = 0

    override fun update(data: Bundle)
    {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        SLeekUI.initRecyclerView(activity,binding.rv, false)
        SLeekUI.initRecyclerView(activity,binding.rv1, true)

        Log.e("call onViewCreated","1");
        Util.isAPIRefreshHomePage = false
        prefUpdate = PreferenceManager.getDefaultSharedPreferences(getActivity())
        db= DatabaseHandler(activity);

        setDatesAdapter()
        //hitListingAPI(lastCheckedPosition)
    }

//    override fun setUserVisibleHint(isVisibleToUser:Boolean)
//    {
//        super.setUserVisibleHint(isVisibleToUser)
//        if (isVisibleToUser)
//        {
//            Log.e("Home setUserVisibleHint", "1")
//            try
//            {
//                if(activity!=null)
//                {
//                    setDatesAdapter();
//                }
//            }
//            catch (e:Exception) {
//            }
//        }
//        else
//        {
//
//        }
//    }

    var list: MutableList<PlumberCalendar>? = null
    private fun setDatesAdapter() {
        list = getMainActivity().list
        list?.clear()
        val currentTimeC: Calendar = Calendar.getInstance()
        val dateFormat = SimpleDateFormat("dd MMMM yyyy", Locale.FRANCE)
        val localCalendar = Calendar.getInstance(TimeZone.getDefault())
        val currentDayOfWeek = localCalendar.get(Calendar.DAY_OF_WEEK)

        val frenchDate = dateFormat.format(currentTimeC.time)//27 mai 2018
        binding.header.text = SLeekUI.capWordFirstLetter(frenchDate)
        for (i in 0..13)
        {
            if (i == 0) {
                //currentTimeC.add(Calendar.DATE, -dayOfWeek)

                if (currentDayOfWeek == 1) {
                    currentTimeC.add(Calendar.DATE, -6)
                } else if (currentDayOfWeek == 2) {
                    currentTimeC.add(Calendar.DATE, 0)
                } else if (currentDayOfWeek == 3) {
                    currentTimeC.add(Calendar.DATE, -1)
                } else if (currentDayOfWeek == 4) {
                    currentTimeC.add(Calendar.DATE, -2)
                } else if (currentDayOfWeek == 5) {
                    currentTimeC.add(Calendar.DATE, -3)
                } else if (currentDayOfWeek == 6) {
                    currentTimeC.add(Calendar.DATE, -4)
                } else if (currentDayOfWeek == 7) {
                    currentTimeC.add(Calendar.DATE, -5)
                }
            }
            else {
                currentTimeC.add(Calendar.DATE, 1)
            }
            val finaldate = Util.getdateyyyyMMdd(dateFormat.format(currentTimeC.time))

            var dayofmonth=currentTimeC.get(Calendar.DAY_OF_MONTH)
            list?.add(PlumberCalendar(currentTimeC.getDisplayName(Calendar.DAY_OF_WEEK, Calendar.SHORT, Locale.FRANCE),dayofmonth,finaldate))
        }

        lastCheckedPosition =prefUpdate!!.getInt("selected_date_pos", 0)
        if (lastCheckedPosition == 0)
        {
            if (currentDayOfWeek == 1) {
                lastCheckedPosition = 6
            } else if (currentDayOfWeek == 2) {
                lastCheckedPosition = 0
            } else if (currentDayOfWeek == 3) {
                lastCheckedPosition = 1
            } else if (currentDayOfWeek == 4) {
                lastCheckedPosition = 2
            } else if (currentDayOfWeek == 5) {
                lastCheckedPosition = 3
            } else if (currentDayOfWeek == 6) {
                lastCheckedPosition = 4
            } else if (currentDayOfWeek == 7) {
                lastCheckedPosition = 5
            }
            var editor = prefUpdate?.edit()
            editor?.putInt("selected_date_pos", lastCheckedPosition)
            editor?.commit()
        }


        list?.get(lastCheckedPosition)?.isSelected = true

        val adapter = DatesAdapter(activity,list)
        binding.rv.adapter = adapter
        binding.swipeRefreshLayout.setOnRefreshListener(this);


        hitListingAPI(lastCheckedPosition)

        binding.swipeRefreshLayout.post(object:Runnable {
            override fun run() {
                binding.swipeRefreshLayout.setRefreshing(false)
               // onRefresh();
            }
        });

        adapter.setOnItemClickListener(object : BaseRecyclerAdaper.OnListClickListener {
            override fun onItemClick(generalViewHolder: GeneralViewHolder?, position: Int) {
                list?.get(lastCheckedPosition)?.isSelected = false
                list?.get(position)?.isSelected = true
                lastCheckedPosition = position
                adapter.notifyDataSetChanged()
                hitListingAPI(position)

                var editor = prefUpdate?.edit()
                editor?.putInt("selected_date_pos", lastCheckedPosition)
                editor?.commit()
            }

            override fun onItemLongClick(position: Int): Boolean {
                return false
            }
        })

    }

    private fun hitListingAPI(position: Int)
    {
        if(binding.loading != null)
        {
            binding.loading.visibility = View.VISIBLE
        }

        binding.swipeRefreshLayout.setRefreshing(true);
        binding.swipeRefreshLayout.visibility= View.GONE
        binding.rv1.visibility = View.GONE
        binding.error.visibility = View.INVISIBLE
        Util.selectedDate = list!![position].selectedDate

        onRefresh();
       // RefreceAPIEvery1Min();

    }


    override fun onRefresh()
    {

        if(Util.isNetworkAvailable(activity))
        {
            var arrUpdateToLive = db?.getUpdateNeededForLive("update")
            if(arrUpdateToLive != null && arrUpdateToLive.size > 0)
            {
                updateLocalDBtoLive(arrUpdateToLive)
            }else
            {
                APIMobil.getListing(Util.selectedDate, this)//2018/06/12
            }

        }else
        {
            var arrJobsLocalData = db?.getJobsByDate(Util.selectedDate)
            if(arrJobsLocalData != null && arrJobsLocalData.size > 0)
            {
                isDataSuccess(arrJobsLocalData);
            }else
            {
                binding.swipeRefreshLayout.setRefreshing(false);
                isDataFail();
            }

            Log.e("HomeFragment=> "," Internet not available.")
        }

    }

    override fun onListingReceived(plumberJobs: MutableList<PlumberJobs>?)
    {
        if (plumberJobs != null && plumberJobs.size > 0)
        {

            var arrJobsLocal = db?.getJobsByDate(Util.selectedDate)

            if(arrJobsLocal != null && arrJobsLocal.size > 0)
            {
                for (i in 0 until arrJobsLocal.size)
                {
                    db?.deleteJob(arrJobsLocal.get(i));
                }
            }


            for (i in 0 until plumberJobs.size)
            {

                var pdfname="";
                var pdfURL="";
                try
                {
                    if(! plumberJobs.get(i).asBeforeDocList.get(0).name.equals("") && plumberJobs.get(i).asBeforeDocList.get(0).name!=null)
                    {
                        pdfname= plumberJobs.get(i).asBeforeDocList.get(0).name;
                    }

                    if(! plumberJobs.get(i).asBeforeDocList.get(0).url.equals("") && plumberJobs.get(i).asBeforeDocList.get(0).url !=null)
                    {
                        pdfURL= plumberJobs.get(i).asBeforeDocList.get(0).url;
                        DownloadPDFTask(activity, pdfURL)
                    }
                }catch (e : Exception)
                {

                }

                var strStartDate= SLeekUI.formattedDateYYYYMMDD(plumberJobs.get(i).start_date)

                var contactNo=""
                if(plumberJobs.get(i).log_type.equals("meeting"))
                {
                    contactNo=plumberJobs.get(i).contact.phone;
                }else
                {
                    contactNo=plumberJobs.get(i).phone;
                }

                db?.addJobs(beanJobs( plumberJobs.get(i).id, plumberJobs.get(i).user_id, plumberJobs.get(i).type, plumberJobs.get(i).message, plumberJobs.get(i).log_type, plumberJobs.get(i).start_date,
                        plumberJobs.get(i).end_date, plumberJobs.get(i).event_type, plumberJobs.get(i).technician_id, plumberJobs.get(i).current_steps, plumberJobs.get(i).is_other_event_work,
                        plumberJobs.get(i).is_technician_work, plumberJobs.get(i).vitrage_name, plumberJobs.get(i).extra.schedule_title, plumberJobs.get(i).extra.lat, plumberJobs.get(i).extra.lng,
                        plumberJobs.get(i).extra.dossier_id, plumberJobs.get(i).extra.adresse_intervention,plumberJobs.get(i).contact.first_name, plumberJobs.get(i).contact.last_name, plumberJobs.get(i).contact.company,
                        plumberJobs.get(i).contact.email, contactNo, plumberJobs.get(i).contact.street_1, plumberJobs.get(i).extra.ville, plumberJobs.get(i).contact.state,
                        plumberJobs.get(i).contact.country, plumberJobs.get(i).extraData.immatriculation, plumberJobs.get(i).extraData.marque, plumberJobs.get(i).extraData.modele,
                        plumberJobs.get(i).verification.id_intervention, plumberJobs.get(i).verification.green_card, plumberJobs.get(i).verification.gray_card, plumberJobs.get(i).verification.another_document,
                        plumberJobs.get(i).verification.another_document_value, plumberJobs.get(i).verification.get_check, plumberJobs.get(i).verification.get_check_value, plumberJobs.get(i).verification.check_desc,
                        plumberJobs.get(i).verification.insurance_number, plumberJobs.get(i).verification.insurance_number_value, pdfname, pdfURL,
                        "" /*is_updatable*/, "" /*step1*/, "" /*step2*/, "" /*step3*/, "" /*step4*/, "" /*step5*/, "" /*km*/,"" /*month*/, "" /*year*/, "" /*comment*/, "" /*damge_image*/,
                        ""/*damge_image_arr*/, "" /*is_ras*/, ""/*is_date_requird*/,""/*is_signature_image*/, "" /*doc_image1*/, ""/*doc_image2*/,""/*doc_image3*/, "" /*doc_image4*/,""/*survey_date*/,
                        strStartDate,""/*last_step_comment*/,""/*last_step_image*/,plumberJobs.get(i).contact.titre,plumberJobs.get(i).extra.code_postal,plumberJobs.get(i).verification.assurance_desc,""/*mission_images*/,
                        "","","","","",""));
            }


            var arrJobsLocalData = db?.getJobsByDate(Util.selectedDate)
            if(arrJobsLocalData != null && arrJobsLocalData.size > 0)
            {
                isDataSuccess(arrJobsLocalData);
            }

        }else
        {
            var arrJobsLocalData = db?.getJobsByDate(Util.selectedDate)
            if(arrJobsLocalData != null && arrJobsLocalData.size > 0)
            {
                isDataSuccess(arrJobsLocalData);
            }else
            {
                isDataFail();
            }
        }

        if (progresDialog != null )
        {
            progresDialog?.dismiss()
        }

    }

    override fun onListingFailed(error: String?)
    {
        isDataFail();
        if (progresDialog != null )
        {
            progresDialog?.dismiss()
        }
    }

    private fun isDataSuccess(plumberJobs: List<beanJobs>?)
    {
        if(binding.loading != null)
        {
            binding.loading.visibility = View.INVISIBLE
        }

        try {
            binding.swipeRefreshLayout.setRefreshing(false);

            if (plumberJobs != null && plumberJobs.size > 0)
            {
                binding.swipeRefreshLayout.visibility= View.VISIBLE
                binding.error.visibility = View.GONE
                binding.rv1.visibility = View.GONE
                updateUI(plumberJobs)
            } else {

                binding.error.visibility = View.VISIBLE
                binding.swipeRefreshLayout.visibility= View.VISIBLE
                binding.rv1.visibility = View.GONE
                binding.error.setText(R.string.no_data)
            }
        }catch (e: Exception)
        {

        }

    }
    private fun isDataFail()
    {
        try {
            if(binding.loading != null)
            {
                binding.loading.visibility = View.INVISIBLE
            }

            binding.swipeRefreshLayout.setRefreshing(false);
            binding.swipeRefreshLayout.visibility= View.VISIBLE
            binding.rv1.visibility = View.GONE
            binding.error.visibility = View.VISIBLE
            binding.error.setText(R.string.no_data)

        }catch (e: Exception)
        {

        }
    }


    private fun updateUI(plumberJobs: List<beanJobs>)
    {
        val adapter = JobsAdapter(plumberJobs)

        binding.swipeRefreshLayout.visibility= View.VISIBLE
        binding.rv1.visibility = View.VISIBLE
        binding.rv1.adapter = adapter

        adapter.setOnItemClickListener(object : BaseRecyclerAdaper.OnListClickListener
        {
            override fun onItemClick(generalViewHolder: GeneralViewHolder?, position: Int)
            {

                val p = plumberJobs[position]
                if(p.log_type.equals("meeting"))//Intervention
                {

                    for (i in 0 until plumberJobs.size)
                    {
                        val logtype=plumberJobs.get(i).log_type

                        if(logtype.equals("meeting"))
                        {
                            val jobID=plumberJobs.get(i).id

                            val jobIDCurrent=p.id
                            if(jobIDCurrent.equals(jobID))
                            {

                            }else
                            {
                                val isWorking=plumberJobs.get(i).is_other_event_work
                                if(isWorking.equals("yes"))
                                {
                                    var editor = prefUpdate?.edit()
                                    editor?.putString("is_working", "yes")
                                    editor?.putString("jobId", ""+jobID)
                                    editor?.commit()
                                    break;
                                }else
                                {
                                    var editor = prefUpdate?.edit()
                                    editor?.putString("is_working", "no")
                                    editor?.putString("jobId", ""+jobID)
                                    editor?.commit()
                                }
                            }
                        }

                    }

                    val detail = Intent(getMainActivity(), JobDetailActivity::class.java)
                    JobDetailActivity.plumberJobs=p
                    //detail.putExtra("plumberJob", p)
                    startActivity(detail)

                }else if(p.log_type.equals("mission")) //Missions
                {
                    val detail = Intent(getMainActivity(), JobDetailActivityMission::class.java)
                    JobDetailActivityMission.plumberJobs=p;
                    //detail.putExtra("plumberJob", p)
                    startActivity(detail)
                }

            }

            override fun onItemLongClick(position: Int): Boolean {
                return false
            }
        })


        ///onJobsListener?.onListingReceived(plumberJobs)
    }

    companion object {

        // TODO: Rename and change types and number of parameters
        fun newInstance(): HomeFragment {
            val fragment = HomeFragment()

            Log.e("Home newInstance", "1")
            return fragment
        }


    }

    override fun onResume() {
        super.onResume()
        Log.e("onResumer", "1")
        if(Util.isAPIRefreshHomePage)
        {
            Util.isAPIRefreshHomePage=false;
            onRefresh();
        }
    }


    fun updateLocalDBtoLive(arrPlumberJobsUpdate:List<beanJobs>)
    {

//        for (i in 0 until arrPlumberJobsUpdate.size)
//        {

            objJobSingleModel=arrPlumberJobsUpdate.get(0)
            val typea = objJobSingleModel?.log_type.toString().trim()

            if(typea.equals("meeting"))
            {
                val step1 = objJobSingleModel?.step1.toString().trim()
                val step2 = objJobSingleModel?.step2.toString().trim()
                val step3 = objJobSingleModel?.step3.toString().trim()
                val step4 = objJobSingleModel?.step4.toString().trim()

                var startingSteps="1"
                var totalStepsComplited=""

                if(!step1.equals(""))
                {
                    startingSteps="1"
                }else if(!step2.equals(""))
                {
                    startingSteps="2"
                }else if(!step3.equals(""))
                {
                    startingSteps="3"
                }else if(!step4.equals(""))
                {
                    startingSteps="4"
                }

                if(!step1.equals(""))
                {
                    totalStepsComplited="1"
                }
                if(!step2.equals(""))
                {
                    totalStepsComplited="2"
                }

                if(!step3.equals(""))
                {
                    totalStepsComplited="3"
                }

                if(!step4.equals(""))
                {
                    totalStepsComplited="4"
                }

                progresDialog = ProgressDialog(activity)
                progresDialog?.setCancelable(false)
                progresDialog?.setMessage(resources.getString(R.string.loading))
                progresDialog?.setIndeterminate(true)
                progresDialog?.show()

                uploadIntervaionDocuments(startingSteps,totalStepsComplited);


            }else
            {
                val step1 = objJobSingleModel?.step1.toString().trim()
                val step2 = objJobSingleModel?.step2.toString().trim()

                var startingSteps="1"
                var totalStepsComplited=""

                if(!step1.equals(""))
                {
                    startingSteps="1"
                }else if(!step2.equals(""))
                {
                    startingSteps="2"
                }


                if(!step1.equals(""))
                {
                    totalStepsComplited="1"
                }
                if(!step2.equals(""))
                {
                    totalStepsComplited="2"
                }


                progresDialog = ProgressDialog(activity)
                progresDialog?.setCancelable(false)
                progresDialog?.setMessage(resources.getString(R.string.loading))
                progresDialog?.setIndeterminate(true)
                progresDialog?.show()

                uploadMissionDocuments(startingSteps,totalStepsComplited);


               // APIMobil.stepsApiMission(objJobSingleModel?.id, 1, this)
            }

        //}

    }


    private fun uploadIntervaionDocuments(startingSteps: String?,totalStepsComplited: String?)
    {

        val builder = MultipartBody.Builder()
        builder.setType(MultipartBody.FORM)

        if(totalStepsComplited.equals("1"))
        {
            builder.addFormDataPart("starting_step",startingSteps ?: "")
            builder.addFormDataPart("total_completed_step",totalStepsComplited ?: "")
            builder.addFormDataPart("step1_lat_long",objJobSingleModel?.step1 ?: "")
            builder.addFormDataPart("steps1_times",objJobSingleModel?.steps1_times ?: "")

            builder.addFormDataPart("id_customer_activities", objJobSingleModel?.id ?: "")
            builder.addFormDataPart("dossier_id", objJobSingleModel?.dossier_id ?: "")
            builder.addFormDataPart("technician_id", objJobSingleModel?.technician_id ?: "")
        }else if(totalStepsComplited.equals("2"))
        {
            builder.addFormDataPart("starting_step",startingSteps ?: "")
            builder.addFormDataPart("total_completed_step",totalStepsComplited ?: "")
            builder.addFormDataPart("step1_lat_long",objJobSingleModel?.step1 ?: "")
            builder.addFormDataPart("step2_lat_long",objJobSingleModel?.step2 ?: "")
            builder.addFormDataPart("steps1_times",objJobSingleModel?.steps1_times ?: "")
            builder.addFormDataPart("steps2_times",objJobSingleModel?.steps2_times ?: "")
            builder.addFormDataPart("id_customer_activities", objJobSingleModel?.id ?: "")
            builder.addFormDataPart("dossier_id", objJobSingleModel?.dossier_id ?: "")
            builder.addFormDataPart("technician_id", objJobSingleModel?.technician_id ?: "")

        }else if(totalStepsComplited.equals("3"))
        {
            builder.addFormDataPart("starting_step",startingSteps ?: "")
            builder.addFormDataPart("total_completed_step",totalStepsComplited ?: "")
            builder.addFormDataPart("step1_lat_long",objJobSingleModel?.step1 ?: "")
            builder.addFormDataPart("step2_lat_long",objJobSingleModel?.step2 ?: "")
            builder.addFormDataPart("step3_lat_long",objJobSingleModel?.step3 ?: "")
            builder.addFormDataPart("steps1_times",objJobSingleModel?.steps1_times ?: "")
            builder.addFormDataPart("steps2_times",objJobSingleModel?.steps2_times ?: "")
            builder.addFormDataPart("steps3_times",objJobSingleModel?.steps3_times ?: "")

            builder.addFormDataPart("id_customer_activities", objJobSingleModel?.id ?: "")
            builder.addFormDataPart("dossier_id", objJobSingleModel?.dossier_id ?: "")
            builder.addFormDataPart("technician_id", objJobSingleModel?.technician_id ?: "")
            builder.addFormDataPart("kilometre", objJobSingleModel?.km ?: "")
            builder.addFormDataPart("fuel", "")
            builder.addFormDataPart("ct_date", objJobSingleModel?.sarvay_date ?: "")
            builder.addFormDataPart("comment", objJobSingleModel?.comment ?: "")

            val fileDamgeImage = File(objJobSingleModel?.damge_image.toString())
            builder.addFormDataPart("repair_img", fileDamgeImage.getName(), RequestBody.create("multipart/form-data".toMediaTypeOrNull(), fileDamgeImage))

            val fileSignatureImage = File(objJobSingleModel?.is_signature_image.toString())
            builder.addFormDataPart("signature_img", fileSignatureImage.getName(), RequestBody.create(
                "multipart/form-data".toMediaTypeOrNull(), fileSignatureImage))


            //------------------------------

            var filePathRepair =  ArrayList<String>()
            if (objJobSingleModel?.damge_image_arr != null && !objJobSingleModel?.damge_image_arr.equals(""))
            {
                val strImageArray = objJobSingleModel?.getDamge_image_arr().toString().trim()
                var elephantList = Arrays.asList(strImageArray?.split((",")))
                val arrfilePath = elephantList.get(0)
                arrfilePath?.let {
                    for (i in 0 until it.size) {
                        val filePath = arrfilePath.get(i).toString()
                        filePathRepair.add(filePath)
                    }
                }

            }

            for (i in 0 until filePathRepair.size)
            {
                val file = File(filePathRepair.get(i))
                builder.addFormDataPart("car_damage_images[]", file.getName(), RequestBody.create("multipart/form-data".toMediaTypeOrNull(), file))
            }

            //------------------------------

            var isPamentReceived="0"

            //var filePathsDocImage = ArrayList<String>()

            if (! objJobSingleModel?.doc_image1.equals(""))
            {
                isPamentReceived="1"
                //filePathsDocImage.add(objJobSingleModel?.doc_image1.toString())
                val file = File(objJobSingleModel?.doc_image1.toString())
                val strEextension = Util.getFileExtension(file);
                val filename = "Green_Card_" + System.currentTimeMillis() + "." + strEextension
                builder.addFormDataPart("verification_images[]", filename, RequestBody.create("multipart/form-data".toMediaTypeOrNull(), file))
            }
            if (! objJobSingleModel?.doc_image2.equals(""))
            {
                isPamentReceived="1"
                //filePathsDocImage.add(objJobSingleModel?.doc_image2.toString())
                val file = File(objJobSingleModel?.doc_image2.toString())
                val strEextension = Util.getFileExtension(file);
                val filename = "Gray_Card_" + System.currentTimeMillis() + "." + strEextension
                builder.addFormDataPart("verification_images[]", filename, RequestBody.create("multipart/form-data".toMediaTypeOrNull(), file))
            }
            if (! objJobSingleModel?.doc_image3.equals(""))
            {
                isPamentReceived="1"
                //filePathsDocImage.add(objJobSingleModel?.doc_image3.toString())
                val file = File(objJobSingleModel?.doc_image3.toString())
                val strEextension = Util.getFileExtension(file);
                val filename = "Another_Document_" + System.currentTimeMillis() + "." + strEextension
                builder.addFormDataPart("verification_images[]", filename, RequestBody.create("multipart/form-data".toMediaTypeOrNull(), file))
            }
            if (! objJobSingleModel?.doc_image4.equals(""))
            {
                isPamentReceived="1"
                //filePathsDocImage.add(objJobSingleModel?.doc_image4.toString())
                val file = File(objJobSingleModel?.doc_image4.toString())
                val strEextension = Util.getFileExtension(file);
                val filename = "Payment_" + System.currentTimeMillis() + "." + strEextension
                builder.addFormDataPart("verification_images[]", filename, RequestBody.create("multipart/form-data".toMediaTypeOrNull(), file))
            }

//            for (i in 0 until filePathsDocImage.size)
//            {
//               val file = File(filePathsDocImage.get(i))
//               builder.addFormDataPart("verification_images[]", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file))
//            }

            builder.addFormDataPart("is_payment_received", isPamentReceived)

            //------------------------------

        }else if(totalStepsComplited.equals("4"))
        {
            builder.addFormDataPart("starting_step",startingSteps ?: "")
            builder.addFormDataPart("total_completed_step",totalStepsComplited ?: "")
            builder.addFormDataPart("step1_lat_long",objJobSingleModel?.step1 ?: "")
            builder.addFormDataPart("step2_lat_long",objJobSingleModel?.step2 ?: "")
            builder.addFormDataPart("step3_lat_long",objJobSingleModel?.step3 ?: "")
            builder.addFormDataPart("step4_lat_long",objJobSingleModel?.step4 ?: "")
            builder.addFormDataPart("last_step_comment", objJobSingleModel?.last_step_comment ?: "")
            builder.addFormDataPart("steps1_times",objJobSingleModel?.steps1_times ?: "")
            builder.addFormDataPart("steps2_times",objJobSingleModel?.steps2_times ?: "")
            builder.addFormDataPart("steps3_times",objJobSingleModel?.steps3_times ?: "")
            builder.addFormDataPart("steps4_times",objJobSingleModel?.steps4_times ?: "")
            builder.addFormDataPart("review",objJobSingleModel?.steps4_reviews ?: "")
            builder.addFormDataPart("rating",objJobSingleModel?.steps4_rate ?: "")

            builder.addFormDataPart("id_customer_activities", objJobSingleModel?.id ?: "")
            builder.addFormDataPart("dossier_id", objJobSingleModel?.dossier_id ?: "")
            builder.addFormDataPart("technician_id", objJobSingleModel?.technician_id ?: "")
            builder.addFormDataPart("kilometre", objJobSingleModel?.km ?: "")
            builder.addFormDataPart("fuel", "")
            builder.addFormDataPart("ct_date", objJobSingleModel?.sarvay_date ?: "")
            builder.addFormDataPart("comment", objJobSingleModel?.comment ?: "")
            val fileDamgeImage = File(objJobSingleModel?.damge_image.toString())
            builder.addFormDataPart("repair_img", fileDamgeImage.getName(), RequestBody.create("multipart/form-data".toMediaTypeOrNull(), fileDamgeImage))

            val fileSignatureImage = File(objJobSingleModel?.is_signature_image.toString())
            builder.addFormDataPart("signature_img", fileSignatureImage.getName(), RequestBody.create(
                "multipart/form-data".toMediaTypeOrNull(), fileSignatureImage))


            //------------------------------

            var filePathRepair =  ArrayList<String>()
            if (objJobSingleModel?.damge_image_arr != null && !objJobSingleModel?.damge_image_arr.equals(""))
            {
                val strImageArray = objJobSingleModel?.getDamge_image_arr().toString().trim()
                var elephantList = Arrays.asList(strImageArray?.split((",")))
                val arrfilePath = elephantList.get(0)
                arrfilePath?.let {
                    for (i in 0 until it.size) {
                        val filePath = arrfilePath.get(i).toString()
                        filePathRepair.add(filePath)
                    }
                }

            }

            for (i in 0 until filePathRepair.size)
            {
                val file = File(filePathRepair.get(i))
                builder.addFormDataPart("car_damage_images[]", file.getName(), RequestBody.create("multipart/form-data".toMediaTypeOrNull(), file))
            }

            //------------------------------

            var isPamentReceived="0"

//            var filePathsDocImage = ArrayList<String>()
//
//            if (! objJobSingleModel?.doc_image1.equals(""))
//            {
//                isPamentReceived="1"
//                filePathsDocImage.add(objJobSingleModel?.doc_image1.toString())
//            }
//            if (! objJobSingleModel?.doc_image2.equals(""))
//            {
//                isPamentReceived="1"
//                filePathsDocImage.add(objJobSingleModel?.doc_image2.toString())
//            }
//            if (! objJobSingleModel?.doc_image3.equals(""))
//            {
//                isPamentReceived="1"
//                filePathsDocImage.add(objJobSingleModel?.doc_image3.toString())
//            }
//            if (! objJobSingleModel?.doc_image4.equals(""))
//            {
//                isPamentReceived="1"
//                filePathsDocImage.add(objJobSingleModel?.doc_image4.toString())
//            }
//
//            for (i in 0 until filePathsDocImage.size)
//            {
//                val file = File(filePathsDocImage.get(i))
//                builder.addFormDataPart("verification_images[]", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file))
//            }

            if (! objJobSingleModel?.doc_image1.equals(""))
            {
                isPamentReceived="1"
                //filePathsDocImage.add(objJobSingleModel?.doc_image1.toString())
                val file = File(objJobSingleModel?.doc_image1.toString())
                val strEextension = Util.getFileExtension(file);
                val filename = "Green_Card_" + System.currentTimeMillis() + "." + strEextension
                builder.addFormDataPart("verification_images[]", filename, RequestBody.create("multipart/form-data".toMediaTypeOrNull(), file))
            }
            if (! objJobSingleModel?.doc_image2.equals(""))
            {
                isPamentReceived="1"
                //filePathsDocImage.add(objJobSingleModel?.doc_image2.toString())
                val file = File(objJobSingleModel?.doc_image2.toString())
                val strEextension = Util.getFileExtension(file);
                val filename = "Gray_Card_" + System.currentTimeMillis() + "." + strEextension
                builder.addFormDataPart("verification_images[]", filename, RequestBody.create("multipart/form-data".toMediaTypeOrNull(), file))
            }
            if (! objJobSingleModel?.doc_image3.equals(""))
            {
                isPamentReceived="1"
                //filePathsDocImage.add(objJobSingleModel?.doc_image3.toString())
                val file = File(objJobSingleModel?.doc_image3.toString())
                val strEextension = Util.getFileExtension(file);
                val filename = "Another_Document_" + System.currentTimeMillis() + "." + strEextension
                builder.addFormDataPart("verification_images[]", filename, RequestBody.create("multipart/form-data".toMediaTypeOrNull(), file))
            }
            if (! objJobSingleModel?.doc_image4.equals(""))
            {
                isPamentReceived="1"
                //filePathsDocImage.add(objJobSingleModel?.doc_image4.toString())
                val file = File(objJobSingleModel?.doc_image4.toString())
                val strEextension = Util.getFileExtension(file);
                val filename = "Payment_" + System.currentTimeMillis() + "." + strEextension
                builder.addFormDataPart("verification_images[]", filename, RequestBody.create("multipart/form-data".toMediaTypeOrNull(), file))
            }


            builder.addFormDataPart("is_payment_received", isPamentReceived)



            //------------------------------

            var lastStepImageRepair =  ArrayList<String>()
            if (objJobSingleModel?.last_step_image != null && !objJobSingleModel?.last_step_image.equals(""))
            {
                val strImageArray = objJobSingleModel?.last_step_image.toString().trim()
                var elephantList = Arrays.asList(strImageArray?.split((",")))
                val arrfilePath = elephantList.get(0)
                arrfilePath?.let {
                    for (i in 0 until it.size) {
                        val filePath = arrfilePath.get(i).toString()
                        lastStepImageRepair.add(filePath)
                    }
                }

            }

            for (i in 0 until lastStepImageRepair.size)
            {
                val file = File(lastStepImageRepair.get(i))
                builder.addFormDataPart("last_step_img[]", file.getName(), RequestBody.create("multipart/form-data".toMediaTypeOrNull(), file))
            }

            //------------------------------


            //val file = File(objJobSingleModel?.last_step_image.toString())
            //builder.addFormDataPart("last_step_img", file.name, RequestBody.create(MediaType.parse("multipart/form-data"), file))

        }

        val requestBody = builder.build()
        APIMobil.updateIntervationLocalDatabase(requestBody, this)

    }


    override fun OnDocumentUploadSuccess(step: String?)
    {
        Log.e("HomeFragment","OnDocumentUploadSuccess")
        db?.deleteJob(objJobSingleModel)

        val arrplumberJobsSession = db?.getSessionJobsByJOBId(objJobSingleModel?.id)
        if(arrplumberJobsSession != null && arrplumberJobsSession.size > 0)
        {
            db?.deleteJobSession(arrplumberJobsSession?.get(0))
        }


        if (progresDialog != null )
        {
            progresDialog?.dismiss()
        }

        var arrUpdateToLive = db?.getUpdateNeededForLive("update")
        if(arrUpdateToLive != null && arrUpdateToLive.size > 0)
        {
            updateLocalDBtoLive(arrUpdateToLive)
        }else
        {
            var arrJobsLocal = db?.getAllJobs()

            if(arrJobsLocal != null && arrJobsLocal.size > 0)
            {
                for (i in 0 until arrJobsLocal.size)
                {
                    db?.deleteJob(arrJobsLocal.get(i));
                }
            }

            APIMobil.getListing(Util.selectedDate, this)//2018/06/12
        }



    }

    override fun OnDocumentUploadFail(step: String?, error: String?)
    {
        Log.e("HomeFragment","OnDocumentUploadFail")
        if (progresDialog != null )
        {
            progresDialog?.dismiss()
        }
    }



    //--------------------------- upload mission .-----------------------------


    private fun uploadMissionDocuments(startingSteps: String?,totalStepsComplited: String?)
    {

        val builder = MultipartBody.Builder()
        builder.setType(MultipartBody.FORM)

        if(totalStepsComplited.equals("1"))
        {
            builder.addFormDataPart("starting_step",startingSteps ?: "")
            builder.addFormDataPart("total_completed_step",totalStepsComplited ?: "")
            builder.addFormDataPart("step1_lat_long",objJobSingleModel?.step1 ?: "")
            builder.addFormDataPart("steps1_times",objJobSingleModel?.steps1_times ?: "")
            builder.addFormDataPart("appointment_id", objJobSingleModel?.id ?: "")
            builder.addFormDataPart("technician_id", objJobSingleModel?.technician_id ?: "")
        }else if(totalStepsComplited.equals("2"))
        {
            builder.addFormDataPart("starting_step",startingSteps ?: "")
            builder.addFormDataPart("total_completed_step",totalStepsComplited ?: "")
            builder.addFormDataPart("step1_lat_long",objJobSingleModel?.step1 ?: "")
            builder.addFormDataPart("step2_lat_long",objJobSingleModel?.step2 ?: "")
            builder.addFormDataPart("steps1_times",objJobSingleModel?.steps1_times ?: "")
            builder.addFormDataPart("steps2_times",objJobSingleModel?.steps2_times ?: "")
            builder.addFormDataPart("appointment_id", objJobSingleModel?.id ?: "")
            builder.addFormDataPart("technician_id", objJobSingleModel?.technician_id ?: "")

            //------------------------------

            var fileMissionImage =  ArrayList<String>()
            if (objJobSingleModel?.mission_images != null && !objJobSingleModel?.mission_images.equals(""))
            {
                val strImageArray = objJobSingleModel?.mission_images.toString().trim()
                var elephantList = Arrays.asList(strImageArray?.split((",")))
                val arrfilePath = elephantList.get(0)
                arrfilePath?.let {
                    for (i in 0 until it.size) {
                        val filePath = arrfilePath.get(i).toString()
                        fileMissionImage.add(filePath)
                    }
                }

            }

            for (i in 0 until fileMissionImage.size)
            {
                val file = File(fileMissionImage.get(i))
                builder.addFormDataPart("mission_images[]", file.getName(), RequestBody.create("multipart/form-data".toMediaTypeOrNull(), file))
            }

        }

        val requestBody = builder.build()
        APIMobil.updateMissionLocalDatabase(requestBody, this)

    }


    override fun OnMissionDocumentUploadSuccess(step: String?)
    {
        Log.e("HomeFragment","OnMissionDocumentUploadSuccess")
        db?.deleteJob(objJobSingleModel)

        val arrplumberJobsSession = db?.getSessionJobsByJOBId(objJobSingleModel?.id)
        if(arrplumberJobsSession != null && arrplumberJobsSession.size > 0)
        {
            db?.deleteJobSession(arrplumberJobsSession?.get(0))
        }


        if (progresDialog != null )
        {
            progresDialog?.dismiss()
        }

        var arrUpdateToLive = db?.getUpdateNeededForLive("update")
        if(arrUpdateToLive != null && arrUpdateToLive.size > 0)
        {
            updateLocalDBtoLive(arrUpdateToLive)
        }else
        {
            var arrJobsLocal = db?.getAllJobs()

            if(arrJobsLocal != null && arrJobsLocal.size > 0)
            {
                for (i in 0 until arrJobsLocal.size)
                {
                    db?.deleteJob(arrJobsLocal.get(i));
                }
            }

            APIMobil.getListing(Util.selectedDate, this)//2018/06/12
        }



    }

    override fun OnMissionDocumentUploadFail(step: String?, error: String?)
    {
        Log.e("HomeFragment","OnMissionDocumentUploadFail")
        if (progresDialog != null )
        {
            progresDialog?.dismiss()
        }
    }















    override fun OnMissionStepCompleted(stepNo: Int)
    {
        Log.e("HomeFragment","OnMissionStepCompleted")

        db?.deleteJob(objJobSingleModel)
        val arrplumberJobsSession = db?.getSessionJobsByJOBId(objJobSingleModel?.id)
        if(arrplumberJobsSession != null && arrplumberJobsSession.size > 0)
        {
            db?.deleteJobSession(arrplumberJobsSession?.get(0))
        }

        if (progresDialog != null )
        {
            progresDialog?.dismiss()
        }

        var arrUpdateToLive = db?.getUpdateNeededForLive("update")
        if(arrUpdateToLive != null && arrUpdateToLive.size > 0)
        {
            updateLocalDBtoLive(arrUpdateToLive)
        }else
        {
            var arrJobsLocal = db?.getAllJobs()

            if(arrJobsLocal != null && arrJobsLocal.size > 0)
            {
                for (i in 0 until arrJobsLocal.size)
                {
                    db?.deleteJob(arrJobsLocal.get(i));
                }

            }

            APIMobil.getListing(Util.selectedDate, this)//2018/06/12
        }



    }

    override fun OnMissionStepFailed(step: Int, error: String)
    {
        Log.e("HomeFragment","OnMissionStepFailed")
        if (progresDialog != null )
        {
            progresDialog?.dismiss()
        }

    }

}
