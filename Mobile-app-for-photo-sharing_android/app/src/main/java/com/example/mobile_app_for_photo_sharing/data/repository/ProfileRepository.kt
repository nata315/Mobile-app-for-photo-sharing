
package com.example.mobile_app_for_photo_sharing.data.repository

import com.example.mobile_app_for_photo_sharing.data.remote.UserProfile
import com.example.mobile_app_for_photo_sharing.data.remote.SupabaseClientProvider
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from

class ProfileRepository {

    private val supabase = SupabaseClientProvider.client

    // Загрузка профиля текущего пользователя
    suspend fun getProfile(): UserProfile {
        val userId = supabase.auth.currentSessionOrNull()
            ?.user?.id
            ?: throw IllegalStateException("Пользователь не авторизован")

        return supabase
            .from("profiles")
            .select {
                filter {
                    eq("id", userId)
                }
            }
            .decodeList<UserProfile>()
            .firstOrNull()
            ?: throw IllegalStateException("Профиль не найден")
    }

    // Получение Email из Auth
    fun getEmail(): String {
        return supabase.auth.currentSessionOrNull()
            ?.user?.email
            ?: ""
    }

    // Обновление имени пользователя
    suspend fun updateUsername(username: String) {
        val userId = supabase.auth.currentSessionOrNull()
            ?.user?.id
            ?: throw IllegalStateException("Пользователь не авторизован")

        supabase
            .from("profiles")
            .update({
                set("username", username)
            }) {
                filter {
                    eq("id", userId)
                }
            }
    }
}
