package com.example.tuskmeneger.repository


import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.tuskmeneger.core.EntityCreateColumn
import com.example.tuskmeneger.core.GetColumn
import com.example.tuskmeneger.core.TaskEntity
import com.example.tuskmeneger.logic.Task
import com.example.tuskmeneger.logic.TaskDelete
import com.example.tuskmeneger.logic.TaskGet
import com.example.tuskmeneger.notification.NotificationCreates

class RepositoryBD {

    suspend fun Build(task: Task){
        task.notificationID = NotificationCreates().Push(task.name,task.reminder)
        EntityCreateColumn(
            task
            ).Create()

    }

    suspend fun GetAll(): List<Task> = TaskGet().Get().map { TaskEntity -> TaskGet().toTask(
        TaskEntity.name,
        TaskEntity.createTime,
        TaskEntity.completeTime,
        TaskEntity.reminder,
        TaskEntity.repetition,
        TaskEntity.condition,
        TaskEntity.importance,
        TaskEntity.notificationID,
        TaskEntity.body
    )
    }
    suspend fun deleteTask(index: Int){
        var list: List<TaskEntity> = TaskGet().Get()

        if (index < list.size) {
                val task = list[index]
            NotificationCreates().Del(task.notificationID)
                TaskDelete().deleteTask(task)
        }




    }

    suspend fun deleteAllTask(){
        TaskDelete().deleteAllTask()
    }
    suspend fun update(index: Int,task: Task){
        val list: List<TaskEntity> = TaskGet().Get()
        val listElementId = list.get(index).id
        val taskEntity = EntityCreateColumn(task).CreateTaskEntity(listElementId)
        Log.d("Repository","update")


        NotificationCreates().Upt(
            task.name,
            task.reminder,
            task.notificationID
        )
        GetColumn().update(taskEntity)
    }

    suspend fun getTaskInDao(index: Int): Task{
        val taskEntity = GetColumn().getTaskInDao(index)
        return TaskGet().toTask(
            name = taskEntity.name,
            createTime = taskEntity.createTime,
            condition = taskEntity.condition,
            completeTime = taskEntity.completeTime,
            body = taskEntity.body,
            reminder = taskEntity.reminder,
            repetition1 = taskEntity.repetition,
            notificationID = taskEntity.notificationID,
            importance = taskEntity.importance
        )
    }



}