package org.example.model

data class Task(
    val id: Int,
    val title: String,
    val priority: String = "Medium",
    var completed: Boolean = false
) {
    override fun toString(): String {
        val icon = when (priority) {
            "High" -> "🔴"
            "Low" -> "🟢"
            else -> "🟡"
        }
        val status = if (completed) "✔" else "○"
        return "$icon $status $title"
    }
}

