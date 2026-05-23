package org.example.shopping

import java.awt.BorderLayout
import java.awt.FlowLayout
import javax.swing.*

class ShoppingView : JFrame("Dynamiczna Lista Zakupów") {

    val itemInput = JTextField()
    val addButton = JButton("Dodaj")
    val deleteButton = JButton("Usuń zaznaczone")

    val listModel = DefaultListModel<String>()
    val itemsList = JList(listModel)

    init {
        defaultCloseOperation = EXIT_ON_CLOSE
        setSize(400, 300)
        setLocationRelativeTo(null)

        addButton.putClientProperty("JButton.buttonType", "roundRect")
        deleteButton.putClientProperty("JButton.buttonType", "roundRect")

        layout = BorderLayout(10, 10)

        val topPanel = JPanel(BorderLayout(5, 5))
        topPanel.border = BorderFactory.createEmptyBorder(10, 10, 0, 10)
        topPanel.add(itemInput, BorderLayout.CENTER)
        topPanel.add(addButton, BorderLayout.EAST)

        itemsList.selectionMode = ListSelectionModel.SINGLE_SELECTION
        val scrollPane = JScrollPane(itemsList)
        scrollPane.border = BorderFactory.createEmptyBorder(10, 10, 10, 10)

        val bottomPanel = JPanel(FlowLayout(FlowLayout.CENTER, 10, 5))
        bottomPanel.add(deleteButton)

        add(topPanel, BorderLayout.NORTH)
        add(scrollPane, BorderLayout.CENTER)
        add(bottomPanel, BorderLayout.SOUTH)
    }
}
