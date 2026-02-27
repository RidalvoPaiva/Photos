package br.edu.ifsp.scl.sdm.dummyproducts.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AdapterView
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import br.edu.ifsp.scl.sdm.dummyproducts.R
import br.edu.ifsp.scl.sdm.dummyproducts.api.RetrofitClient
import br.edu.ifsp.scl.sdm.dummyproducts.databinding.ActivityMainBinding
import br.edu.ifsp.scl.sdm.dummyproducts.model.Photo
import com.bumptech.glide.Glide
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private val amb: ActivityMainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    private var photoList: List<Photo> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(amb.root)

        setSupportActionBar(amb.mainTb.apply {
            title = getString(R.string.app_name)
        })

        loadPhotos()
    }

    private fun loadPhotos() {
        lifecycleScope.launch {
            try {
                photoList = RetrofitClient.photoService.getPhotos()

                val titles = photoList.map { it.title }
                val adapter = ArrayAdapter(
                    this@MainActivity,
                    android.R.layout.simple_spinner_item,
                    titles
                )
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                amb.productsSp.adapter = adapter

                amb.productsSp.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                    override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                        val photo = photoList[position]

                        val workingUrl = "https://picsum.photos/600/400?random=${photo.id}"
                        val workingThumbnail = "https://picsum.photos/150/150?random=${photo.albumId}"

                        Glide.with(this@MainActivity).load(workingUrl).into(amb.photoIv)
                        Glide.with(this@MainActivity).load(workingThumbnail).into(amb.thumbnailIv)
                    }

                    override fun onNothingSelected(parent: AdapterView<*>) {}
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}