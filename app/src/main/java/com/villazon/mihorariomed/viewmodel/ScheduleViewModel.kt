package com.villazon.mihorariomed.viewmodel

import androidx.lifecycle.*
import com.villazon.mihorariomed.model.Schedule
import com.villazon.mihorariomed.repository.ScheduleRepository
import kotlinx.coroutines.launch

class ScheduleViewModel : ViewModel() {

    private val repository = ScheduleRepository()

    private val _schedules = MutableLiveData<List<Schedule>>()
    val schedules: LiveData<List<Schedule>> = _schedules

    fun loadSchedules() {
        viewModelScope.launch {
            try {
                _schedules.value = repository.getAll()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun createSchedule(schedule: Schedule) {
        viewModelScope.launch {
            repository.create(schedule)
            loadSchedules()
        }
    }

    fun updateSchedule(id: Int, schedule: Schedule) {
        viewModelScope.launch {
            repository.update(id, schedule)
            loadSchedules()
        }
    }

    fun deleteSchedule(id: Int) {
        viewModelScope.launch {
            repository.delete(id)
            loadSchedules()
        }
    }
}
