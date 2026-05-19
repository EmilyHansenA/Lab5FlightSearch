package com.example.lab5flightsearch

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lab5flightsearch.adapter.AirportAdapter
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        title = "Flight Search"

        val editSearch =
            findViewById<EditText>(R.id.editSearch)

        val recyclerView =
            findViewById<RecyclerView>(R.id.recyclerView)

        val txtFavorites =
            findViewById<TextView>(R.id.txtFavorites)

        val airports = listOf(
            "SVO -> LED",
            "SVO -> AER",
            "LED -> KZN",
            "AER -> SVO"
        )

        var filteredAirports = airports

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        var adapter =
            AirportAdapter(filteredAirports) {

                txtFavorites.text =
                    FavoriteManager.favorites.joinToString("\n")
            }

        recyclerView.adapter = adapter

        editSearch.addTextChangedListener(
            object : TextWatcher {

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(
                    s: CharSequence?,
                    start: Int,
                    before: Int,
                    count: Int
                ) {

                    if (s.toString().isEmpty()) {

                        filteredAirports =
                            FavoriteManager.favorites

                    } else {

                        filteredAirports = airports.filter {

                            it.contains(
                                s.toString(),
                                ignoreCase = true
                            )
                        }
                    }

                    adapter =
                        AirportAdapter(filteredAirports) {

                            txtFavorites.text =
                                FavoriteManager.favorites.joinToString("\n")
                        }

                    recyclerView.adapter = adapter

                    txtFavorites.text =
                        FavoriteManager.favorites.joinToString("\n")
                }

                override fun afterTextChanged(
                    s: Editable?
                ) {
                }
            }
        )
    }
}