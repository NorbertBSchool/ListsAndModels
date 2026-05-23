package org.example.model

import java.sql.Connection
import java.sql.DriverManager

class TaskDao {

    private val connection: Connection =
        DriverManager.getConnection("jdbc:sqlite:tasks.db")

    init {
        createTable()
    }

    private fun createTable() {
        val sql = """
            CREATE TABLE IF NOT EXISTS tasks (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                title TEXT NOT NULL,
                priority TEXT NOT NULL DEFAULT 'Medium',
                completed INTEGER NOT NULL
            )
        """.trimIndent()

        connection.createStatement().use {
            it.execute(sql)
        }
    }

    fun getAll(): List<Task> {
        val tasks = mutableListOf<Task>()
        val sql = "SELECT * FROM tasks"

        connection.prepareStatement(sql).use { stmt ->
            val rs = stmt.executeQuery()
            while (rs.next()) {
                tasks.add(
                    Task(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("priority"),
                        rs.getInt("completed") == 1
                    )
                )
            }
        }
        return tasks
    }

    fun insert(title: String, priority: String) {
        val sql = "INSERT INTO tasks(title, priority, completed) VALUES (?, ?, 0)"
        connection.prepareStatement(sql).use {
            it.setString(1, title)
            it.setString(2, priority)
            it.executeUpdate()
        }
    }

    fun toggle(id: Int, completed: Boolean) {
        val sql = "UPDATE tasks SET completed=? WHERE id=?"
        connection.prepareStatement(sql).use {
            it.setInt(1, if (completed) 1 else 0)
            it.setInt(2, id)
            it.executeUpdate()
        }
    }

    fun delete(id: Int) {
        val sql = "DELETE FROM tasks WHERE id=?"
        connection.prepareStatement(sql).use {
            it.setInt(1, id)
            it.executeUpdate()
        }
    }
}
