package com.example.bitfit.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bitfit.AddFoodDialogFragment
import com.example.bitfit.databinding.FragmentLogBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class LogFragment : Fragment() {

    private var _binding: FragmentLogBinding? = null
    private val binding get() = _binding!!

    // Shared VM across fragments
    private val vm: FoodViewModel by activityViewModels()

    private val adapter = FoodAdapter(
        onLongPressDelete = { id ->
            vm.delete(id)
            Toast.makeText(requireContext(), "Entry deleted", Toast.LENGTH_SHORT).show()
        }
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.recycler.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@LogFragment.adapter
            setHasFixedSize(true)
        }

        binding.addButton.setOnClickListener { showAddDialog() }

        viewLifecycleOwner.lifecycleScope.launch {
            vm.entries.collectLatest { adapter.submitList(it) }
        }
    }

    private fun showAddDialog() {
        val dialog = AddFoodDialogFragment { name, calories ->
            vm.addFood(name, calories)
        }
        dialog.show(parentFragmentManager, "add_food")
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}