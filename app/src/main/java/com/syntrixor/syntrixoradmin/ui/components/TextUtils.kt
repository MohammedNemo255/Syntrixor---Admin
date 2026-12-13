package com.syntrixor.syntrixoradmin.ui.components

/** Keeps phone numbers / emails in left-to-right order when shown inside RTL (Arabic) screens. */
fun String.asLtr(): String = "\u202A$this\u202C"
