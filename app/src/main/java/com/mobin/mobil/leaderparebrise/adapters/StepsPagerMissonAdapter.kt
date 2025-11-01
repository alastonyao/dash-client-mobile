package com.mobin.mobil.leaderparebrise.adapters

import android.support.v4.app.Fragment
import android.support.v4.app.FragmentManager
import android.support.v4.app.FragmentPagerAdapter
import com.mobin.mobil.leaderparebrise.subcontrollers.*

/**
 * Created by macbook on 27/12/2017.
 */
class StepsPagerMissonAdapter(fm: FragmentManager?) : FragmentPagerAdapter(fm) {


    override fun getCount(): Int {
        return 3
    }

    override fun getItem(position: Int): Fragment {
        val fragment: BaseFragment
        when (position) {
            1 -> fragment = Step2MissionFragment.newInstance()
            2 -> fragment = Step3MissionFragment.newInstance()
//            3 -> fragment = Step4Fragment.newInstance()
//            4 -> fragment = Step5Fragment.newInstance()

            else -> fragment = Step1MissionFragment.newInstance()
        }
        return fragment
    }

}