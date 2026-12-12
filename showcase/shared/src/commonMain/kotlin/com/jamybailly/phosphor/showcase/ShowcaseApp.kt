package com.jamybailly.phosphor.showcase

import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.rememberSliderState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.jamybailly.phosphor.PhosphorIcons
import com.jamybailly.phosphor.regular.Moon
import com.jamybailly.phosphor.regular.Sun
import kotlinx.coroutines.launch

/**
 * Browses every icon: search by name, pick a weight and a size, switch between light and dark. A click on an icon copies the
 * code that uses it, such as `PhosphorIcons.Regular.Star`.
 */
@Composable
fun ShowcaseApp(modifier: Modifier = Modifier) {
    // null follows the system until the user picks a theme.
    var darkChoice by rememberSaveable { mutableStateOf<Boolean?>(null) }
    val dark = darkChoice ?: isSystemInDarkTheme()
    MaterialTheme(colorScheme = if (dark) darkColorScheme() else lightColorScheme()) {
        Surface(modifier.fillMaxSize()) {
            val clipboard = LocalClipboard.current
            val scope = rememberCoroutineScope()
            val snackbar = remember { SnackbarHostState() }
            var query by rememberSaveable { mutableStateOf("") }
            var weight by rememberSaveable { mutableStateOf(Weight.Regular) }
            val sizeSlider = rememberSliderState(32f, 0, 16f..64f)
            val size = sizeSlider.value
            val icons = remember(query) { catalog.filter { it.name.contains(query.trim(), ignoreCase = true) } }
            Box(Modifier.fillMaxSize().safeDrawingPadding()) {
                Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Phosphor · ${icons.size} icons", style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
                        IconButton(onClick = { darkChoice = !dark }) {
                            Icon(
                                if (dark) PhosphorIcons.Regular.Sun else PhosphorIcons.Regular.Moon,
                                contentDescription = if (dark) "Switch to light theme" else "Switch to dark theme",
                            )
                        }
                    }
                    OutlinedTextField(
                        value = query,
                        onValueChange = { query = it },
                        label = { Text("Search") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Weight.entries.forEach { w ->
                            FilterChip(selected = w == weight, onClick = { weight = w }, label = { Text(w.name) })
                        }
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Size ${size.toInt()} dp", style = MaterialTheme.typography.labelLarge)
                        Slider(state = sizeSlider, onValueChange = { sizeSlider.value = it }, modifier = Modifier.padding(start = 12.dp))
                    }
                    LazyVerticalGrid(columns = GridCells.Adaptive(minSize = (size + 64).dp), modifier = Modifier.fillMaxSize()) {
                        items(icons, key = { it.name }) { icon ->
                            val code = usageCode(icon, weight)
                            Column(
                                Modifier
                                    .clickable(onClickLabel = "Copy $code") {
                                        // Separate coroutines: on iOS setClipEntry writes the pasteboard but may not return.
                                        scope.launch { clipboard.setClipEntry(plainTextClipEntry(code)) }
                                        scope.launch {
                                            snackbar.currentSnackbarData?.dismiss()
                                            snackbar.showSnackbar("Copied $code")
                                        }
                                    }.padding(8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                Icon(icon.image(weight), contentDescription = icon.name, modifier = Modifier.size(size.dp))
                                Spacer(Modifier.height(6.dp))
                                Text(
                                    icon.name,
                                    style = MaterialTheme.typography.labelSmall,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                }
                SnackbarHost(snackbar, Modifier.align(Alignment.BottomCenter))
            }
        }
    }
}
