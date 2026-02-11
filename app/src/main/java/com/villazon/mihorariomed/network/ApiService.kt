package com.villazon.mihorariomed.network

import com.villazon.mihorariomed.model.Schedule
import retrofit2.http.*

interface ApiService {

    @GET("schedules")
    suspend fun getSchedules(): List<Schedule>

    @GET("schedules/{id}")
    suspend fun getSchedule(@Path("id") id: Int): Schedule

    @POST("schedules")
    suspend fun createSchedule(@Body schedule: Schedule): Schedule

    @PUT("schedules/{id}")
    suspend fun updateSchedule(@Path("id") id: Int, @Body schedule: Schedule): Schedule

    @DELETE("schedules/{id}")
    suspend fun deleteSchedule(@Path("id") id: Int)
}
