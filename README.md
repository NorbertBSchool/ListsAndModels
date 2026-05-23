# Lists and Models

## Dynamic Shopping List
Standalone app demonstrating `DefaultListModel` usage with FlatLaf dark theme. Users can add and remove shopping items with input validation via `JOptionPane`.

## To Do list
MVC task manager with SQLite persistence. Additional features beyond the base requirements:
- `JLabel` updated after every add/delete/toggle via `updateCounter()` method
- `MouseAdapter` removes tasks on double-click
- `DocumentListener` filters the list in real-time by title (additional)
- `JComboBox` with three levels (🔴 High / 🟡 Medium / 🟢 Low) stored in SQLite (additional)
