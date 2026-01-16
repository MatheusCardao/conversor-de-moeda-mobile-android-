package com.example.conversordemoedas.data.network

import com.example.conversordemoedas.data.network.model.CurrencyConversionResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.logging.SIMPLE
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import jakarta.inject.Inject
import kotlinx.serialization.json.Json

class KtorClient @Inject constructor(private val client: HttpClient) {

   suspend fun convertCurrency(
        fromCurrency: String,
        toCurrency: String,
        amount: String
    ): CurrencyConversionResponse {
        return client.get("pair/$fromCurrency/$toCurrency/$amount").body()
    }
}