package com.example.mobile_app_for_photo_sharing.data.repository

import com.example.mobile_app_for_photo_sharing.data.model.Friend
import kotlinx.coroutines.flow.Flow

interface FriendRepository {
    //Flow.Он позволяет интерфейсу автоматически получать обновления списка
    // при добавлении или удалении пользователей.

    //наблюдение за списком друзей
    fun observeFriends(): Flow<List<Friend>>
    //Добавление друга
    suspend fun addFriend(friend: Friend)
    //удаление друга
    suspend fun removeFriend(friend: Friend)
}