package com.example.tuskmeneger.notification

import android.Manifest
import android.R.id.input
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Message
import android.util.Log
import androidx.core.content.ContextCompat
import androidx.work.Data
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkRequest
import androidx.work.Worker
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import java.util.UUID
import java.util.concurrent.TimeUnit

class SetNotificationLogic(
    context: Context,
    params: WorkerParameters
) : Worker(context, params) {

    override fun doWork(): Result {
        Log.d(this.javaClass.name, "notification Send")


        val hasPermission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ContextCompat.checkSelfPermission(
                applicationContext,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }

        if (hasPermission) {
            val message = inputData.getString("KEY")
            NotificationBuilder(applicationContext)
                .showNotification("НАПОМИНАНИЕ", message.toString())
        } else {
            Log.e(this.javaClass.name, "Нет разрешения POST_NOTIFICATIONS")
        }

        return Result.success()
    }

    class Messeage(val context: Context) {
        fun setMessage(timeOut: Long, message: String) : UUID {

            val data = workDataOf(Pair("KEY",message))
            val workRequest = OneTimeWorkRequestBuilder<SetNotificationLogic>()
                .setInputData(data)
                .setInitialDelay(timeOut, TimeUnit.SECONDS)
                .build()
            WorkManager.getInstance(context).enqueue(workRequest)
            return workRequest.id
        }
        fun setMessage(timeOut: Long, message: String,id: UUID) : UUID {

            val data = workDataOf(Pair("KEY",message))
            val workRequest = OneTimeWorkRequestBuilder<SetNotificationLogic>()
                .setInputData(data)
                .setInitialDelay(timeOut, TimeUnit.SECONDS)
                .setId(id)
                .build()
            WorkManager.getInstance(context).enqueue(workRequest)
            return workRequest.id
        }
        fun delMessage(id: UUID){
            WorkManager
                .getInstance(context)
                .cancelWorkById(id)
        }
        fun updMessage(id: UUID, message: String,timeOut: Long){
            delMessage(id)
            setMessage(timeOut,message,id)
        }
    }
}
