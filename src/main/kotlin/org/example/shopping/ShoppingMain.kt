package org.example.shopping

import com.formdev.flatlaf.FlatDarkLaf
import java.awt.Color
import javax.swing.SwingUtilities
import javax.swing.UIManager

fun main() {
    UIManager.put("TextComponent.arc", 15)
    UIManager.put("Button.background", Color(80, 140, 255))
    UIManager.put("Button.foreground", Color.WHITE)
    UIManager.put("Button.hoverBackground", Color(100, 160, 255))
    UIManager.put("Button.pressedBackground", Color(60, 120, 220))

    FlatDarkLaf.setup()

    SwingUtilities.invokeLater {
        val view = ShoppingView()
        ShoppingController(view)
        view.isVisible = true
    }
}
