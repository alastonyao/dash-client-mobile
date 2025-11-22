package com.mobin.mobil.leaderparebrise.adapters

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentStatePagerAdapter
import com.mobin.mobil.leaderparebrise.subcontrollers.*

/**
 * Created by macbook on 26/12/2017.
 */
class TabsAdapter(fm: FragmentManager) : FragmentStatePagerAdapter(fm) {

    override fun getItem(position: Int): Fragment {
        val baseFragment: BaseFragment
        when (position) {

            1 -> {
                baseFragment = MapFragment1.newInstance()
                BaseFragment.map = baseFragment
            }
            2 -> {
                baseFragment = FAQFragment.newInstance()
                BaseFragment.faq = baseFragment
            }
            3 -> {
                baseFragment = FragmentMenu.newInstance()
                BaseFragment.account = baseFragment
            }
            else -> {
                baseFragment = HomeFragment.newInstance()
                BaseFragment.home = baseFragment

            }
        }
        return baseFragment

    }

    override fun getCount(): Int {
        return 4
    }
}