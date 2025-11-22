package com.mobin.mobil.leaderparebrise.subcontrollers


import android.app.AlertDialog
import android.content.DialogInterface
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.leaderparebrise.R
import com.leaderparebrise.databinding.AdapterStepsBinding
import com.mobin.mobil.leaderparebrise.controllers.JobDetailActivity
import com.mobin.mobil.leaderparebrise.controllers.JobDetailActivityMission


/**
 * A simple [Fragment] subclass.
 * Use the [Step2MissionFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class Step2MissionFragment : BaseFragment() {

    private var _binding: AdapterStepsBinding? = null
    private val binding get() = _binding!!

    override fun update(data: Bundle) {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        _binding = AdapterStepsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        binding.name.setText(R.string.step2Mission)
        //name.setBackgroundColor(resources.getColor(R.color.red))

        binding.help.visibility = View.GONE
        binding.no.text = "2"

        val step1 = Integer.parseInt(JobDetailActivityMission.plumberJobs.getCurrent_steps())//current_steps=1
        if (step1 > 1)
        {
            binding.root.getChildAt(1).setEnabled(false);
        }

        binding.help.setOnClickListener {
            val data = Bundle()
            data.putInt("step", 2)
            BaseFragment.faq?.update(data)
            getJobDetailMissionActivity().onBackPressed()
        }
        binding.root.getChildAt(1).setOnClickListener(object : View.OnClickListener {

            override fun onClick(p0: View?)
            {
                if(JobDetailActivityMission.isbuttonClickable == true)
                {
                    val alertDialogBuilder = AlertDialog.Builder(activity)
                    alertDialogBuilder.setTitle(getResources().getString(R.string.step2Mission))
                            .setMessage(resources.getString(R.string.Do_you_confirm_that_you_have_completed_this_mission))
                            .setCancelable(false)
                            .setPositiveButton("Ok", DialogInterface.OnClickListener
                            {
                                dialog1, id ->
                                val s = getString(R.string.step2Mission) + "..."
                                binding.name.text = s

                                getJobDetailMissionActivity().hitSteps2FinishApi(2)
                                p0!!.isEnabled = false
                            })
                            .setNegativeButton("Annuler", DialogInterface.OnClickListener
                            {
                                dialog1, id ->
                                dialog1.dismiss()
                            })

                    val alertDialog = alertDialogBuilder.create()
                    alertDialog.show()


                }else
                {
                    Log.d("hitStepsApi"," Selected date and Current date is not match.");
                }


            }
        })
    }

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
         * @return A new instance of fragment Step2Fragment.
         */
        // TODO: Rename and change types and number of parameters
        // TODO: Rename and change types and number of parameters
        fun newInstance(): Step2MissionFragment {
            val fragment = Step2MissionFragment()
//            val args = Bundle()
//            args.putString(ARG_PARAM1, step)
//            args.putInt(ARG_PARAM2, position);
            // fragment.arguments = args
            return fragment
        }
    }

}// Required empty public constructor
