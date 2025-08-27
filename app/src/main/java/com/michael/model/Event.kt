

package com.michael.vibez.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Event")

data class Event(

    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val username: String,
    val email: String,
    val password: String,
    val role: String // "admin" or "user"
)



