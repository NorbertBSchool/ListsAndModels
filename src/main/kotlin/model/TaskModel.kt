package org.example.model

class TaskModel(private val dao: TaskDao) {

    fun getTasks(): List<Task> = dao.getAll()

    fun addTask(title: String, priority: String) = dao.insert(title, priority)

    fun toggleTask(task: Task) =
        dao.toggle(task.id, !task.completed)

    fun removeTask(task: Task) =
        dao.delete(task.id)
}
