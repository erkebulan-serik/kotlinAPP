package com.example.practice4profile

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ProfileViewModel : ViewModel() {

    private val _user = MutableLiveData(
        User(
            fullName = "Айдана Ержанова",
            email = "aidana@gmail.com",
            phone = "+7 777 123 45 67",
            city = "Алматы"
        )
    )
    val user: LiveData<User> = _user

    private val _status = MutableLiveData("Готово ✅")
    val status: LiveData<String> = _status

    fun updateStatus(newStatus: String) {
        _status.value = newStatus
    }

    fun updateUser(name: String, email: String, phone: String, city: String) {
        _user.value = User(name, email, phone, city)
    }
}
