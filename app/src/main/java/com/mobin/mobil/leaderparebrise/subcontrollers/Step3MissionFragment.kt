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
 * Use the [Step3MissionFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class Step3MissionFragment : BaseFragment() {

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

        binding.name.setText(R.string.step3Mission)
        binding.name.setBackgroundColor(resources.getColor(R.color.red))

        binding.help.visibility = View.GONE
        binding.no.text = "2"

        binding.help.setOnClickListener {
            val data = Bundle()
            data.putInt("step", 3)
            BaseFragment.faq?.update(data)
            getJobDetailMissionActivity().onBackPressed()
        }
        binding.root.getChildAt(1).setOnClickListener(object : View.OnClickListener {

            override fun onClick(p0: View?)
            {
                if(JobDetailActivityMission.isbuttonClickable == true)
                {
                    getJobDetailMissionActivity().hitSteps3FinishApi(3)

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
        fun newInstance(): Step3MissionFragment {
            val fragment = Step3MissionFragment()
//            val args = Bundle()
//            args.putString(ARG_PARAM1, step)
//            args.putInt(ARG_PARAM2, position);
            // fragment.arguments = args
            return fragment
        }
    }

}// Required empty public constructor
