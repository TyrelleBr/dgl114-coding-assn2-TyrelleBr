package com.example.shinyhunttracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.shinyhunttracker.databinding.FragmentHuntListBinding
import com.example.shinyhunttracker.models.Hunt
import android.content.Intent
import androidx.fragment.app.viewModels
import com.example.shinyhunttracker.data.HuntDatabase
import com.example.shinyhunttracker.data.HuntRepository
import com.example.shinyhunttracker.viewmodel.HuntViewModel
import com.example.shinyhunttracker.viewmodel.HuntViewModelFactory

class HuntListFragment : Fragment() {

    private val huntViewModel: HuntViewModel by viewModels {
        val database = HuntDatabase.getDatabase(requireContext())
        val repository = HuntRepository(database.huntDao())
        HuntViewModelFactory(repository)
    }
    private var _binding: FragmentHuntListBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHuntListBinding.inflate(
            inflater,
            container,
            false
        )

        binding.huntRecyclerView.layoutManager = LinearLayoutManager(requireContext())

        val huntAdapter = HuntAdapter(emptyList()) { hunt ->

            val intent = Intent(requireContext(), EncounterCounterActivity::class.java)

            intent.putExtra("pokemonName", hunt.pokemonName)
            intent.putExtra("pokemonGameName", hunt.pokemonGameName)
            intent.putExtra("numOfEncounters", hunt.numOfEncounters)

            startActivity(intent)

        }

        binding.huntRecyclerView.adapter = huntAdapter

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}