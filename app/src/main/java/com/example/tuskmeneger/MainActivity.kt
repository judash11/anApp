package com.example.tuskmeneger

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog

import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.example.tuskmeneger.core.AppDataBase
import com.example.tuskmeneger.core.getContextApp
import com.example.tuskmeneger.notification.Channel
import com.example.tuskmeneger.notification.Grant
import com.example.tuskmeneger.notification.NotificationCreates
import com.example.tuskmeneger.notification.SetNotificationLogic
import com.example.tuskmeneger.repository.RepositoryBD
import com.example.tuskmeneger.repository.TaskViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import kotlin.coroutines.CoroutineContext


class MainActivity : AppCompatActivity() {
//    private val viewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Grant(this).Permission()
        Channel(this).createNotificationChannel()
//        viewModel.delTask()//удалить

//        NotificationCreates().Push("cообщение", LocalDateTime.now())
        val myDay_button = findViewById<FrameLayout>(R.id.frameLayout1)
        myDay_button.setOnClickListener {
                myDayButton()

            }

        val critical_button = findViewById<FrameLayout>(R.id.frameLayout2)
        critical_button.setOnClickListener {
                criticalButton()
            }

        val planned_button = findViewById<FrameLayout>(R.id.frameLayout3)
        planned_button.setOnClickListener {
                plannedButton()
            }

//        val appointed_button = findViewById<FrameLayout>(R.id.frameLayout4)
//        appointed_button.setOnClickListener {
//                appointedButton()
//            }
//
//        val tasks_button = findViewById<FrameLayout>(R.id.frameLayout5)
//        tasks_button.setOnClickListener {
//                tasksButton()
//            }
//
//        val plusButton = findViewById<FrameLayout>(R.id.plusButton)
//        plusButton.setOnClickListener {
//            plusButton()
//        }

    }



    fun myDayButton(){
        println("myDayButton")
        val intent = Intent(this, MyDayLayout::class.java)
        startActivity(intent)


//        val textView = TextView(this)
//        textView.setText("sdfsdf")
//        scrollLiner(textView)
    }

    fun criticalButton(){
        println("criticalButton")
        val intent = Intent(this, important_layout::class.java)
        startActivity(intent)
    }

    fun plannedButton(){
        val intent = Intent(this, planned_layout::class.java)
        startActivity(intent)
    }

//    fun appointedButton(){
//        println("appointedButton")
//        val intent = Intent(this, assigned_to_me_layout::class.java)
//        startActivity(intent)
//    }
//
//    fun tasksButton(){
//        println("tasksButton")
//        val intent = Intent(this, Tasks::class.java)
//        startActivity(intent)
//    }

//    fun scrollLiner(textView: TextView) {
//          val scroll_LinerLayout = findViewById<LinearLayout>(R.id.scrollLine1)
//
//
//
//
//        val frameLayout = FrameLayout(this).apply {
//            layoutParams = FrameLayout.LayoutParams(
//                FrameLayout.LayoutParams.MATCH_PARENT,
//                FrameLayout.LayoutParams.MATCH_PARENT
//            )
//        }
//        frameLayout.isClickable = true
//
//
//
//
//
//
//        val constraintLayout = ConstraintLayout(this).apply {
//            layoutParams = FrameLayout.LayoutParams(
//                FrameLayout.LayoutParams.MATCH_PARENT,
//                FrameLayout.LayoutParams.MATCH_PARENT
//            )
//            setPadding(-10, 22, 16, 16)
//            id = View.generateViewId()
//        }
//
//        // 3. TextView (слева)
//        val text = textView
//
//
//        val textParams = ConstraintLayout.LayoutParams(
//            0, // width = 0dp (растягивается)
//            ConstraintLayout.LayoutParams.WRAP_CONTENT
//        ).apply {
//            topToTop = ConstraintLayout.LayoutParams.PARENT_ID
//            bottomToBottom = ConstraintLayout.LayoutParams.PARENT_ID
//            startToEnd = ConstraintLayout.LayoutParams.PARENT_ID
//            // привяжем к картинке после её создания (см. ниже)
//        }
//
//        // 4. ImageView (справа)
//        val imageView = ImageView(this).apply {
//            setImageResource(R.drawable.dicks)
//            id = View.generateViewId()
//        }
//
//
//        val imageParams = ConstraintLayout.LayoutParams(
//            210,   // width
//            46
//        ).apply{
//            topToTop = ConstraintLayout.LayoutParams.PARENT_ID
//            bottomToBottom = ConstraintLayout.LayoutParams.PARENT_ID
//            startToStart = ConstraintLayout.LayoutParams.PARENT_ID
//
//        }
//
//        // Теперь связываем текст с картинкой: текст заканчивается там, где начинается картинка
//        textParams.startToEnd = imageView.id
//
//        // 5. Собираем иерархию
//        constraintLayout.addView(text, textParams)
//        constraintLayout.addView(imageView, imageParams)
//        frameLayout.addView(constraintLayout)
//
//
//        scroll_LinerLayout.addView(frameLayout)
//    }

    fun plusButton(){
        val input = EditText(this).apply {
            hint = "название"
        }

        val dialog = AlertDialog.Builder(this)
            .setTitle("Новый список")
            .setView(input)
            .setIcon(R.drawable.resource_true)
//            .setMessage("Файл не сохранён")
            .setPositiveButton("ОК") { dialog, _ -> dialog.dismiss() }
            .setNegativeButton("Отмена", null)
            .create()

        dialog.setOnShowListener {
            dialog.window?.setBackgroundDrawable(ColorDrawable(Color.parseColor("#181717")))

        }
        dialog.show()
    }






}
