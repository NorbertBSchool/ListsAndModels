package org.example.shopping

import javax.swing.JOptionPane

class ShoppingController(private val view: ShoppingView) {

    init {
        view.addButton.addActionListener { addItem() }
        view.deleteButton.addActionListener { deleteItem() }
    }

    private fun addItem() {
        val text = view.itemInput.text.trim()

        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(
                view,
                "Nazwa produktu nie może być pusta!",
                "Ostrzeżenie",
                JOptionPane.WARNING_MESSAGE
            )
            return
        }

        view.listModel.addElement(text)
        view.itemInput.text = ""
    }

    private fun deleteItem() {
        val index = view.itemsList.selectedIndex

        if (index == -1) {
            JOptionPane.showMessageDialog(
                view,
                "Zaznacz element do usunięcia!",
                "Ostrzeżenie",
                JOptionPane.WARNING_MESSAGE
            )
            return
        }

        view.listModel.remove(index)
    }
}
