package com.juanma.futbolapp

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import kotlinx.coroutines.launch

class FutbolistaViewModel : ViewModel() {

    private val repository = FutbolistaRepository()

    private val _listaFutbolistas = MutableLiveData<List<Futbolista>>()
    val listaFutbolistas: LiveData<List<Futbolista>> = _listaFutbolistas

    private val _mensajeError = MutableLiveData<String>()
    val mensajeError: LiveData<String> = _mensajeError

    private val _operacionExitosa = MutableLiveData<Boolean>()
    val operacionExitosa: LiveData<Boolean> = _operacionExitosa

    fun cargarDatos() {
        viewModelScope.launch {
            try {
                val respuesta = repository.getFutbolistas()
                _listaFutbolistas.postValue(respuesta)
            } catch (e: Exception) {
                _mensajeError.postValue("Error al cargar: ${e.message}")
            }
        }
    }

    fun crearJugador(nuevo: Futbolista) {
        viewModelScope.launch {
            try {
                repository.createFutbolista(nuevo)
                _operacionExitosa.postValue(true)
                cargarDatos() // Recargamos la lista automáticamente
            } catch (e: Exception) {
                _mensajeError.postValue("Error al crear: ${e.message}")
            }
        }
    }

    fun borrarJugador(id: Long) {
        viewModelScope.launch {
            try {
                repository.deleteFutbolista(id)
                _operacionExitosa.postValue(true)
                cargarDatos() // Recargamos la lista automáticamente
            } catch (e: Exception) {
                _mensajeError.postValue("Error al borrar: ${e.message}")
            }
        }
    }
}