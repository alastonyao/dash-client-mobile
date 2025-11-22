package com.mobin.mobil.leaderparebrise.controllers

import android.Manifest
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.app.ActivityCompat
import androidx.core.view.WindowCompat
import com.google.android.material.tabs.TabLayout
import com.leaderparebrise.R
import com.leaderparebrise.databinding.ActivityMainBinding
import com.leaderparebrise.databinding.BottomBarBinding
import com.mobin.mobil.leaderparebrise.adapters.TabsAdapter
import com.mobin.mobil.leaderparebrise.helpers.ExceptionDealer
import com.mobin.mobil.leaderparebrise.location.LocationFetcher
import com.mobin.mobil.leaderparebrise.model.PlumberCalendar
import com.mobin.mobil.leaderparebrise.utils.Util


class MainActivity : BaseActivity(), View.OnClickListener {

    lateinit var binding: ActivityMainBinding
    lateinit var bottomBinding: BottomBarBinding
    lateinit var tabLayout: TabLayout
    lateinit var tab: TabLayout.Tab

    internal var tvCalender: TextView? = null
    internal var tvMap: TextView? = null
    internal var tvFAQ: TextView? = null
    internal var tvProfile: TextView? = null

    /*internal var llHome: LinearLayout? = null
    internal var llMap: LinearLayout? = null
    internal var llFAQ: LinearLayout? = null
    internal var llProfile: LinearLayout? = null*/

    //val menu_list = ArrayList<String>()

