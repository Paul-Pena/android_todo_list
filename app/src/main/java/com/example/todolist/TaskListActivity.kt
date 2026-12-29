package com.example.todolist

import android.annotation.SuppressLint
import android.content.Intent
import android.icu.text.DateFormat
import android.icu.text.SimpleDateFormat
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale

class TaskListActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")

    inner class RVAdapter(var manager: toDoManager<toDoItem>): RecyclerView.Adapter<RVAdapter.ItemHolder>() {
        inner class ItemHolder(itemView: View): RecyclerView.ViewHolder(itemView),
            View.OnClickListener {
            var itemCard: CardView
            var itemTextView: TextView = itemView.findViewById(R.id.taskName)
            var delbtn: Button = itemView.findViewById(R.id.delBtn)
            var edbtn: Button = itemView.findViewById(R.id.edbtn)
            var index: Int = 0

            init {
                itemCard = itemView as CardView
                delbtn.setOnClickListener(this)
            }

            fun doClick() {
                Log.i("CS3680", "Clicked on item ${manager.getTaskByPos(index).itemName}")
                val intent = Intent(this@TaskListActivity, DetailActivity::class.java)
                intent.putExtra("taskItem", manager.getTaskByPos(index))
                startActivity(intent)
            }

            fun edClick() {
                Log.i("CS3680", "Edit Button at ${adapterPosition} clicked")
                var editTask = manager.getTaskByPos(index)

                val builder = AlertDialog.Builder(this@TaskListActivity)
                val inflater = layoutInflater
                val editDialogLayout = inflater.inflate(R.layout.edit_task_layout, null)

                var editTaskName = editDialogLayout.findViewById<EditText>(R.id.editTaskName_et)
                var editTaskPrio = editDialogLayout.findViewById<EditText>(R.id.editTaskPrio_et)
                var editTaskStat = editDialogLayout.findViewById<EditText>(R.id.editTaskStat_et)
                var editTaskDate = editDialogLayout.findViewById<EditText>(R.id.editTaskDate_et)

                with(builder) {
                    setTitle("Edit Task Info")
                    setPositiveButton("OK"){dialog, which ->
                        Log.i("CS3680", "Okay buton for edit task was clicked")
                        if(editTaskName.text.isNotEmpty()) {
                            editTask.itemName = editTaskName?.text.toString()
                        }
                        if(editTaskPrio.text.isNotEmpty()) {
                            editTask.priority = editTaskPrio?.text.toString()
                        }
                        if(editTaskStat.text.isNotEmpty()) {
                            editTask.taskStat = editTaskStat?.text.toString()
                        }
                        if(editTaskDate.text.isNotEmpty()) {
                            editTask.dueDate = editTaskDate?.text.toString()
                        }

                        notifyItemChanged(index)
                    }
                    setNegativeButton("Cancel"){dialog, which ->
                        Log.i("CS3680", "Cancel button for edit task was clicked")
                    }
                    setView(editDialogLayout)
                    show()
                }
            }

            override fun onClick(p0: View?) {
                Log.i("CS3680", "Delete button at ${adapterPosition} clicked")
                manager.deleteTaskByPos(adapterPosition)
                notifyItemRemoved(adapterPosition)
            }

        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemHolder {
            val v: View = LayoutInflater.from(parent.context)
                .inflate(R.layout.task_layout, parent, false)
            val holder = ItemHolder(v)
            v.setOnClickListener {holder.doClick()}
            holder.delbtn.setOnClickListener {holder.onClick(v)}
            holder.edbtn.setOnClickListener { holder.edClick() }
            return holder
        }

        override fun onBindViewHolder(holder: ItemHolder, position: Int) {
            val item = manager.getTaskByPos(position)
            holder.itemTextView.text = item.itemName
            holder.index = position
        }

        override fun getItemCount(): Int {
            return manager.taskList.size
        }
    }

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        lateinit var taskRecycler: RecyclerView
        lateinit var toDoAdapter: RVAdapter

        lateinit var addBtn: Button

        var todoList = toDoManager<toDoItem>()

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_task_list)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val toDoData = """
        Wash car;Medium;2025-10-16;Complete;1
        Organize tools;Medium;2025-11-16;Complete;2
        Buy groceries;High;2025-12-13;In-Progress;3
        Do the laundry;Medium;2025-12-14;In-Progress;4
        Rotate car tires;High;2025-12-01;In-Progress;5
        Camping trip;Medium;2025-09-20;Complete;6
        Build a model kit;Low;2025-10-08;Incomplete;7
        Fix hinges on bedroom door;High;2025-09-12;Complete;8
        End of summer BBQ;Medium;2025-09-21;Complete;9
        Clean dust from computer;Low;2025-10-17;Incomplete;10
        Cooking class;Medium;2025-09-13;Complete;11
        Movie Party;Low;2025-10-31;Complete;12
        """
        val toDoL = toDoData.trim().split('\n')
        for (line in toDoL) {
            val toDo = toDoItem(line.trim().split(';')[0], line.trim().split(';')[1], line.trim().split(';')[2], line.trim().split(';')[3], line.trim().split(';')[4].toInt())

            // Adds the toDoItem to a list.
            todoList.addTask(toDo)
        }

        taskRecycler = findViewById(R.id.task_recycler)
        taskRecycler.layoutManager = LinearLayoutManager(this@TaskListActivity)

        toDoAdapter = RVAdapter(todoList)
        taskRecycler.adapter = toDoAdapter

        addBtn = findViewById(R.id.addbtn_v2)
        addBtn.setOnClickListener { addClick(todoList, toDoAdapter) }
    }

    fun addClick(currList: toDoManager<toDoItem>, adapter: RVAdapter) {
        Log.i("CS3680", "add button was clicked")
        var tName = "New Task"
        var tPrio = "Low"
        var tDate = "2025-01-01"

        val builder = AlertDialog.Builder(this@TaskListActivity)
        val inflater = layoutInflater
        val addDialogLayout = inflater.inflate(R.layout.add_task_layout, null)

        var newTaskName = addDialogLayout.findViewById<EditText>(R.id.newtaskname)
        var newTaskPrio = addDialogLayout.findViewById<EditText>(R.id.newtaskprio)
        var newTaskDate = addDialogLayout.findViewById<EditText>(R.id.newtaskdate)

        with(builder) {
            setTitle("Enter new task info")
            setPositiveButton("OK"){ dialog, which ->
                Log.i("CS3680", "Okay button for add task clicked")
                if(newTaskName.text.isNotEmpty()) {
                    tName = newTaskName.text.toString()
                }
                if(newTaskPrio.text.isNotEmpty()) {
                    tPrio = newTaskPrio.text.toString()
                }
                if(newTaskDate.text.isNotEmpty()) {
                    tDate = newTaskDate.text.toString()
                }

                var tStat = "In-progress"
                var newId = 0
                val dateFormat: DateFormat = SimpleDateFormat(
                    "yyyy-mm-dd",
                    Locale.getDefault()
                )

                if(currList.taskList.size == 0) {
                    currList.taskList.size+1
                } else if(newId <= currList.taskList.size) {
                    newId = currList.taskList[currList.taskList.size-1].itID+1
                } else {
                    newId = currList.taskList[currList.taskList.size-1].itID+1
                }

                val newTask = toDoItem(tName, tPrio, tDate, tStat, newId)
                currList.addTask(newTask)

                adapter.notifyItemInserted(currList.taskList.size-1)
            }
            setNegativeButton("Cancel"){ dialog, which ->
                Log.i("CS3680", "Cancel button for add task clicked")
            }
            setView(addDialogLayout)
            show()
        }
    }
}