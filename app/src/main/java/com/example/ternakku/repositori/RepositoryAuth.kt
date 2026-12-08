package com.example.ternakku.repositori

import com.example.ternakku.apiservice.ServiceApiKatalog
import com.example.ternakku.modeldata.LoginRequest
import com.example.ternakku.modeldata.LoginResponse
import retrofit2.Response

class RepositoryAuth(
    private val serviceApi: ServiceApiKatalog,
    private val tokenManager: TokenManager
) {
    suspend fun login(username: String, password: String): Response<LoginResponse> {
        val res = serviceApi.login(LoginRequest(username, password))
        res.body()?.token?.let { tokenManager.saveToken(it) }
        return res
    }

    fun logout() = tokenManager.clear()
}