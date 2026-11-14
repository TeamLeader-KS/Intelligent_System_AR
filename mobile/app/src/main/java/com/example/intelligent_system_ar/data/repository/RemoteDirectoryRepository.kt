package com.example.intelligent_system_ar.data.repository

import com.example.intelligent_system_ar.data.local.Equipment
import com.example.intelligent_system_ar.data.remote.DirectoryApi

// TODO Реальный сервер (Retrofit).


class RemoteDirectoryRepository(private val api: DirectoryApi) {

    // Получение оборудования по токену
    suspend fun getEquipment(token: String): Result<List<Equipment>> = safeCall {
        api.getEquipment("Bearer $token").map { dto ->
            // Преобразуем DTO с сервера в вашу локальную модель Equipment
            Equipment(
                id = dto.id,
                name = dto.name,
                workshopId = dto.workshopId,
                status = "UNKNOWN"
            )
        }
    }
}
