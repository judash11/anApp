package com.example.tuskmeneger.notification


import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import com.example.tuskmeneger.core.getContextApp
import java.time.LocalDateTime
import java.time.Duration
import java.util.UUID


class NotificationCreates {
    public fun Push(message: String,
                    time: LocalDateTime): UUID{
        val context: Context = getContextApp.appContext





        return SetNotificationLogic
            .Messeage(context)
            .setMessage(ConvertTime(time),message)
    }

    public fun Del(id: UUID){
        val context: Context = getContextApp.appContext
        SetNotificationLogic.Messeage(context).delMessage(id)
    }
    public fun Upt(message: String,
                   time: LocalDateTime,
                   id: UUID){
        val context: Context = getContextApp.appContext

        SetNotificationLogic.Messeage(context).updMessage(
            id,
            message,
            ConvertTime(time)
        )

    }
    private fun ConvertTime(time: LocalDateTime): Long {
        val result = Duration.between(LocalDateTime.now(),time).toMillis()


        return result
    }
}