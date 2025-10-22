package com.example.bitfit

import android.app.Dialog
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import com.example.bitfit.databinding.DialogAddFoodBinding

class AddFoodDialogFragment(
    private val onSave: (name: String, calories: Int) -> Unit
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val binding = DialogAddFoodBinding.inflate(layoutInflater)

        return AlertDialog.Builder(requireContext())
            .setTitle("Add New Food")
            .setView(binding.root)
            .setPositiveButton("Save") { _, _ ->
                val name = binding.nameInput.text?.toString().orEmpty()
                val calText = binding.calInput.text?.toString().orEmpty()
                val cal = calText.toIntOrNull()
                if (name.isBlank() || cal == null || cal < 0) {
                    Toast.makeText(requireContext(), "Enter a name and valid calories", Toast.LENGTH_SHORT).show()
                } else {
                    onSave(name, cal)
                }
            }
            .setNegativeButton("Cancel", null)
            .create()
    }
}
