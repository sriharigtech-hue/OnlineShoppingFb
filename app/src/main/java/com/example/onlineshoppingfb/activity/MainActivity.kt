package com.example.onlineshoppingfb.activity

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.viewpager2.widget.CompositePageTransformer
import androidx.viewpager2.widget.MarginPageTransformer
import com.example.onlineshoppingfb.R
import com.example.onlineshoppingfb.adapter.BrandAdapter
import com.example.onlineshoppingfb.adapter.SliderAdapter
import com.example.onlineshoppingfb.databinding.ActivityMainBinding
import com.example.onlineshoppingfb.model.SliderModel
import com.example.onlineshoppingfb.viewModel.MainViewModel

class MainActivity : AppCompatActivity() {
    private val viewModels=MainViewModel()
    private lateinit var binding: ActivityMainBinding





    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initBanner()
        initBrand()


    }

    private fun initBanner() {
        binding.progressBarBanner.visibility=View.VISIBLE
        viewModels.banners.observe(this,Observer{ items->
            banners(items)
            binding.progressBarBanner.visibility=View.GONE


        })
        viewModels.loadBanners()

        }
    private fun banners(images:List<SliderModel>){
        binding.viewPagerSlide.adapter=SliderAdapter(images,binding.viewPagerSlide)
        binding.viewPagerSlide.clipToPadding=false
        binding.viewPagerSlide.clipChildren=false
        binding.viewPagerSlide.offscreenPageLimit=3
        binding.viewPagerSlide.getChildAt(0).overScrollMode=View.OVER_SCROLL_NEVER

        val compositePageTransformer=CompositePageTransformer().apply {
            addTransformer(MarginPageTransformer(40))
        }
        binding.viewPagerSlide.setPageTransformer(compositePageTransformer)
        if (images.size>1){
            binding.dotsIndicator.visibility=View.VISIBLE
            binding.dotsIndicator.attachTo(binding.viewPagerSlide)


        }








    }
    private fun initBrand() {
        binding.progressBarBrand.visibility=View.VISIBLE
        viewModels.brand.observe(this,Observer{


            binding.viewBrand.layoutManager=LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL,false)
            binding.viewBrand.adapter=BrandAdapter(it)
            binding.progressBarBrand.visibility=View.GONE



        })
        viewModels.loadBrand()

    }
}