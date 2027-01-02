# Dark mode tip

Name colours by their job, not by their look.
Then one screen works in both light and dark mode.

```kotlin
@Composable
fun AppTheme(content: @Composable () -> Unit) {
    val colors = if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme()
    MaterialTheme(colorScheme = colors, content = content)
}
```

Use it like this:

```kotlin
// Good: changes with the theme
Text("Hello", color = MaterialTheme.colorScheme.onSurface)

// Avoid: black text disappears on a dark screen
Text("Hello", color = Color.Black)
```

Quick check: turn dark mode on in the phone's settings and open every screen once.
