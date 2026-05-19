package com.example.lab5flightsearch.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.lab5flightsearch.R
import com.example.lab5flightsearch.FavoriteManager

class AirportAdapter(
    private val flights: List<String>,
    private val onFavoriteAdded: () -> Unit
) : RecyclerView.Adapter<AirportAdapter.AirportViewHolder>() {

    class AirportViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val code: TextView =
            itemView.findViewById(R.id.txtCode)

        val name: TextView =
            itemView.findViewById(R.id.txtName)

        val passengers: TextView =
            itemView.findViewById(R.id.txtPassengers)

        val favoriteButton: Button =
            itemView.findViewById(R.id.btnFavorite)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AirportViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_airport, parent, false)

        return AirportViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: AirportViewHolder,
        position: Int
    ) {

        val flight = flights[position]

        holder.code.text = flight

        holder.name.text =
            "Flight route"

        holder.passengers.text =
            "Available"
        if (
            FavoriteManager.favorites.contains(flight)
        ) {

            holder.favoriteButton.text =
                "Remove"

        } else {

            holder.favoriteButton.text =
                "Favorite"
        }

        holder.favoriteButton.setOnClickListener {

            if (
                FavoriteManager.favorites.contains(flight)
            ) {

                FavoriteManager.favorites.remove(flight)

                Toast.makeText(
                    holder.itemView.context,
                    "$flight removed",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                FavoriteManager.favorites.add(flight)

                Toast.makeText(
                    holder.itemView.context,
                    "$flight added",
                    Toast.LENGTH_SHORT
                ).show()
            }

            onFavoriteAdded()

            notifyItemChanged(position)
        }
    }

    override fun getItemCount(): Int {

        return flights.size
    }
}