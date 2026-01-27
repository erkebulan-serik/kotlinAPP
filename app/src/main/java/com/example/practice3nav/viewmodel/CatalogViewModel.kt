package com.example.practice3nav.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.switchMap
import com.example.practice3nav.model.CatalogItem

class CatalogViewModel : ViewModel() {

    private val _items = MutableLiveData<List<CatalogItem>>(createInitialItems())
    val items: LiveData<List<CatalogItem>> = _items

    fun toggleFav(id: Int) {
        val current = _items.value.orEmpty()
        val updated = current.map { item ->
            if (item.id == id) item.copy(isFav = !item.isFav) else item
        }
        _items.value = updated
    }

    fun getItemById(id: Int): LiveData<CatalogItem?> {
        return items.switchMap { list: List<CatalogItem> ->
            val result = MutableLiveData<CatalogItem?>()
            result.value = list.firstOrNull { item -> item.id == id }
            result
        }
    }

    private fun createInitialItems(): List<CatalogItem> {
        return listOf(
            CatalogItem(1, "Курс Kotlin", "Основы синтаксиса и практика", 19900.0, false),
            CatalogItem(2, "Android UI", "XML, ConstraintLayout, компоненты", 15900.0, false),
            CatalogItem(3, "MVVM", "ViewModel, LiveData, архитектура", 14900.0, false),
            CatalogItem(4, "Navigation", "Граф навигации, Safe Args", 12900.0, false),
            CatalogItem(5, "RecyclerView", "Адаптер, ViewHolder, списки", 11900.0, false),
            CatalogItem(6, "Room", "Локальная база данных", 17900.0, false),
            CatalogItem(7, "Retrofit", "Сеть и API", 18900.0, false),
            CatalogItem(8, "Coroutines", "Асинхронность в Kotlin", 16900.0, false),
            CatalogItem(9, "Testing", "Юнит тесты и UI тесты", 9900.0, false),
            CatalogItem(10, "Clean Code", "Стиль, рефакторинг, поддержка", 10900.0, false)
        )
    }
}
