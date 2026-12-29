package com.example.todolist

import android.content.ContentValues
import android.os.Bundle
import android.provider.CalendarContract
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.app.ActivityCompat
import android.content.pm.PackageManager
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.todolist.databinding.ActivityCalendarBinding
import android.Manifest
import android.util.Log
import android.widget.Toast
import kotlin.apply

class CalendarActivity : AppCompatActivity() {
    lateinit var binging: ActivityCalendarBinding
    private val CALENDAR_PERMISSION_REQUEST_CODE = 101

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binging = ActivityCalendarBinding.inflate(layoutInflater)
        setContentView(binging.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binging.calendarView.setOnDateChangeListener {_, year, month, day ->
            val date = ("%02d".format(day) + "-"
                    + "%02d".format(month+1) + "-" + year)
            binging.selectdate.text = date
        }

        /*
        val cList = intent.getSerializableExtra("taskList") as? toDoManager<toDoItem>
        for(task in cList?.taskList!!) {
            addCalEvent(task.itID, task.itemName)
        }

         */

    }
}

/* GRAVEYARD

fun addCalEvent(cId: Int, cTitle: String) {
        val calId = cId.toLong()
        val values = ContentValues().apply {
            put(CalendarContract.Events.TITLE, cTitle)
            put(CalendarContract.Events.CALENDAR_ID, calId)
        }

        contentResolver.insert(CalendarContract.Events.CONTENT_URI, values)
    }

fun checkAndRequestCalendarPermissions() {
        val readPermission = ContextCompat.checkSelfPermission(this@CalendarActivity, Manifest.permission.READ_CALENDAR)
        val writePermission = ContextCompat.checkSelfPermission(this@CalendarActivity, Manifest.permission.WRITE_CALENDAR)

        if (readPermission != PackageManager.PERMISSION_GRANTED || writePermission != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this@CalendarActivity, arrayOf(
                    Manifest.permission.READ_CALENDAR,
                    Manifest.permission.WRITE_CALENDAR),
                    CALENDAR_PERMISSION_REQUEST_CODE
                )
        } else {
            Toast.makeText(this, "Calendar permissions already granted", Toast.LENGTH_SHORT).show()
            Log.i("CS3680", "Calendar permissions already granted")

            binging = ActivityCalendarBinding.inflate(layoutInflater)
            setContentView(binging.root)
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }

            binging.calendarView.setOnDateChangeListener {_, year, month, day ->
                val date = ("%02d".format(day) + "-"
                        + "%02d".format(month+1) + "-" + year)
                binging.selectdate.text = date
            }

            val cList = intent.getSerializableExtra("taskList") as? toDoManager<toDoItem>
            for(task in cList?.taskList!!) {
                addCalEvent(task.itID, task.itemName)
            }
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if(grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
        }
    }
 */