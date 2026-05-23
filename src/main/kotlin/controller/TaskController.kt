package org.example.controller

import org.example.model.TaskModel
import org.example.view.TaskView
import java.awt.event.MouseAdapter
import java.awt.event.MouseEvent
import javax.swing.JOptionPane
import javax.swing.event.DocumentEvent
import javax.swing.event.DocumentListener

class TaskController(
    private val model: TaskModel,
    private val view: TaskView
) {

    init {
        view.addButton.addActionListener { addTask() }
        view.toggleButton.addActionListener { toggleTask() }
        view.deleteButton.addActionListener { deleteTask() }

        view.taskList.addMouseListener(object : MouseAdapter() {
            override fun mouseClicked(e: MouseEvent) {
                if (e.clickCount == 2 && e.button == MouseEvent.BUTTON1) {
                    val index = view.taskList.locationToIndex(e.point)

                    if (index >= 0 && view.taskList.getCellBounds(index, index).contains(e.point)) {
                        deleteTask()
                    }
                }
            }
        })

        view.searchField.document.addDocumentListener(object : DocumentListener {
            override fun insertUpdate(e: DocumentEvent) { filterTasks() }
            override fun removeUpdate(e: DocumentEvent) { filterTasks() }
            override fun changedUpdate(e: DocumentEvent) { filterTasks() }
        })

        refresh()
    }

    private fun addTask() {
        val text = view.taskField.text.trim()

        if (text.isEmpty()) {
            showError("Task name cannot be empty!")
            return
        }

        val priority = view.priorityCombo.selectedItem as String
        model.addTask(text, priority)
        refresh()
        view.taskField.text = ""
    }

    private fun toggleTask() {
        val index = view.taskList.selectedIndex
        if (index == -1) {
            showWarning("Select task")
            return
        }

        val task = getFilteredTasks()[index]
        model.toggleTask(task)
        refresh()
    }

    private fun deleteTask() {
        val index = view.taskList.selectedIndex
        if (index == -1) {
            showWarning("Select task")
            return
        }

        val task = getFilteredTasks()[index]

        val confirm = JOptionPane.showConfirmDialog(
            view,
            "Delete task?",
            "Confirmation",
            JOptionPane.YES_NO_OPTION
        )

        if (confirm == JOptionPane.YES_OPTION) {
            model.removeTask(task)
            refresh()
        }
    }

    private fun refresh() {
        val query = view.searchField.text.trim()
        val tasks = model.getTasks()

        view.listModel.clear()

        val filtered = if (query.isEmpty()) {
            tasks
        } else {
            tasks.filter { it.title.contains(query, ignoreCase = true) }
        }

        filtered.forEach {
            view.listModel.addElement(it.toString())
        }

        updateCounter()
    }

    private fun filterTasks() {
        refresh()
    }

    private fun getFilteredTasks(): List<org.example.model.Task> {
        val query = view.searchField.text.trim()
        val tasks = model.getTasks()

        return if (query.isEmpty()) {
            tasks
        } else {
            tasks.filter { it.title.contains(query, ignoreCase = true) }
        }
    }

    private fun updateCounter() {
        view.counterLabel.text = "Tasks: ${view.listModel.getSize()}"
    }

    private fun showError(msg: String) {
        JOptionPane.showMessageDialog(view, msg, "Error", JOptionPane.ERROR_MESSAGE)
    }

    private fun showWarning(msg: String) {
        JOptionPane.showMessageDialog(view, msg, "Warning!", JOptionPane.WARNING_MESSAGE)
    }
}
