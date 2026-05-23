package org.example.view

import javax.swing.*
import java.awt.*

class TaskView : JFrame("Task Manager") {

    val searchField = JTextField()
    val taskField = JTextField()
    val priorityCombo = JComboBox(arrayOf("High", "Medium", "Low"))
    val addButton = JButton("➕ Add")
    val toggleButton = JButton("✔ / ○ Change status")
    val deleteButton = JButton("❌ Delete")
    val counterLabel = JLabel("Tasks: 0")

    val listModel = DefaultListModel<String>()
    val taskList = JList(listModel)

    init {
        defaultCloseOperation = EXIT_ON_CLOSE
        setSize(450, 400)
        setLocationRelativeTo(null)

        addButton.putClientProperty("JButton.buttonType", "roundRect")
        toggleButton.putClientProperty("JButton.buttonType", "roundRect")
        deleteButton.putClientProperty("JButton.buttonType", "roundRect")
        searchField.putClientProperty("JTextField.placeholderText", "Search tasks...")

        layout = BorderLayout(10, 10)

        val topPanel = JPanel(BorderLayout(5, 5))
        topPanel.border = BorderFactory.createEmptyBorder(10, 10, 0, 10)
        topPanel.add(searchField, BorderLayout.NORTH)

        val inputPanel = JPanel(BorderLayout(5, 5))
        inputPanel.add(taskField, BorderLayout.CENTER)
        inputPanel.add(addButton, BorderLayout.WEST)
        inputPanel.add(priorityCombo, BorderLayout.EAST)
        topPanel.add(inputPanel, BorderLayout.SOUTH)

        taskList.selectionMode = ListSelectionModel.SINGLE_SELECTION
        val scrollPane = JScrollPane(taskList)
        scrollPane.border = BorderFactory.createEmptyBorder(10, 10, 10, 10)

        val bottomPanel = JPanel(BorderLayout(10, 0))
        bottomPanel.border = BorderFactory.createEmptyBorder(0, 10, 10, 10)

        val buttonPanel = JPanel(FlowLayout(FlowLayout.CENTER, 10, 0))
        buttonPanel.add(toggleButton)
        buttonPanel.add(deleteButton)

        bottomPanel.add(buttonPanel, BorderLayout.CENTER)
        bottomPanel.add(counterLabel, BorderLayout.EAST)

        add(topPanel, BorderLayout.NORTH)
        add(scrollPane, BorderLayout.CENTER)
        add(bottomPanel, BorderLayout.SOUTH)
    }
}
