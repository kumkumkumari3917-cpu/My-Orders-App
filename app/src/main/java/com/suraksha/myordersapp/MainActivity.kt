package com.myordersapp

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: OrderAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerOrders)

        val orderList = listOf(
            OrderModel("Boat Rockerz 450", "1,499", "Mumbai", "Today, 10:15 AM"),
            OrderModel("Redmi Note 12 Pro", "24,999", "Delhi", "Yesterday, 04:30 PM"),
            OrderModel("Samsung Galaxy M34", "18,500", "Bangalore", "24 Oct, 11:20 AM"),
            OrderModel("Noise Pulse 2 Max", "2,199", "Hyderabad", "23 Oct, 09:00 AM"),
            OrderModel("Adidas Running Shoes", "3,250", "Pune", "22 Oct, 06:15 PM"),
            OrderModel("HP Laptop Bag", "999", "Chennai", "21 Oct, 01:45 PM"),
            OrderModel("Logitech Wireless Mouse", "749", "Kolkata", "20 Oct, 12:30 PM"),
            OrderModel("OnePlus Bullets Z2", "1,999", "Ahmedabad", "19 Oct, 08:10 AM"),
            OrderModel("Sony Bravia 43 inch", "42,000", "Jaipur", "18 Oct, 03:25 PM"),
            OrderModel("Whirlpool Refrigerator", "28,400", "Lucknow", "17 Oct, 10:00 AM")
        )

        adapter = OrderAdapter(orderList) { order ->
            Toast.makeText(this, "${order.itemName} clicked", Toast.LENGTH_SHORT).show()
        }
        
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        setupButtonClicks()
    }

    private fun setupButtonClicks() {
        val buttons = listOf(
            findViewById<Button>(R.id.btnFilter),
            findViewById<Button>(R.id.btnSort),
            findViewById<Button>(R.id.btnAllOrders),
            findViewById<Button>(R.id.btnCompleted),
            findViewById<Button>(R.id.btnCancelled),
            findViewById<Button>(R.id.btnBookAgain)
        )

        buttons.forEach { button ->
            button.setOnClickListener {
                Toast.makeText(this, "${button.text} clicked", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
