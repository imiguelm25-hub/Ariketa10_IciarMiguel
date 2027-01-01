package com.example.ariketa10_iciarmiguel.viewmodel

import androidx.lifecycle.ViewModel
import com.example.ariketa10_iciarmiguel.model.Bidaia
import com.example.ariketa10_iciarmiguel.model.HasierakoBidaiak
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class BidaiaViewModel : ViewModel() {
    // Hasierako datuen karga
    private val _bidaiak = MutableStateFlow(HasierakoBidaiak.bidaiakList)
    val bidaiak: StateFlow<List<Bidaia>> = _bidaiak.asStateFlow()

    // Gehitu metodoa
    fun gehituBidaia(bidaia: Bidaia) {
        _bidaiak.update { unekoa -> unekoa + bidaia }
    }

    // Ezabatu metodoa
    fun ezabatuBidaia(bidaiaId: String) {
        _bidaiak.update { unekoa -> unekoa.filterNot { it.id == bidaiaId } }
    }
}