    internal var PERMISSION_ALL = 1
    internal var PERMISSIONS = arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.CALL_PHONE, Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.CAMERA, Manifest.permission.POST_NOTIFICATIONS)

    val userTabIconsHover = intArrayOf(R.drawable.calender_h, R.drawable.map_h, R.drawable.faq_h, R.drawable.profile_h)
    val userTabIcons = intArrayOf(R.drawable.calender_white, R.drawable.map_white, R.drawable.faq_white, R.drawable.profile_white)

    override fun onClick(p0: View?) {
        when (p0?.id) {
            bottomBinding.home.id -> {
                binding.pager.currentItem = 0
                bottomBinding.home.setImageResource(R.drawable.calender_hb)
                bottomBinding.map.setImageResource(R.drawable.map_white)
                bottomBinding.faq.setImageResource(R.drawable.faq_white)
                bottomBinding.profile.setImageResource(R.drawable.profile_white)
                tvCalender?.setTextColor(Color.parseColor("#4183D2"))
                tvMap?.setTextColor(Color.parseColor("#ffffff"))
                tvFAQ?.setTextColor(Color.parseColor("#ffffff"))
                tvProfile?.setTextColor(Color.parseColor("#ffffff"))
            }
            bottomBinding.faq.id -> {
                binding.pager.currentItem = 2
                bottomBinding.home.setImageResource(R.drawable.calender_white)
                bottomBinding.map.setImageResource(R.drawable.map_white)
                bottomBinding.faq.setImageResource(R.drawable.faqs_hb)
                bottomBinding.profile.setImageResource(R.drawable.profile_white)
                tvCalender?.setTextColor(Color.parseColor("#ffffff"))
                tvMap?.setTextColor(Color.parseColor("#ffffff"))
                tvFAQ?.setTextColor(Color.parseColor("#4183D2"))
                tvProfile?.setTextColor(Color.parseColor("#ffffff"))

            }
            bottomBinding.profile.id -> {
                binding.pager.currentItem = 3
                bottomBinding.home.setImageResource(R.drawable.calender_white)
                bottomBinding.map.setImageResource(R.drawable.map_white)
                bottomBinding.faq.setImageResource(R.drawable.faq_white)
                bottomBinding.profile.setImageResource(R.drawable.profile_hb)
                tvCalender?.setTextColor(Color.parseColor("#ffffff"))
                tvMap?.setTextColor(Color.parseColor("#ffffff"))
                tvFAQ?.setTextColor(Color.parseColor("#ffffff"))
                tvProfile?.setTextColor(Color.parseColor("#4183D2"))
            }
            bottomBinding.map.id -> {
                binding.pager.currentItem = 1
                bottomBinding.home.setImageResource(R.drawable.calender_white)
                bottomBinding.map.setImageResource(R.drawable.map_hb)
                bottomBinding.faq.setImageResource(R.drawable.faq_white)
                bottomBinding.profile.setImageResource(R.drawable.profile_white)
                tvCalender?.setTextColor(Color.parseColor("#ffffff"))
                tvMap?.setTextColor(Color.parseColor("#4183D2"))
                tvFAQ?.setTextColor(Color.parseColor("#ffffff"))
                tvProfile?.setTextColor(Color.parseColor("#ffffff"))
                //MapFragment1.newInstance();
            }
        }
    }

    override fun initViews() {

    }

    /*override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        if (requestCode == 3 && permissions.isNotEmpty() && grantResults.isNotEmpty()) {
            BaseFragment.map?.enableLocation()
            Log.d("MainActivity","call 1")
            //startService(Intent(this, LocationFetcher().javaClass))
            fetchLocation()
        }
    }*/

    private fun fetchLocation()
    {
        Log.d("MainActivity","call 2")
        if (BaseActivity.hasLocationPermission(this)) {
            startService(Intent(this, LocationFetcher().javaClass))
        }
    }

    var list: MutableList<PlumberCalendar> = ArrayList()
    override fun setEvents()
    {
        binding.pager.adapter = TabsAdapter(supportFragmentManager)
        //pager.offscreenPageLimit = 4
        binding.pager.setPagingEnabled(false) // view pager swipe disable (Custom View Pager)

        bottomBinding.home.setOnClickListener(this)
        bottomBinding.faq.setOnClickListener(this)
        bottomBinding.profile.setOnClickListener(this)
        bottomBinding.map.setOnClickListener(this)

        if (hasLocationPermission(this))
        {
            Log.d("MainActivity","call 3")
            fetchLocation()
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        Thread.setDefaultUncaughtExceptionHandler(ExceptionDealer())

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        bottomBinding = BottomBarBinding.bind(findViewById(R.id.bottomBarInclude))

        super.onCreate(savedInstanceState)

        Log.d("MainActivity","onCreate");
//        Fabric.with(this, Crashlytics())

        fetchLocation()

        tvCalender = findViewById<TextView>(R.id.tvCalender) as TextView
        tvMap = findViewById<TextView>(R.id.tvMap) as TextView
        tvFAQ = findViewById<TextView>(R.id.tvFAQ) as TextView
        tvProfile = findViewById<TextView>(R.id.tvProfile) as TextView
        Util.linToastView = findViewById<LinearLayout>(R.id.linToastView) as LinearLayout

        if (binding.pager.currentItem == 0) {
            bottomBinding.home.setImageResource(R.drawable.calender_hb)
            bottomBinding.map.setImageResource(R.drawable.map_white)
            bottomBinding.faq.setImageResource(R.drawable.faq_white)
            bottomBinding.profile.setImageResource(R.drawable.profile_white)
            tvCalender?.setTextColor(Color.parseColor("#4183D2"))
            tvMap?.setTextColor(Color.parseColor("#ffffff"))
            tvFAQ?.setTextColor(Color.parseColor("#ffffff"))
            tvProfile?.setTextColor(Color.parseColor("#ffffff"))
        }


        /*llHome = findViewById(R.id.llHome) as LinearLayout
        llMap = findViewById(R.id.llMap) as LinearLayout
        llFAQ = findViewById(R.id.llFAQ) as LinearLayout
        llProfile = findViewById(R.id.llProfile) as LinearLayout*/

        tabLayout = findViewById<View>(R.id.tabs) as TabLayout

        //menu_list = ArrayList<String>()
//        menu_list.add("Calender")
//        menu_list.add("Map")
//        menu_list.add("FAQ")
//        menu_list.add("Profile")

        setupUserTabIcons(tabLayout)
        setupUserTabIconsNew(tabLayout)


        tabLayout.addOnTabSelectedListener(
                object : TabLayout.ViewPagerOnTabSelectedListener(binding.pager) {
                    override fun onTabSelected(tab: TabLayout.Tab)
                    {
                        binding.pager.currentItem = tab.position

                       /* val editor = prefUpdate.edit()
                        editor.putInt(AppConstants.SELECTED_TAB_MAIN, tab.position)
                        editor.commit()*/

                        Log.i("Selected_tab_MainAc", tab.position.toString() + "")

                        if (tab.position == 0) {
                            tabLayout.getTabAt(0)?.setIcon(userTabIconsHover[0])
                            tabLayout.getTabAt(1)?.setIcon(userTabIcons[1])
                            tabLayout.getTabAt(2)?.setIcon(userTabIcons[2])
                            tabLayout.getTabAt(3)?.setIcon(userTabIcons[3])
                        } else if (tab.position == 1) {
                            tabLayout.getTabAt(0)?.setIcon(userTabIcons[0])
                            tabLayout.getTabAt(1)?.setIcon(userTabIconsHover[1])
                            tabLayout.getTabAt(2)?.setIcon(userTabIcons[2])
                            tabLayout.getTabAt(3)?.setIcon(userTabIcons[3])
                        } else if (tab.position == 2) {
                            tabLayout.getTabAt(0)?.setIcon(userTabIcons[0])
                            tabLayout.getTabAt(1)?.setIcon(userTabIcons[1])
                            tabLayout.getTabAt(2)?.setIcon(userTabIconsHover[2])
                            tabLayout.getTabAt(3)?.setIcon(userTabIcons[3])
                        } else if (tab.position == 3) {
                            tabLayout.getTabAt(0)?.setIcon(userTabIcons[0])
                            tabLayout.getTabAt(1)?.setIcon(userTabIcons[1])
                            tabLayout.getTabAt(2)?.setIcon(userTabIcons[2])
                            tabLayout.getTabAt(3)?.setIcon(userTabIconsHover[3])
                        }

                    }

                    override fun onTabUnselected(tab: TabLayout.Tab?) {
                        binding.pager.currentItem = tab!!.position//

                        if (tab.position == 0) {
                            tabLayout.getTabAt(0)?.setIcon(userTabIconsHover[0])
                            tabLayout.getTabAt(1)?.setIcon(userTabIcons[1])
                            tabLayout.getTabAt(2)?.setIcon(userTabIcons[2])
                            tabLayout.getTabAt(3)?.setIcon(userTabIcons[3])
                        } else if (tab.position == 1) {
                            tabLayout.getTabAt(0)?.setIcon(userTabIcons[0])
                            tabLayout.getTabAt(1)?.setIcon(userTabIconsHover[1])
                            tabLayout.getTabAt(2)?.setIcon(userTabIcons[2])
                            tabLayout.getTabAt(3)?.setIcon(userTabIcons[3])

                        } else if (tab.position == 2) {
                            tabLayout.getTabAt(0)?.setIcon(userTabIcons[0])
                            tabLayout.getTabAt(1)?.setIcon(userTabIcons[1])
                            tabLayout.getTabAt(2)?.setIcon(userTabIconsHover[2])
                            tabLayout.getTabAt(3)?.setIcon(userTabIcons[3])
                        } else if (tab.position == 3) {
                            tabLayout.getTabAt(0)?.setIcon(userTabIcons[0])
                            tabLayout.getTabAt(1)?.setIcon(userTabIcons[1])
                            tabLayout.getTabAt(2)?.setIcon(userTabIcons[2])
                            tabLayout.getTabAt(3)?.setIcon(userTabIconsHover[3])
                        }
                    }

                    override fun onTabReselected(tab: TabLayout.Tab?) {
                        binding.pager.currentItem = tab!!.position
                    }
                })

        if (!hasPermissions(this, *PERMISSIONS)) {
            ActivityCompat.requestPermissions(this, PERMISSIONS, PERMISSION_ALL)
        }
    }

    private fun setupUserTabIcons(tabLayout: TabLayout) {
        tabLayout.getTabAt(0)?.setIcon(userTabIcons[0])
        tabLayout.getTabAt(1)?.setIcon(userTabIcons[1])
        tabLayout.getTabAt(2)?.setIcon(userTabIcons[2])
        tabLayout.getTabAt(3)?.setIcon(userTabIcons[3])
    }

    private fun setupUserTabIconsNew(tabLayout: TabLayout) {
        tabLayout.getTabAt(0)?.setIcon(userTabIconsHover[0])
        tabLayout.getTabAt(1)?.setIcon(userTabIconsHover[1])
        tabLayout.getTabAt(2)?.setIcon(userTabIconsHover[2])
        tabLayout.getTabAt(3)?.setIcon(userTabIconsHover[3])
    }

    override fun onResume() {
        super.onResume()
        Log.d("MainActivity", "onResume");

        fetchLocation()
    }

    /*override fun onPause() {
        super.onPause()
        Log.d("MainActivity", "onPause");
    }*/


}
