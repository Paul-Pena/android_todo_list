package com.example.todolist

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.drawable.Drawable
import android.icu.text.DateFormat
import android.icu.text.SimpleDateFormat
import android.icu.util.Calendar
import android.os.Bundle
import android.provider.CalendarContract
import android.util.Log
import android.view.View
import android.view.animation.LinearInterpolator
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.res.ResourcesCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlinx.coroutines.newSingleThreadContext
import com.example.todolist.databinding.ActivityDetailBinding
import java.util.Date
import java.util.Locale

class DetailActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        lateinit var taskTitle: TextView
        lateinit var taskPri: TextView
        lateinit var taskStatus: TextView
        lateinit var taskId: TextView
        lateinit var taskDate: TextView
        lateinit var addCalBtn: Button
        lateinit var taskComplete: ImageView
        lateinit var taskProgress: ImageView
        lateinit var taskIncomplete: ImageView

        lateinit var binding: ActivityDetailBinding

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding = ActivityDetailBinding.inflate(layoutInflater)

        taskTitle = findViewById(R.id.taskTitle_tv)
        taskPri = findViewById(R.id.taskPri_tv)
        taskStatus = findViewById(R.id.taskStatus_tv)
        taskId = findViewById(R.id.taskId_tv)
        taskDate = findViewById(R.id.taskDate_tv)
        addCalBtn = findViewById(R.id.addcalbtn)
        taskComplete = findViewById(R.id.task_complete)
        taskIncomplete = findViewById(R.id.task_incomplete)
        taskProgress = findViewById(R.id.task_in_progress)


        val tItem: toDoItem? = intent.getSerializableExtra("taskItem") as? toDoItem
        val dateFormat: DateFormat = SimpleDateFormat(
            "yyyy-mm-dd",
            Locale.getDefault()
        )

        val currDate: String? = dateFormat.format(Date())

        if(tItem?.dueDate!! < currDate!! && tItem?.taskStat == "In-Progress") {
            tItem?.taskStat = "Incomplete"
        }

        if(tItem?.taskStat == "Complete") {
            taskIncomplete.visibility = View.INVISIBLE
            taskProgress.visibility = View.INVISIBLE
        } else if (tItem?.taskStat == "Incomplete") {
            taskComplete.visibility = View.INVISIBLE
            taskProgress.visibility = View.INVISIBLE
        } else {
            taskComplete.visibility = View.INVISIBLE
            taskIncomplete.visibility = View.INVISIBLE
        }

        taskTitle.setText("Task Name:\n ${tItem?.itemName}")
        taskPri.setText("Priority:\n ${tItem?.priority}")
        taskStatus.setText("Completion Status:\n ${tItem?.taskStat}")
        taskId.setText("Task ID:\n ${tItem?.itID}")
        taskDate.setText("Finish By Date:\n ${tItem?.dueDate}")

        addCalBtn.setOnClickListener { addCalClick(tItem) }
    }

    fun addCalClick (taskItem: toDoItem?) {
        Log.i("CS3680", "Add Calendar Button Clicked")
        val year = taskItem?.dueDate!!.trim().split("-")[0]
        val month = taskItem?.dueDate!!.trim().split("-")[1]
        val day = taskItem?.dueDate!!.trim().split("-")[2]

        val startTime: Long = Calendar.getInstance().run {
            set(year.toInt()-1, month.toInt()-1, day.toInt())
            timeInMillis
        }

        val endTime: Long = Calendar.getInstance().run {
            set(year.toInt()-1, month.toInt()-1, day.toInt())
            timeInMillis
        }

        val calIntent = Intent(Intent.ACTION_INSERT)
            .setData(CalendarContract.Events.CONTENT_URI)
            .putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME, startTime)
            .putExtra(CalendarContract.EXTRA_EVENT_END_TIME, endTime)
            .putExtra(CalendarContract.Events.TITLE, taskItem?.itemName)
            .putExtra(CalendarContract.Events.CALENDAR_ID, taskItem?.itID?.toLong())
            .putExtra(CalendarContract.EXTRA_EVENT_ALL_DAY, true)

        startActivity(calIntent)
    }
}