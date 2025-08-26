package com.example.onlineshoppingfb.activity

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.viewbinding.ViewBinding
import com.example.onlineshoppingfb.R
import com.example.onlineshoppingfb.adapter.CartAdapter
import com.example.onlineshoppingfb.databinding.ActivityCartBinding
import com.example.onlineshoppingfb.helper.ChangeNumberItemsListener
import com.example.onlineshoppingfb.helper.ManagmentCart

class CartActivity : BaseActivity() {
    private lateinit var binding: ActivityCartBinding
    private lateinit var managmentCart: ManagmentCart
    private  var tax:Double=0.0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)

        setContentView(binding.root)
        managmentCart = ManagmentCart(this)

        setVariables()

        initCartList()
        calculateCard()


    }
    private fun setVariables() {

        binding.backBtn.setOnClickListener {
            finish()

        }
    }
    private fun initCartList() {
        binding.viewCart.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        binding.viewCart.adapter = CartAdapter(managmentCart.getListCart(), this, object : ChangeNumberItemsListener {
            override fun onChanged() {
                calculateCard()
            }

        })
        with(binding){

            emptyTxt.visibility = if (managmentCart.getListCart().isEmpty()) View.VISIBLE else View.GONE
            scrollView2.visibility = if (managmentCart.getListCart().isEmpty()) View.GONE else View.VISIBLE
            calculateCard()
        }
    }
    private fun calculateCard() {
        val percentTax: Double = 0.02
        val delivery: Double = 10.0
        tax = Math.round(managmentCart.getTotalFee() * percentTax * 100.0) / 100.0
        val total = Math.round(managmentCart.getTotalFee()+tax+delivery ) * 100.0/ 100.0
        val itemTotal = Math.round(managmentCart.getTotalFee()*100.0)/100.0
        with(binding) {
            totalFeeTxt.text = "$$total"
            taxTxt.text = "$$tax"
            deliveryTxt.text = "$$delivery"
            totalTxt.text = "$$itemTotal"
        }


    }

}