package com.example.tuskmeneger.repition

import android.content.Context
import androidx.work.Data
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkRequest
import androidx.work.Worker
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import com.example.tuskmeneger.logic.Task
import com.example.tuskmeneger.repository.Condition
import com.example.tuskmeneger.repository.ImportanceTask
import com.example.tuskmeneger.repository.ReminderTask
import com.example.tuskmeneger.repository.Repetition
import com.example.tuskmeneger.repository.RepositoryBD
import com.example.tuskmeneger.saportclassis.Converter
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.time.DayOfWeek
import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID


class RepeatLogic(context: Context,workerParameters: WorkerParameters) : Worker(context,workerParameters) {



    override fun doWork(): Result {

        val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)



        val task = Task.Builder()
            .setName(inputData.getString("name").toString())
            .setCreateTime(LocalDateTime.now())
            .setCompleteTime(LocalDateTime
                .now()
                .plusNanos((inputData
                    .getLong("completeTime",0))))
            .setReminder(LocalDateTime.parse(inputData.getString("reminder").toString()))
            .setRepetition(Repetition.valueOf(inputData.getString("repetition").toString()))
            .setCondition(Condition.valueOf(inputData.getString("condition").toString()))
            .setImportance(inputData.getString("importance").let {
                ImportanceTask.valueOf(it.toString())
            })
            .setNotificationID(UUID.fromString(inputData.getString("notificationID")))
            .setBody(inputData.getString("body").toString())
            .Build()

        scope.launch {
            RepositoryBD().Build(task)
        }


        return Result.success()
    }





    class RepeatBuilder{

        fun setRepeat(task: Task,context: Context){
            val repetition = task.repetition1
            when(repetition){
                Repetition.EveryWorkDay -> EveryWorkDay(task, context)

                Repetition.EveryDay -> EveryDay(task,context)

                Repetition.EveryMonth -> EveryMonth(task,context)

                Repetition.EveryYear -> EveryYear(task,context)

                }



            }




        private fun EveryWorkDay(task: Task,context: Context) {
            var date = LocalDate.now()
             do{
                date = date.plusDays(1)
            }while (
                 date.dayOfWeek == DayOfWeek.TUESDAY ||
                 date.dayOfWeek == DayOfWeek.SUNDAY
             )

            val data = workDataOf(
                Pair("reminder",task.reminder.toString()),
                          Pair("repetition",task.repetition1.toString()),
                          Pair("notificationID",task.notificationID.toString()),
                          Pair("name",task.name.toString()),
                          Pair("body",task.body.toString()),
                          Pair("importance",task.importance.toString()),
                          Pair("condition",task.condition.toString()),
                          Pair("completeTime",ConvertTime(task.completeTime)),
                          Pair("createTime",task.createTime.toString())
                                                 )
            val workRequest = OneTimeWorkRequestBuilder<RepeatLogic>()
                .setInitialDelay(Duration.ofSeconds(Duration.between(LocalDateTime.now(),date).toSeconds()))
                .setInputData(data)
                .build()
            WorkManager.getInstance(context).enqueue(workRequest)

        }
        private fun EveryDay(task: Task,context: Context) {
            var date = LocalDate.now()

            date = date.plusDays(1)


            val data = workDataOf(
                Pair("reminder",task.reminder.toString()),
                Pair("repetition",task.repetition1.toString()),
                Pair("notificationID",task.notificationID.toString()),
                Pair("name",task.name.toString()),
                Pair("body",task.body.toString()),
                Pair("importance",task.importance.toString()),
                Pair("condition",task.condition.toString()),
                Pair("completeTime",ConvertTime(task.completeTime)),
                Pair("createTime",task.createTime.toString())
            )
            val workRequest = OneTimeWorkRequestBuilder<RepeatLogic>()
                .setInitialDelay(Duration.ofSeconds(Duration.between(LocalDateTime.now(),date).toSeconds()))
                .setInputData(data)
                .build()
            WorkManager.getInstance(context).enqueue(workRequest)

        }
        private fun EveryMonth(task: Task,context: Context) {
            var date = LocalDate.now()
            val month = date.month
            do{
                date = date.plusDays(1)
            }while (
                month == date.month
            )

            val data = workDataOf(
                Pair("reminder",task.reminder.toString()),
                Pair("repetition",task.repetition1.toString()),
                Pair("notificationID",task.notificationID.toString()),
                Pair("name",task.name.toString()),
                Pair("body",task.body.toString()),
                Pair("importance",task.importance.toString()),
                Pair("condition",task.condition.toString()),
                Pair("completeTime",ConvertTime(task.completeTime)),
                Pair("createTime",task.createTime.toString())
            )
            val workRequest = OneTimeWorkRequestBuilder<RepeatLogic>()
                .setInitialDelay(Duration.ofSeconds(Duration.between(LocalDateTime.now(),date).toSeconds()))
                .setInputData(data)
                .build()
            WorkManager.getInstance(context).enqueue(workRequest)

        }
        private fun EveryYear(task: Task,context: Context) {
            var date = LocalDate.now()
            val month = date.month
            do{
                date = date.plusDays(1)
            }while (
                month == date.month
            )

            val data = workDataOf(
                Pair("reminder",task.reminder.toString()),
                Pair("repetition",task.repetition1.toString()),
                Pair("notificationID",task.notificationID.toString()),
                Pair("name",task.name.toString()),
                Pair("body",task.body.toString()),
                Pair("importance",task.importance.toString()),
                Pair("condition",task.condition.toString()),
                Pair("completeTime",ConvertTime(task.completeTime)),
                Pair("createTime",task.createTime.toString())
            )
            val workRequest = OneTimeWorkRequestBuilder<RepeatLogic>()
                .setInitialDelay(Duration.ofSeconds(Duration.between(LocalDateTime.now(),date).toSeconds()))
                .setInputData(data)
                .build()
            WorkManager.getInstance(context).enqueue(workRequest)

        }







        private fun ConvertTime(time: LocalDateTime): Long {
            val result = Duration.between(LocalDateTime.now(),time).toSeconds()


            return result
        }

    }

}