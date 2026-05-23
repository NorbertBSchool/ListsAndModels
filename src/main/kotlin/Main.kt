package org.example

import com.formdev.flatlaf.FlatDarkLaf
import org.example.controller.TaskController
import org.example.model.TaskDao
import org.example.model.TaskModel
import org.example.view.TaskView
import java.awt.Color
import javax.swing.SwingUtilities
import javax.swing.UIManager

fun main() {
    UIManager.put("TextComponent.arc", 15);
    UIManager.put("Button.background", Color(80, 140, 255))
    UIManager.put("Button.foreground", Color.WHITE)
    UIManager.put("Button.hoverBackground", Color(100, 160, 255))
    UIManager.put("Button.pressedBackground", Color(60, 120, 220))

    FlatDarkLaf.setup()

    SwingUtilities.invokeLater {
        val dao = TaskDao()
        val model = TaskModel(dao)
        val view = TaskView()
        TaskController(model, view)
        view.isVisible = true
    }
}
