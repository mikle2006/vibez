package com.michael.vibez.repository

import com.michael.data.EventDao
import com.michael.vibez.model.User


class EventRepository(private val Eventdao: EventDao) {
    suspend fun registerUser(user: User) {
        Eventdao.registerUser(user)
    }

    suspend fun loginUser(email: String, password: String): User? {
        return Eventdao.loginUser(email, password)
    }
}
