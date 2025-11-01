package com.mobin.mobil.leaderparebrise.location

import android.Manifest
import android.app.Service
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.support.v4.app.ActivityCompat
import android.util.Log
import com.google.android.gms.common.ConnectionResult
import com.google.android.gms.common.api.GoogleApiClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.mobin.mobil.leaderparebrise.api.APIMobil
import com.mobin.mobil.leaderparebrise.controllers.BaseActivity
import com.mobin.mobil.leaderparebrise.model.User
import java.util.*
import com.google.android.gms.location.LocationRequest
import com.mobin.mobil.leaderparebrise.utils.Util


class LocationFetcher : Service(), GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener
{

    override fun onConnectionFailed(p0: ConnectionResult)
    {
        //TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
       // Log.d("LatLong Error",""+p0);
    }

    override fun onConnected(p0: Bundle?) {
        startLocationUpdate()

        /*try {
            mLastLocation = LocationServices.FusedLocationApi.getLastLocation(
                    mGoogleApiClient)
            if (mLastLocation != null) {

                Log.d("LocationFetcher", mLastLocation!!.getLongitude().toString())
                Log.d("LocationFetcher", mLastLocation!!.getLatitude().toString())
            }
        } catch (e: SecurityException) {

        }*/

    }

    private fun startLocationUpdate() {

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED) {

            LocationServices.getFusedLocationProviderClient(this).requestLocationUpdates(getLocationRequest(), locationCallback, null)
        }
    }

    private fun stopLocationUpdate() {
        LocationServices.getFusedLocationProviderClient(this).removeLocationUpdates(locationCallback)
    }


    override fun onConnectionSuspended(p0: Int) {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun onBind(intent: Intent): IBinder? {
        return null
    }

    fun getLocationRequest(): LocationRequest {
        Log.d("BaseActivity", "getLocationRequest")
        val locationRequest = LocationRequest()
        //locationRequest.setInterval(300000); //5 minutes
        locationRequest.setInterval(10000) //10 seconds
        //locationRequest.setFastestInterval(300000); //5 minutes
        locationRequest.setFastestInterval(10000) //10 seconds
        locationRequest.setPriority(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)
        locationRequest.setSmallestDisplacement(0.1f) //1/10 meter
        return locationRequest
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        BaseActivity.buildGoogleApiClient(this, this, this).connect()

        return START_STICKY
    }

    private fun sendLocation(location: LocationResult?) {
        val cal = Calendar.getInstance() //Create Calendar-Object
        cal.time = Date()               //Set the Calendar to now
        val hour = cal.get(Calendar.HOUR_OF_DAY) //Get the hour from the calendar

        val lat = location?.lastLocation?.latitude
        val lng = location?.lastLocation?.longitude

        User.lat = lat!!
        User.lng = lng!!

        Util.currentLatitude = User.lat
        Util.currentLongitude = User.lng


        if (hour < 21 && hour >= 7)
        {
            Log.d("LocationFetcher","Call Location API.")

            val delay: Long = 120000 // 2 min set on 28-06-2018 by oraly
//            val lat = location?.lastLocation?.latitude
//            val lng = location?.lastLocation?.longitude
//
//            User.lat = lat!!
//            User.lng = lng!!
//
//            if(User.lat == 0.0)
//            {
//                Util.currentLatitude = User.lat
//                Util.currentLongitude = User.lng
//            }

            APIMobil.sendLocation(location.lastLocation!!.latitude, location.lastLocation.longitude)
            Handler().postDelayed({
                startLocationUpdate()
            }, delay)

        }else
        {
            Log.d("LocationFetcher","Location API can't update between 9pm - 7am.")
        }

    }

    //   private var location: LocationResult? = null
    private val locationCallback = object : LocationCallback() {

        override fun onLocationResult(locationResult: LocationResult?)
        {
            //  location = locationResult
            sendLocation(locationResult)
        }
    }

    override fun onDestroy() {
        stopLocationUpdate()
    }



}
