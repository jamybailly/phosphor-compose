package com.jamybailly.phosphor.showcase

import androidx.compose.ui.platform.ClipEntry

/** Clipboard entry holding [text] as plain text; Compose has no common constructor for it. */
expect fun plainTextClipEntry(text: String): ClipEntry
