package com.mobin.mobil.leaderparebrise.subcontrollers

import android.app.AlertDialog
import android.content.DialogInterface
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.leaderparebrise.R
import com.leaderparebrise.databinding.AdapterStepsBinding
import com.mobin.mobil.leaderparebrise.controllers.JobDetailActivity


/**
 * A simple [Fragment] subclass.
 * Use the [Step1Fragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class Step3Fragment : BaseFragment() {

    private var _binding: AdapterStepsBinding? = null
    private val binding get() = _binding!!

    override fun update(data: Bundle) {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    // TODO: Rename and change types of parameters


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        _binding = AdapterStepsBinding.inflate(inflater, container, false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.name.setText(R.string.step3)
        binding.help.visibility = View.GONE
        binding.no.text = "3"

        val step1 = Integer.parseInt(JobDetailActivity.plumberJobs.getCurrent_steps())//current_steps=2
        if (step1 > 2)
        {
            binding.root.getChildAt(1).setEnabled(false);
        }

        binding.help.setOnClickListener {
            val data = Bundle()
            data.putInt("step", 3)
            BaseFragment.faq?.update(data)
            getJobDetailActivity().onBackPressed()
        }
        binding.root.getChildAt(1).setOnClickListener(object : View.OnClickListener {

            override fun onClick(p0: View?)
            {

                if(JobDetailActivity.isbuttonClickable == true)
                {
                    var is_otherWorking= JobDetailActivity.prefUpdate.getString("is_working", "no")
                    var job_id= JobDetailActivity.prefUpdate.getString("jobId", "no")
                    var currrentJobId= JobDetailActivity.plumberJobs.id;

                    if (is_otherWorking.equals("no") || is_otherWorking.equals("") || is_otherWorking.equals(null))
                    {
                        val alertDialogBuilder = AlertDialog.Builder(activity)
                        alertDialogBuilder.setTitle(getResources().getString(R.string.step3))
                                .setMessage(resources.getString(R.string.Are_you_sure_you_want_to_validate_this_step))
                                .setCancelable(false)
                                .setPositiveButton("Ok", DialogInterface.OnClickListener
                                {
                                    dialog1, id ->
                                    val s = getString(R.string.step3) + "..."
                                    binding.name.text = s
                                    //p0!!.isEnabled = false
                                    getJobDetailActivity().openPackageUI(3)
                                })
                                .setNegativeButton("Annuler", DialogInterface.OnClickListener
                                {
                                    dialog1, id ->
                                    dialog1.dismiss()
                                })

                        val alertDialog = alertDialogBuilder.create()
                        alertDialog.show()
                    }
                    else
                    {
                        val errMsg: String = getString(R.string.intervention_cannot_be_started_because_one_intervention_is_already_started)
                        Toast.makeText(activity,errMsg,Toast.LENGTH_SHORT).show()

                        val alertDialogBuilder = AlertDialog.Builder(activity)
                        alertDialogBuilder.setTitle(getResources().getString(R.string.step3))
                                .setMessage(resources.getString(R.string.Are_you_sure_you_want_to_validate_this_step))
                                .setCancelable(false)
                                .setPositiveButton("Ok", DialogInterface.OnClickListener
                                {
                                    dialog1, id ->
                                    val s = getString(R.string.step3) + "..."
                                    binding.name.text = s
                                    //p0!!.isEnabled = false
                                    getJobDetailActivity().openPackageUI(3)
                                })
                                .setNegativeButton("Annuler", DialogInterface.OnClickListener
                                {
                                    dialog1, id ->
                                    dialog1.dismiss()
                                })

                        val alertDialog = alertDialogBuilder.create()
                        alertDialog.show()
                    }
                }
                else
                {
                    Log.d("hitStepsApi"," Selected date and Current date is not match.");
                }



//                val alertDialogBuilder = AlertDialog.Builder(activity)
//                alertDialogBuilder.setTitle(getResources().getString(R.string.app_name))
//                        //.setMessage("Are you sure you want to go with "+getResources().getString(R.string.step3)+"?")
//                        .setMessage(getResources().getString(R.string.Are_you_sure_you_want_to_validate_this_step))
//                        .setCancelable(false)
//                        .setPositiveButton("Yes", DialogInterface.OnClickListener { dialog, id ->
//                            getJobDetailActivity().openPackageUI(3)
//                            //p0!!.isEnabled = false
//                        })
//                        .setNegativeButton("No", DialogInterface.OnClickListener { dialog, id -> dialog.dismiss() })
//
//                val alertDialog = alertDialogBuilder.create()
//                alertDialog.show()
            }
        })


    }
//    private fun getJobDetailActivity(): JobDetailActivity {
//        return activity as JobDetailActivity
//    }

    companion object {
        // TODO: Rename parameter arguments, choose names that match
        // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
        private val ARG_PARAM1 = "param1"
        private val ARG_PARAM2 = "param2"

        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment Step1Fragment.
         */
        // TODO: Rename and change types and number of parameters
        fun newInstance(): Step3Fragment {
            val fragment = Step3Fragment()
            // val args = Bundle()
            //  args.putString(ARG_PARAM1, step)
            //    args.putInt(ARG_PARAM2, position);
            //  fragment.arguments = args
            return fragment
        }
    }

}// Required empty public constructor
