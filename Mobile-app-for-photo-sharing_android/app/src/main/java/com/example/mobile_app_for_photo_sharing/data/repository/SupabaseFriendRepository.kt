package com.example.mobile_app_for_photo_sharing.data.repository

import com.example.mobile_app_for_photo_sharing.data.model.Friend
import com.example.mobile_app_for_photo_sharing.data.model.FriendRequest
import com.example.mobile_app_for_photo_sharing.data.remote.SupabaseClientProvider
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.rpc
import io.github.jan.supabase.storage.storage
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

class SupabaseFriendRepository {

    private val supabase = SupabaseClientProvider.client

    fun getAvatarUrl(avatarPath: String?): String? {
        if (avatarPath.isNullOrBlank()) return null

        return supabase.storage
            .from("avatars")
            .publicUrl(avatarPath)
    }

    suspend fun getFriends(): List<Friend> {
        val friends = supabase.postgrest
            .rpc("get_my_friends")
            .decodeList<Friend>()

        return friends.map { friend ->
            friend.copy(
                avatarUrl = getAvatarUrl(friend.avatarPath)
            )
        }
    }

    suspend fun getIncomingRequests(): List<FriendRequest> {
        val requests = supabase.postgrest
            .rpc("get_incoming_friend_requests")
            .decodeList<FriendRequest>()

        return requests.map { request ->
            request.copy(
                avatarUrl = getAvatarUrl(request.avatarPath)
            )
        }
    }

    suspend fun sendFriendRequest(code: String) {
        require(code.isNotBlank()) {
            "Введите код дружбы"
        }

        supabase.postgrest.rpc(
            function = "send_friend_request",
            parameters = buildJsonObject {
                put("p_friend_code", code.trim().uppercase())
            }
        )
    }

    suspend fun acceptRequest(requestId: String) {
        supabase.postgrest.rpc(
            function = "accept_friend_request",
            parameters = buildJsonObject {
                put("p_request_id", requestId)
            }
        )
    }

    suspend fun rejectRequest(requestId: String) {
        supabase.postgrest.rpc(
            function = "reject_friend_request",
            parameters = buildJsonObject {
                put("p_request_id", requestId)
            }
        )
    }

    suspend fun removeFriend(friendId: String) {
        supabase.postgrest.rpc(
            function = "remove_friend",
            parameters = buildJsonObject {
                put("p_friend_id", friendId)
            }
        )
    }
}
