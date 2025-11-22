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
 * Use the [Step1MissionFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class Step1MissionFragment : BaseFragment() {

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

        binding.name.setText(R.string.step1Mission)
        binding.help.visibility = View.INVISIBLE
        binding.no.text = "1"

        val step1 = Integer.parseInt(JobDetailActivityMission.plumberJobs.getCurrent_steps()) //current_steps=0
        if (step1 > 0)
        {
            binding.root.getChildAt(1).setEnabled(false);
        }

        binding.root.getChildAt(1).setOnClickListener(object : View.OnClickListener {
            override fun onClick(p0: View?)
            {
                try {
                    if(JobDetailActivityMission.isbuttonClickable == true)
                    {
                        val alertDialogBuilder = AlertDialog.Builder(activity)
                        alertDialogBuilder.setTitle(getResources().getString(R.string.step1Mission))
                                .setMessage(resources.getString(R.string.Confirm_you_start_the_mission))
                                .setCancelable(false)
                                .setPositiveButton("Ok", DialogInterface.OnClickListener
                                {
                                    dialog1, id ->
                                    val s = getString(R.string.step1Mission) + "..."
                                    binding.name.text = s

                                    getJobDetailMissionActivity().hitStepsApi(1)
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
                }catch (e : Exception)
                {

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
         * @return A new instance of fragment Step1Fragment.
         */
        // TODO: Rename and change types and number of parameters
        fun newInstance(): Step1MissionFragment {
            val fragment = Step1MissionFragment()
            // val args = Bundle()
            //  args.putString(ARG_PARAM1, step)
            //    args.putInt(ARG_PARAM2, position);
            //  fragment.arguments = args
            return fragment
        }
    }

}// Required empty public constructor
