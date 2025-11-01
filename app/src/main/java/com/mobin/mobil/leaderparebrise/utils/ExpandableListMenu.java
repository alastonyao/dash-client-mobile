package com.mobin.mobil.leaderparebrise.utils;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ExpandableListMenu
{
    public static HashMap<String, List<String>> getData() {
        HashMap<String, List<String>> expandableListDetail = new HashMap<String, List<String>>();

        List<String> arrMyAccount = new ArrayList<String>();
        List<String> arrMyMatches = new ArrayList<String>();
        List<String> arrMyProfiles = new ArrayList<String>();
//        arrMyProfiles.add("Edit Profile");
//        arrMyProfiles.add("Express Interest");
//        arrMyProfiles.add("Manage Photo");
//        arrMyProfiles.add("Manage Horoscope");

        List<String> arrMembership = new ArrayList<String>();
//        arrMembership.add("Current Membership Plan");
//        arrMembership.add("Upgrade Membership");

        List<String> arrProfileDetails = new ArrayList<String>();
//        arrProfileDetails.add("Shortlisted Profile");
//        arrProfileDetails.add("Blacklisted Profile");
//        arrProfileDetails.add("Profile Viewed By");
//        arrProfileDetails.add("Photo Password Request");
//        arrProfileDetails.add("I Visited Profiles");
//        arrProfileDetails.add("Mobile No Viewed By");

        List<String> arrSettings = new ArrayList<String>();
        List<String> arrContactUs = new ArrayList<String>();
        List<String> arrInstalledVersion= new ArrayList<String>();
        List<String> arrLogout = new ArrayList<String>();

        expandableListDetail.put("6Version installée", arrInstalledVersion);
        expandableListDetail.put("5Déconnexion", arrLogout);
        /*expandableListDetail.put("7Mes disponibilités", arrContactUs);*/
        /*expandableListDetail.put("6Mes options", arrSettings);*/
        expandableListDetail.put("4Commentaires", arrProfileDetails);
        expandableListDetail.put("3News & événements", arrMembership);
        expandableListDetail.put("2FAQ Générale", arrMyProfiles);
        /*expandableListDetail.put("2Passer en ligne", arrMyMatches);*/
        expandableListDetail.put("1Editer mon compte", arrMyAccount);


        return expandableListDetail;
    }
}