package com.example.practice4profile

import android.content.res.Configuration
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.practice4profile.databinding.FragmentProfileBinding

class ProfileFragment : Fragment(R.layout.fragment_profile) {

    // Используем activityViewModels(), чтобы делиться данными с EditProfileFragment
    private val viewModel: ProfileViewModel by activityViewModels()

    private var _binding: FragmentProfileBinding? = null
    private val binding: FragmentProfileBinding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentProfileBinding.bind(view)

        setupThemeSwitch()

        viewModel.user.observe(viewLifecycleOwner) { user ->
            binding.tvName.text = user.fullName
            binding.tvEmail.text = user.email
            binding.tvPhoneValue.text = user.phone
            binding.tvCityValue.text = user.city
        }

        viewModel.status.observe(viewLifecycleOwner) { status ->
            binding.tvStatus.text = status
        }

        binding.btnCall.setOnClickListener {
            viewModel.updateStatus("Нажата кнопка: Позвонить")
            Toast.makeText(requireContext(), "Позвонить (демо)", Toast.LENGTH_SHORT).show()
        }

        binding.btnMessage.setOnClickListener {
            viewModel.updateStatus("Нажата кнопка: Написать")
            Toast.makeText(requireContext(), "Написать (демо)", Toast.LENGTH_SHORT).show()
        }

        binding.btnEdit.setOnClickListener {
            findNavController().navigate(R.id.action_profileFragment_to_editProfileFragment)
        }

        binding.btnLogout.setOnClickListener {
            viewModel.updateStatus("Нажата кнопка: Выйти")
            Toast.makeText(requireContext(), "Выход (демо)", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupThemeSwitch() {
        val currentNightMode = resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
        binding.switchTheme.isChecked = currentNightMode == Configuration.UI_MODE_NIGHT_YES

        binding.switchTheme.setOnCheckedChangeListener { _, isChecked ->
            val mode = if (isChecked) {
                AppCompatDelegate.MODE_NIGHT_YES
            } else {
                AppCompatDelegate.MODE_NIGHT_NO
            }
            AppCompatDelegate.setDefaultNightMode(mode)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
