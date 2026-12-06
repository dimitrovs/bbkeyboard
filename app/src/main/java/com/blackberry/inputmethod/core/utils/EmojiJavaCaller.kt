/*
 * Copyright (C) 2018 BlackBerry Limited. All rights reserved.
 *
 * BlackBerry Limited does not grant any rights,
 * including the accompanying associated documentation,
 * (the Software) for any purpose whatsoever, including without limitation
 * any rights to copy, use or distribute the Software. Your rights to use the
 * Software shall be only as set forth in any separate license between you and
 * BlackBerry Limited.
 */

package com.blackberry.inputmethod.core.utils

// Provide static functions for java to call functions with Kotlin specific features
class EmojiJavaCaller private constructor() {
    companion object {
        @JvmStatic val longestString = EmojiMasterTable.MasterTable.keys.map { it.length }.maxOrNull()

        /* Set difference for single code point. (OLD - (NEW and OLD))
           the set difference contains the skin tone and variation modifiers
           Set difference NEW-(NEW and OLD) are the set of new emoji since Nougat, which
           looks like it wasn't updated properly.
        */
        private val modifiers = setOf(
                "\u25e9", /* This is not an emoji but appeared in the old resources...*/
                "\uFE0F",
                "\uD83C\uDFFB", "\uD83C\uDFFC", "\uD83C\uDFFD", "\uD83C\uDFFE", "\uD83C\uDFFF"
        )

        @JvmStatic
        fun isEmojiCodePoint(emoji: String): Boolean {
            if (modifiers.contains(emoji)) {
                return true
            }
            // ignore the variation modifiers for both input and table
            return EmojiMasterTable.noVariationMatching(emoji) != null
        }
    }
}
