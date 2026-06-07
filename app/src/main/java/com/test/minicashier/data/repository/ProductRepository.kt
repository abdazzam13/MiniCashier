package com.test.minicashier.data.repository

import com.test.minicashier.data.remote.ApiService
import com.test.minicashier.model.*
import com.test.minicashier.utils.Resource
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductRepository @Inject constructor(private val apiService: ApiService) {

    suspend fun getProducts(): Resource<List<Product>> {
        return try {
            Resource.Success(apiService.getProducts())
        } catch (e: Exception) {
            Resource.Error(handleError(e, "produk"))
        }
    }

    suspend fun getCategories(): Resource<List<String>> {
        return try {
            Resource.Success(apiService.getCategories())
        } catch (e: Exception) {
            Resource.Error(handleError(e, "kategori"))
        }
    }

    suspend fun getProductsByCategory(category: String): Resource<List<Product>> {
        return try {
            Resource.Success(apiService.getProductsByCategory(category))
        } catch (e: Exception) {
            Resource.Error(handleError(e, "produk"))
        }
    }

    suspend fun getProductById(id: Int): Resource<Product> {
        return try {
            Resource.Success(apiService.getProductById(id))
        } catch (e: Exception) {
            Resource.Error(handleError(e, "detail produk"))
        }
    }

    suspend fun login(username: String, password: String): Resource<LoginResponse> {
        return try {
            Resource.Success(apiService.login(LoginRequest(username, password)))
        } catch (e: Exception) {
            val message = when (e) {
                is HttpException -> {
                    when (e.code()) {
                        401 -> "Username atau password salah. Silakan coba lagi."
                        404 -> "Layanan login tidak ditemukan."
                        500 -> "Server sedang bermasalah. Silakan coba beberapa saat lagi."
                        else -> "Terjadi kesalahan sistem (Error ${e.code()})."
                    }
                }
                is IOException -> "Koneksi internet bermasalah. Pastikan kamu terhubung ke internet."
                else -> "Gagal login. Terjadi kesalahan yang tidak terduga."
            }
            Resource.Error(message)
        }
    }

    suspend fun getUserProfile(username: String): Resource<User> {
        return try {
            val users = apiService.getAllUsers()
            val user = users.find { it.username == username }
            if (user != null) {
                Resource.Success(user)
            } else {
                Resource.Error("Profil user tidak ditemukan di database.")
            }
        } catch (e: Exception) {
            Resource.Error(handleError(e, "profil"))
        }
    }

    private fun handleError(e: Exception, context: String): String {
        return when (e) {
            is HttpException -> "Gagal memuat $context (Error ${e.code()})."
            is IOException -> "Koneksi internet terputus. Gagal memuat $context."
            else -> "Terjadi kesalahan saat memuat $context."
        }
    }
}
