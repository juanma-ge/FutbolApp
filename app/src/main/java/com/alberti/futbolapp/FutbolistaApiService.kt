package com.juanma.futbolapp

import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface FutbolApiService {
    @GET("/api/futbolistas")
    suspend fun getFutbolistas(): List<Futbolista>

    @POST("/api/futbolistas")
    suspend fun createFutbolista(@Body futbolista: Futbolista): Futbolista

    @DELETE("/api/futbolistas/{id}")
    suspend fun deleteFutbolista(@Path("id") id: Long): Void
}