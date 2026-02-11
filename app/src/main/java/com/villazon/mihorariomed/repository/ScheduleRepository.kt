package com.villazon.mihorariomed.repository

import com.villazon.mihorariomed.model.Schedule
import com.villazon.mihorariomed.network.RetrofitClient

class ScheduleRepository {

    suspend fun getAll(): List<Schedule> = RetrofitClient.api.getSchedules()

    suspend fun create(schedule: Schedule): Schedule =
        RetrofitClient.api.createSchedule(schedule)

    suspend fun update(id: Int, schedule: Schedule): Schedule =
        RetrofitClient.api.updateSchedule(id, schedule)

    suspend fun delete(id: Int) =
        RetrofitClient.api.deleteSchedule(id)
}
