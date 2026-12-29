package com.example.todolist

import android.util.Log
import java.io.Serializable

class toDoItem(var itemName: String, var priority: String, var dueDate: String, var taskStat: String, var itID: Int) : Serializable{
    override public fun toString(): String {
        return "ID: ${itID}, Task name: ${itemName}, Priority: ${priority}, Completion Status: ${taskStat}, Must be finished on or before: ${dueDate}"
    }
}

class toDoManager<T>() : Serializable {
    var taskList = mutableListOf<T>()

    public fun addTask(newTask: T) {
        taskList.add(newTask)
    }

    // Return the task at the given position value
    public fun getTaskByPos(pos: Int): T {
        return taskList.get(pos)
    }

    // Return the task at the given id value
    public fun getTaskByID(id: Int): T? {
        var i = 1;
        while (i <= taskList.size) {
            if(i == id) {
                return taskList.get(i-1)
            }
            i++
        }
        return null
    }

    // Delete all items from the taskList
    public fun clearAll() {
        taskList.clear()
    }

    // Delete an item from the taskList at the given index
    public fun deleteTaskByPos(pos: Int) {
        Log.i("CS3680", "Removing task at index $pos}")
        taskList.removeAt(pos)
        Log.i("CS3680", "Removed task at index $pos}")
    }

    // Delete an item from the taskList at the given id value
    public fun deleteTaskByID(id: Int) {
        var i = 1;
        while (i <= taskList.size) {
            if(i == id) {
                Log.i("CS3680", "Removing task at ID $id}")
                taskList.removeAt(i-1)
                Log.i("CS3680", "Removed task at ID $id}")
                break
            }
            i++
        }
    }
}
