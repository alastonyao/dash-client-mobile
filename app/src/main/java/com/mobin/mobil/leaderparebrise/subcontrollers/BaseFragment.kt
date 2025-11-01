package com.mobin.mobil.leaderparebrise.subcontrollers

import android.os.Bundle
import android.support.v4.app.Fragment
import com.mobin.mobil.leaderparebrise.controllers.JobDetailActivity
import com.mobin.mobil.leaderparebrise.controllers.JobDetailActivityMission
import com.mobin.mobil.leaderparebrise.controllers.MainActivity

/**
 * Created by macbook on 18/12/2017.
 */
abstract class BaseFragment : Fragment() {

    companion object {
        var faq: FAQFragment? = null
        var home: HomeFragment? = null
        var account: FragmentMenu? = null
        //var map: MapFragment? = null
        var map: MapFragment1? = null
    }


    protected fun getMainActivity(): MainActivity {
        return activity as MainActivity
    }

    protected fun getJobDetailActivity(): JobDetailActivity {
        return activity as JobDetailActivity
    }

    protected fun getJobDetailMissionActivity(): JobDetailActivityMission{
        return activity as JobDetailActivityMission
    }
    abstract fun update(data: Bundle)
}