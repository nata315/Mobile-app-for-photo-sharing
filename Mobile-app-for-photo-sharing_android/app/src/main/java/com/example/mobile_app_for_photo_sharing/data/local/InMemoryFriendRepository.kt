package com.example.mobile_app_for_photo_sharing.data.local

import com.example.mobile_app_for_photo_sharing.data.model.Friend
import com.example.mobile_app_for_photo_sharing.data.repository.FriendRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class InMemoryFriendRepository: FriendRepository{
    private val friends = MutableStateFlow(
        listOf(
            Friend("1","Александр"),
            Friend("2","Мария"),
            Friend("3","Дмитрий"),
            Friend("4","Анна"),
            Friend("5","Сергей"),
            Friend("6","Екатерина")
        )
    )
    override fun observeFriends(): Flow<List<Friend>>{
        return friends.asStateFlow()
    }
    override suspend fun addFriend(friend: Friend){
        friends.update{
            currentFriends ->
            if(currentFriends.any {it.id == friend.id}){
               currentFriends
            }else {
                currentFriends + friend
            }
        }
    }
    override suspend fun removeFriend(friend: Friend) {
        friends.update { currentFriends ->
            currentFriends.filterNot { it.id == friend.id }
        }
    }
}