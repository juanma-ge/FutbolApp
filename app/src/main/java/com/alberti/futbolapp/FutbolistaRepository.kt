package com.juanma.futbolapp

class FutbolistaRepository {
    private val api = RetrofitClient.instance

    suspend fun getFutbolistas() = api.getFutbolistas()

    suspend fun createFutbolista(f: Futbolista) = api.createFutbolista(f)

    suspend fun deleteFutbolista(id: Long) = api.deleteFutbolista(id)
}