package com.example.onlineshoppingfb.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.onlineshoppingfb.model.BrandModel
import com.example.onlineshoppingfb.model.SliderModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class MainViewModel : ViewModel() {

    private val firebaseDatabase = FirebaseDatabase.getInstance()

    private val _banners = MutableLiveData<List<SliderModel>>()
    private val _brand = MutableLiveData<MutableList<BrandModel>>()
    val banners: LiveData<List<SliderModel>> = _banners
    val brand: LiveData<MutableList<BrandModel>> = _brand

    fun loadBanners() {
        val ref = firebaseDatabase.getReference("Banner")
        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val lists = mutableListOf<SliderModel>()
                for (childSnapshot in snapshot.children) {
                    val item = childSnapshot.getValue(SliderModel::class.java)
                    if (item != null) {
                        lists.add(item)
                    }
                }
                _banners.value = lists
            }

            override fun onCancelled(error: DatabaseError) {
                // handle error if needed
            }
        })
    }

    fun loadBrand() {
        val ref = firebaseDatabase.getReference("Category")
        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val lists = mutableListOf<BrandModel>()
                for (childSnapshot in snapshot.children) {
                    val item = childSnapshot.getValue(BrandModel::class.java)
                    if (item != null) {
                        lists.add(item)
                    }
                }
                _brand.value = lists
            }

            override fun onCancelled(error: DatabaseError) {
                // handle error if needed
            }
        })
    }
}
