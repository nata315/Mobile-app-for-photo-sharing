
package com.example.mobile_app_for_photo_sharing.data.repository

import com.example.mobile_app_for_photo_sharing.data.remote.SupabaseClientProvider
import com.example.mobile_app_for_photo_sharing.data.remote.ProfileCheck
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.postgrest.from

class AuthRepository {

    private val supabase = SupabaseClientProvider.client

    // Регистрация по Email и паролю
    suspend fun register(email: String, password: String) {
        supabase.auth.signUpWith(Email) {
            this.email = email
            this.password = password
        }
    }

    // Вход по Email и паролю
    suspend fun login(email: String, password: String) {
        supabase.auth.signInWith(Email) {
            this.email = email
            this.password = password
        }
    }

    // Проверка наличия профиля
    suspend fun checkProfileExists(): Boolean {

        val userId = supabase.auth.currentSessionOrNull()
            ?.user
            ?.id
            ?: throw IllegalStateException(
                "Пользователь не авторизован"
            )

        val profiles = supabase
            .from("profiles")
            .select {
                filter {
                    eq("id", userId)
                }
            }
            .decodeList<ProfileCheck>()

        return profiles.isNotEmpty()
    }
}
