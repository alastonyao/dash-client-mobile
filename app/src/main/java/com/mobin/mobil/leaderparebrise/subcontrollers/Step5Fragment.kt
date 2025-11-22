package com.mobin.mobil.leaderparebrise.subcontrollers

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.leaderparebrise.R
import com.leaderparebrise.databinding.AdapterStepsBinding
import com.mobin.mobil.leaderparebrise.controllers.JobDetailActivity
import com.mobin.mobil.leaderparebrise.helpers.AppPersistence


/**
 * A simple [Fragment] subclass.
 * Use the [Step1Fragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class Step5Fragment : BaseFragment() {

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
        binding.name.setText(R.string.step5)
        binding.name.setBackgroundColor(resources.getColor(R.color.red))
        binding.help.visibility = View.GONE
        binding.no.text = "4"

//        view.setOnTouchListener { _, _ ->
//            view.isEnabled = false
//            val s = getString(R.string.step3) + "..."
//            name.text = s
//            getJobDetailActivity().hitStepsApi(3, null)
//            true
//        }
        binding.root.getChildAt(1).setOnClickListener(object : View.OnClickListener {

            override fun onClick(p0: View?)
            {
                if(JobDetailActivity.isbuttonClickable == true)
                {
                    getJobDetailActivity().openPackageUI(5)
//                    val alertDialogBuilder = AlertDialog.Builder(activity)
//                    alertDialogBuilder.setTitle(getResources().getString(R.string.app_name))
//                            .setMessage(resources.getString(R.string.Are_you_sure_you_want_to_validate_this_step))
//                            .setCancelable(false)
//                            .setPositiveButton("Ok", DialogInterface.OnClickListener
//                            {
//                                dialog1, id ->
//                                val s = getString(R.string.step5) + "..."
//                                name.text = s
//                                p0!!.isEnabled = false
//                                getJobDetailActivity().hitStepsApi(5)
//                            })
//                            .setNegativeButton("Annuler", DialogInterface.OnClickListener
//                            {
//                                dialog1, id ->
//                                dialog1.dismiss()
//                            })
//
//                    val alertDialog = alertDialogBuilder.create()
//                    alertDialog.show()


                }else
                {
                    Log.d("hitStepsApi"," Selected date and Current date is not match.");
                }

            }
        })
        binding.help.setOnClickListener {
            val data = Bundle()
            data.putInt("step", 5)
            BaseFragment.faq?.update(data)
            getJobDetailActivity().onBackPressed()
        }

        binding.root.getChildAt(1).isEnabled = disableFinalStep()


    }

    private fun disableFinalStep(): Boolean {
        if (AppPersistence.getInt(getJobDetailActivity(), JobDetailActivity.plumberJobs.id) == 5) {
            return false
        }
        return true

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
        fun newInstance(): Step5Fragment {
            val fragment = Step5Fragment()
            // val args = Bundle()
            //  args.putString(ARG_PARAM1, step)
            //    args.putInt(ARG_PARAM2, position);
            //  fragment.arguments = args
            return fragment
        }
    }

}// Required empty public constructor
