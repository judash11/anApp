package com.example.tuskmeneger

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.lifecycle.ViewModel
import androidx.lifecycle.lifecycleScope
import androidx.room.ForeignKey
import com.example.tuskmeneger.dialogs.DateMenu
import com.example.tuskmeneger.repository.ImportanceTask
import com.example.tuskmeneger.repository.TaskViewModel
import com.example.tuskmeneger.saportclassis.ActivI
import com.example.tuskmeneger.saportclassis.LayoutBasicEl
import com.example.tuskmeneger.saportclassis.WGetData
import com.google.android.material.card.MaterialCardView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import androidx.core.view.isVisible
import kotlinx.coroutines.delay
import kotlinx.coroutines.supervisorScope
import kotlinx.coroutines.withContext
import kotlin.coroutines.coroutineContext
import kotlin.time.Duration.Companion.milliseconds

class planned_layout : AppCompatActivity(), ActivI {


    val viewModel: TaskViewModel by viewModels()
    var pubGet: WGetData = WGetData.ThisWeek
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.content_planned_layout)
        thisWeek()
        val arrow = findViewById<ImageView>(R.id.imageView23)
        LayoutBasicEl().setupArrowListener(this,arrow)


        val fab = findViewById<ImageView>(R.id.imageFABButtonMDLayout3)
        fab.visibility = View.VISIBLE
        val container = findViewById<FrameLayout>(R.id.frameContainerPlanned)
        fab.setOnClickListener { _ -> fabClickListener(fab,container, savedInstanceState) }



        val planedd = findViewById<MaterialCardView>(R.id.constraintLayout101)
        val but = findViewById<MaterialCardView>(R.id.materialCardViewBut)
        but.setOnClickListener {
            if (planedd.visibility == View.VISIBLE) {
                planedd.visibility = View.GONE
            }else {
                planedd.visibility = View.VISIBLE
            }
        }
        val txt = findViewById<TextView>(R.id.textView28)


        val explain = findViewById<ConstraintLayout>(R.id.expired)
        explain.setOnClickListener {
            planedd.visibility = View.GONE
            txt.setText("Просрочено")
            explain()
        }
        val toDayConstraint = findViewById<ConstraintLayout>(R.id.ToDayConstraint)
        toDayConstraint.setOnClickListener {
            planedd.visibility = View.GONE
            txt.setText("Сегодня")
            toDay()
        }
        val nextDayConstraints = findViewById<ConstraintLayout>(R.id.nextDayConstraint)
        nextDayConstraints.setOnClickListener {
            planedd.visibility = View.GONE
            txt.setText("Завтра")
            nextDay()
        }
        val thisWeekConstraint = findViewById<ConstraintLayout>(R.id.ThisWeekConstraint)
        thisWeekConstraint.setOnClickListener {
            planedd.visibility = View.GONE
            txt.setText("На этой недели")
            thisWeek()
        }
        val laterConstraint = findViewById<ConstraintLayout>(R.id.LaterConstraint)
        laterConstraint.setOnClickListener {
            planedd.visibility = View.GONE
            txt.setText("Позже")
            later()
        }
        val allThosePlanned = findViewById<ConstraintLayout>(R.id.AllThosePlanned)
        allThosePlanned.setOnClickListener {
            planedd.visibility = View.GONE
            txt.setText("Все запланированные")
            planned()
        }
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        val scroll = findViewById<LinearLayout>(R.id.linearScrollPlanet)
        scope.launch {
            delay(5000L.milliseconds)
            withContext(Dispatchers.Main) {
                Scroller()
               fab.visibility = scroll.visibility

            }
        }


    }


    fun explain(){
        pubGet = WGetData.Explain
        Scroller()
    }
    fun toDay(){
        pubGet = WGetData.Today
        Scroller()
    }
    fun nextDay(){
        pubGet = WGetData.NextDay
        Scroller()
    }
    fun thisWeek(){
        pubGet = WGetData.ThisWeek
        Scroller()
    }
    fun later(){
        pubGet = WGetData.Later
        Scroller()
    }
    fun planned(){
        pubGet = WGetData.All
        Scroller()
    }


    fun fabClickListener(view: ImageView, viewContainer: FrameLayout, savedInstanceState: Bundle?){


        viewContainer.visibility = View.VISIBLE
        LinerSwicher()
        FabSwich()
        if (savedInstanceState == null) {
            val dateMenu = DateMenu.newInstance(
                R.id.imageFABButtonMDLayout3,
                R.id.CalendarFramePlanned,
                ImportanceTask.Easy)
            supportFragmentManager.beginTransaction()
                .replace(R.id.frameContainerPlanned, dateMenu)
                .commit()


        }
    }
    fun LinerSwicher(){
        val linear = findViewById<ConstraintLayout>(R.id.linearConstraint)
        if(linear.isVisible){
            linear.visibility = View.GONE
        }
        else{
            linear.visibility = View.VISIBLE
        }
    }
    fun FabSwich(){
        val fab = findViewById<ImageView>(R.id.imageFABButtonMDLayout3)
        if(fab.isVisible){
            fab.visibility = View.GONE
        }
        else{
            fab.visibility = View.VISIBLE
        }
    }

    override fun Scroller() {
        Log.d("Scroller","start")

        if(pubGet == WGetData.Explain){
            lifecycleScope.launch {

                LayoutBasicEl().Scroller(
                    viewModel,
                    this@planned_layout,
                    this@planned_layout,
                    findViewById<LinearLayout>(R.id.linearScrollPlanet),
                    R.id.mainconstrate3,
                    WGetData.Explain
                )
            }
        }
        else if(pubGet == WGetData.Today){
            lifecycleScope.launch {
                LayoutBasicEl().Scroller(
                    viewModel,
                    this@planned_layout,
                    this@planned_layout,
                    findViewById<LinearLayout>(R.id.linearScrollPlanet),
                    R.id.mainconstrate3,
                    WGetData.Today
                )
            }
        }
        else if(pubGet == WGetData.NextDay){
            lifecycleScope.launch {
                LayoutBasicEl().Scroller(
                    viewModel,
                    this@planned_layout,
                    this@planned_layout,
                    findViewById<LinearLayout>(R.id.linearScrollPlanet),
                    R.id.mainconstrate3,
                    WGetData.NextDay
                )
            }
        }
        else if(pubGet == WGetData.ThisWeek){
            lifecycleScope.launch {
                LayoutBasicEl().Scroller(
                    viewModel,
                    this@planned_layout,
                    this@planned_layout,
                    findViewById<LinearLayout>(R.id.linearScrollPlanet),
                    R.id.mainconstrate3,
                    WGetData.ThisWeek
                )
            }
        }
        else if(pubGet == WGetData.Later){
            lifecycleScope.launch {
                LayoutBasicEl().Scroller(
                    viewModel,
                    this@planned_layout,
                    this@planned_layout,
                    findViewById<LinearLayout>(R.id.linearScrollPlanet),
                    R.id.mainconstrate3,
                    WGetData.Later
                )
            }
        }
        else if(pubGet == WGetData.All){
            lifecycleScope.launch {
                LayoutBasicEl().Scroller(
                    viewModel,
                    this@planned_layout,
                    this@planned_layout,
                    findViewById<LinearLayout>(R.id.linearScrollPlanet),
                    R.id.mainconstrate3,
                    WGetData.All
                )
            }
        }
    }
}