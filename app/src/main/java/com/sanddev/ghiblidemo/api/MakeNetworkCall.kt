package com.sanddev.ghiblidemo.api

import com.sanddev.ghiblidemo.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.net.UnknownHostException

const val NOT_FOUND_CODE = 404

suspend fun <T> makeNetworkCall(call: suspend () -> T): ApiResponseStatus<T> =
    withContext(Dispatchers.IO) {
        try {
            ApiResponseStatus.Success(call())
        } catch (e: UnknownHostException) {
            ApiResponseStatus.Error(R.string.device_not_connected_internet)
        } catch (e: HttpException) {
            val errorMessageId = if (e.code() == NOT_FOUND_CODE) {
                R.string.not_found_error
            } else {
                R.string.unknown_error
            }
            ApiResponseStatus.Error(errorMessageId)
        } catch (e: Exception) {
            val errorMessageId = R.string.error_service
            ApiResponseStatus.Error(errorMessageId)
        }
    }