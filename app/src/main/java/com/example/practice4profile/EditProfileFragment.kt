package com.example.practice4profile

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.practice4profile.databinding.FragmentEditProfileBinding

class EditProfileFragment : Fragment(R.layout.fragment_edit_profile) {

    // Используем activityViewModels(), чтобы ProfileFragment и EditProfileFragment
    // работали с одним и тем же экземпляром ViewModel
    private val viewModel: ProfileViewModel by activityViewModels()

    private var _binding: FragmentEditProfileBinding? = null
    private val binding: FragmentEditProfileBinding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentEditProfileBinding.bind(view)

        // Заполняем поля текущими данными
        viewModel.user.value?.let { user ->
            binding.etName.setText(user.fullName)
            binding.etEmail.setText(user.email)
            binding.etPhone.setText(user.phone)
            binding.etCity.setText(user.city)
        }

        binding.btnSave.setOnClickListener {
            val newName = binding.etName.text.toString()
            val newEmail = binding.etEmail.text.toString()
            val newPhone = binding.etPhone.text.toString()
            val newCity = binding.etCity.text.toString()

            viewModel.updateUser(newName, newEmail, newPhone, newCity)
            viewModel.updateStatus("Данные профиля обновлены")
            
            // Возвращаемся назад
            findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
