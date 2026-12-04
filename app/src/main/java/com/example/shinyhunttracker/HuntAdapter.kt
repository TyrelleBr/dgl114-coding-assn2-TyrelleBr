package com.example.shinyhunttracker

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.shinyhunttracker.databinding.ItemHuntBinding
import com.example.shinyhunttracker.data.HuntEntity
import com.example.shinyhunttracker.models.Hunt

class HuntAdapter(
    private var hunts: List<HuntEntity>,
    private val onHuntClick: (HuntEntity) -> Unit
) : RecyclerView.Adapter<HuntAdapter.HuntViewHolder>() {

    fun updateHunts(newHunts: List<HuntEntity>) {
        hunts = newHunts
        notifyDataSetChanged()
    }

    inner class HuntViewHolder(
        private val binding: ItemHuntBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(hunt: HuntEntity) {
            binding.pokemonName.text = hunt.pokemonName
            binding.pokemonGameName.text = hunt.pokemonGameName
            binding.numOfEncounters.text = "Encounters: ${hunt.numOfEncounters}"

            binding.root.setOnClickListener {
                onHuntClick(hunt)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): HuntViewHolder {
        val binding = ItemHuntBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return HuntViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: HuntViewHolder,
        position: Int
    ) {
        val hunt = hunts[position]
        holder.bind(hunt)
    }

    override fun getItemCount(): Int {
        return hunts.size
    }

}