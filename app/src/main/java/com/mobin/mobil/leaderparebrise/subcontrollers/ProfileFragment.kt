package com.mobin.mobil.leaderparebrise.subcontrollers


import android.app.AlertDialog
import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.*
import com.leaderparebrise.R
import com.mobin.mobil.leaderparebrise.helpers.AppPersistence
import com.leaderparebrise.databinding.FragmentProfileBinding
import com.mobin.mobil.leaderparebrise.controllers.ChangePassword
import com.mobin.mobil.leaderparebrise.controllers.LoginActivity
import com.mobin.mobil.leaderparebrise.helpers.AppPersistence.logoutUser
import com.mobin.mobil.leaderparebrise.utils.Util


/**
 * A simple [Fragment] subclass.
 * Use the [ProfileFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class ProfileFragment : BaseFragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun update(data: Bundle) {

    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        // Inflate the layout for this fragment
//        val view = inflater.inflate(R.layout.fragment_profile, container, false)
//
//        val img_more = view.findViewById<ImageView>(R.id.img_more)
//        val tvChangePassword = view.findViewById<TextView>(R.id.tvChangePassword)
//        val tvCurrentLatLong = view.findViewById<TextView>(R.id.tvCurrentLatLong)

        binding.tvCurrentLatLong.setText("Current Latitude= "+Util.currentLatitude+"\nCurrent Longitude= "+Util.currentLongitude)

        binding.tvChangePassword.setOnClickListener {
            val intentLogin = Intent(getMainActivity(), ChangePassword::class.java)
            startActivity(intentLogin)
        }

        binding.imgMore.setOnClickListener {

//
//            val builder = AlertDialog.Builder(activity)
//            builder.setTitle(getResources().getString(R.string.app_name))
//            builder.setMessage(resources.getString(R.string.Are_you_sure_you_want_to_logout))
//            builder.setCancelable(false)
//            builder.setPositiveButton("Déconnexion"){dialog, which ->
//
//                logoutUser(activity)
//                val intentLogin = Intent(getMainActivity(), LoginActivity::class.java)
//                startActivity(intentLogin)
//                getMainActivity().finish()
//            }
//            builder.setNegativeButton(getResources().getString(R.string.cancel)){dialog,which ->
//                dialog.dismiss()
//            }
//
//            val dialog: AlertDialog = builder.create()
//            dialog.show()

            val alertDialogBuilder = AlertDialog.Builder(activity)
            alertDialogBuilder.setTitle(getResources().getString(R.string.app_name))
                .setMessage(resources.getString(R.string.Are_you_sure_you_want_to_logout))
                .setCancelable(false)
                .setPositiveButton("Déconnexion", DialogInterface.OnClickListener { dialog, id ->
                    logoutUser(activity)
                    val intentLogin = Intent(getMainActivity(), LoginActivity::class.java)
                    startActivity(intentLogin)
                    getMainActivity().finish()
                })
                .setNegativeButton(getResources().getString(R.string.cancel), DialogInterface.OnClickListener { dialog, id -> dialog.dismiss() })

            val alertDialog = alertDialogBuilder.create()
            alertDialog.show()
        }

        binding.edtFirstName.setText(AppPersistence.first_name)
        binding.edtLastName.setText(AppPersistence.last_name)
        //role.setText(AppPersistence.role)
        binding.email.setText(AppPersistence.email)
    }

    companion object {

        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment ProfileFragment.
         */
        // TODO: Rename and change types and number of parameters
        fun newInstance(): ProfileFragment {
            val fragment = ProfileFragment()
//            val args = Bundle()
//            args.putString(ARG_PARAM1, param1)
//            args.putString(ARG_PARAM2, param2)
//            fragment.arguments = args
            return fragment
        }
    }

}// Required empty public constructor
