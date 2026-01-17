package com.swimming.pool.customers.ui.equipment

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.swimming.pool.data.Equipment
import kotlin.collections.toMutableList


class EquipmentViewModel : ViewModel() {
    private val _equipmentList = MutableLiveData<List<Equipment>>(emptyList())
    val equipmentList: LiveData<List<Equipment>> = _equipmentList

    fun addEquipment(equipment: Equipment) {
        val current = _equipmentList.value?.toMutableList() ?: mutableListOf()
        current.add(equipment)
        _equipmentList.value = current
    }
}
