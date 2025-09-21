package com.example.memestreamquatro.utils

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.invoke
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL

class NetworkMonitor(
    private val context: Context,
    private val scope: CoroutineScope
) {

    private val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

    //INTERNAL MUTABLE STATEW
    private val _status = MutableStateFlow(false)

    //expoxed readonlty statwflow
    val status: StateFlow<Boolean> = _status

    //network callback

    private val networkCallback = object : ConnectivityManager.NetworkCallback() {

        override fun onAvailable(network: Network) {
            super.onAvailable(network)
            //checking if interner actually works
            scope.launch {
                val working = hasWorkingInternetConnection()
                _status.value = working
            }
        }


        override fun onLost(network: Network){
            super.onLost(network)
            _status.value = false
        }

        override fun onCapabilitiesChanged(
            network: Network,
            networkCapabilities: NetworkCapabilities
        ) {
            super.onCapabilitiesChanged(network, networkCapabilities)
        }
    }


        fun start(){
            //immedaigtely setting intiial netowrk state
            scope.launch{
                _status.value = checkCurrentNetwork()
            }


            val request = NetworkRequest.Builder()
                .addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
                .addTransportType(NetworkCapabilities.TRANSPORT_WIFI)
                .addTransportType(NetworkCapabilities.TRANSPORT_CELLULAR)
                .build()

            connectivityManager.registerNetworkCallback(request, networkCallback)
        }

        fun stop(){
            connectivityManager.unregisterNetworkCallback(networkCallback)
        }


        private suspend fun checkCurrentNetwork(): Boolean = withContext(Dispatchers.IO) {
            val cm  = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
            val network = cm.activeNetwork ?: return@withContext false
            val caps = cm.getNetworkCapabilities(network) ?: return@withContext false
            val hasInternet = caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)

            if(!hasInternet) return@withContext false

            return@withContext hasWorkingInternetConnection()
        }


        private suspend fun hasWorkingInternetConnection(): Boolean = withContext(Dispatchers.IO){
            return@withContext try{
            val url = URL("https://clients3.google.com/generate_204")
            val urlc = (url.openConnection() as HttpURLConnection).apply {
                connectTimeout = 1500
                readTimeout = 1500
                requestMethod = "GET"
                setRequestProperty("User-Agent", "Android")
                setRequestProperty("Connection", "close")
            }
            urlc.connect()
            val ok = (urlc.responseCode == 204)
            urlc.disconnect()
            ok
        } catch(e: Exception){
            false
        }
        }
    }

