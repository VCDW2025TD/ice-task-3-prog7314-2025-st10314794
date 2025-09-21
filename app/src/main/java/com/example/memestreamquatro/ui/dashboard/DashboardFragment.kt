package com.example.memestreamquatro.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.GridLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.memestreamquatro.R
import com.example.memestreamquatro.apiServices.GiphyApiService
import com.example.memestreamquatro.apiServices.GiphyRetrofitObject
import com.example.memestreamquatro.databinding.FragmentDashboardBinding
import com.example.memestreamquatro.db.AppDatabase
import com.example.memestreamquatro.db.data.Gif
import com.example.memestreamquatro.db.repository.MemeRepo
import com.example.memestreamquatro.utils.NetworkMonitor
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!
    private lateinit var monitor: NetworkMonitor

    private lateinit var viewModel: DashboardViewModel
    private var columnCount = 2

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val dashboardViewModel =
            ViewModelProvider(this).get(DashboardViewModel::class.java)

        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        val root: View = binding.root

//        val textView: TextView = binding.textDashboard
//        dashboardViewModel.text.observe(viewLifecycleOwner) {
//            textView.text = it
//        }


//        val recyclerView = view.findViewById<RecyclerView>(R.id.list)


        val recyclerView = binding.list

        recyclerView.layoutManager = when{
            columnCount <= 1 -> LinearLayoutManager(context)
            else -> GridLayoutManager(context, columnCount)
        }

        val memeDao = AppDatabase.getDatabase(requireContext()).memeDao()
        //retrofit instances
        val apiService = GiphyRetrofitObject.getInstance().create(GiphyApiService::class.java)
        val repo = MemeRepo(apiService, memeDao)

        monitor = NetworkMonitor(requireContext(), lifecycleScope)

//        lifecycleScope.launch {
//            val isOnline = monitor.status.collect { connected ->
//
//            }// simple helper
//            val repository = MemeRepo(apiService, memeDao)
//
////            // Add a small delay with progress spinner
////            binding.progressBar.visibility = View.VISIBLE
////            delay(500)
//
//            val memes = repository.getMemes( isOnline)
////            binding.progressBar.visibility = View.GONE
//
////            recyclerView.adapter = GifRecyclerViewAdapter(gifs)
//        }

        //v3hjdhsdj
        lifecycleScope.launch {
            monitor.status.collect { isOnline ->
                try {
                    val memes = repo.getMemes(isOnline)
                    recyclerView.adapter = MemeRecyclerViewAdapter(memes)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }


//         Launch coroutine to fetch data
//                CoroutineScope(Dispatchers.IO).launch {
//                    try {
//                        val api = GiphyRetrofitObject.getInstance().create(GiphyApiService::class.java)
//                        val response = api.getTrending()
//                        val gifs = response.data.map { Gif(it.title, it.id, it.images) }
//
//                        withContext(Dispatchers.Main) {
//                            recyclerView.adapter = GifRecyclerViewAdapter(gifs)
//                        }
//                    } catch (e: Exception) {
//                        e.printStackTrace()
//                    }
//                }
        return root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        monitor.start()

//        lifecycleScope.launch {
//            monitor.status.collect { isOnline ->
//                loadMemes(isOnline)
//            }
//        }
    }

    private fun loadMemes(isOnline: Boolean) {
        val recyclerView = binding.list
        val memeDao = AppDatabase.getDatabase(requireContext()).memeDao()
        val apiService = GiphyRetrofitObject.getInstance().create(GiphyApiService::class.java)
        val repository = MemeRepo(apiService, memeDao)

        lifecycleScope.launch {
            try {
                val memes = repository.getMemes(isOnline)
//                recyclerView.adapter = GifRecyclerViewAdapter(memes)
                recyclerView.adapter = MemeRecyclerViewAdapter(memes)

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        monitor.stop()
        _binding = null
    }


}