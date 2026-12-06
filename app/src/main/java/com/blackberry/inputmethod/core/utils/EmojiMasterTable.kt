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

import android.annotation.TargetApi
import android.content.Context
import android.graphics.Paint
import android.os.Build

import com.blackberry.inputmethod.core.Constants
import com.blackberry.keyboard.R

import com.blackberry.inputmethod.core.utils.StringUtils.cssToListValue
import com.blackberry.inputmethod.core.utils.StringUtils.cssToStrValue
import com.blackberry.inputmethod.keyboard.internal.KeySpec
import com.blackberry.inputmethod.keyboard.internal.KeyboardIconsSet
import com.blackberry.inputmethod.keyboard.internal.MoreKeySpec
import java.util.Locale

import com.blackberry.inputmethod.keyboard.emoji.EmojiCategoryEnum
import com.blackberry.inputmethod.keyboard.emoji.EmojiSubCategoryEnum
import com.blackberry.inputmethod.core.utils.EmojiUtils.isEmojiRenderable
import com.google.common.collect.ImmutableSortedSet

class EmojiMasterTable {
    // EmojiInfo Class
    class EmojiInfo(
        var unicode: String,
        var category: EmojiCategoryEnum,
        var subcategory: EmojiSubCategoryEnum,
        var parent: String
    ) {
        var children = ArrayList<String>()
        fun addChildren(children: ArrayList<String>) {
            this.children.addAll(children)
        }

        fun addChild(child: String) {
            this.children.add(child)
        }
    }

    // Static Elements
    companion object {
        // returns a template function with the given criteria about the attribute
        @JvmStatic fun f_unicode(criteria: String) =
                { x: EmojiInfo -> x.unicode == criteria }
        @JvmStatic fun f_category(criteria: EmojiCategoryEnum) =
                { x: EmojiInfo -> x.category == criteria }
        @JvmStatic fun f_subcategory(criteria: EmojiSubCategoryEnum) =
                { x: EmojiInfo -> x.subcategory == criteria }
        @JvmStatic fun f_parent(criteria: String) =
                { x: EmojiInfo -> x.parent == criteria }
        @JvmStatic fun f_hasChildren(criteria: String) =
                { x: EmojiInfo -> x.children.contains(criteria) }

        @JvmStatic val MasterTable = HashMap<String, EmojiInfo>()

        // provide a mapping of no variation modifiers to the correct emoji entry, since unicode semantics
        // are not strict about this....
        @JvmStatic var noVariation = HashMap<String, String>()

        private var isMarshmellow = false

        private var isLollipop = false

        // Powermock is unable to mock functions with Kotlin data type at the moment....
        // This variable is provided to mock the behaviour of supported function....
        private var SDK_TEST_FLAG = false

        internal val missingEmoji = ImmutableSortedSet.of(
                "\uD83D\uDE4B",
                "\uD83D\uDC6E",
                "\uD83D\uDD75",
                "\uD83D\uDC82",
                "\uD83D\uDC73",
                "\uD83D\uDC77",
                "\uD83D\uDC71",
                "\uD83D\uDE4D",
                "\uD83D\uDE4E",
                "\uD83D\uDE45",
                "\uD83D\uDE46",
                "\uD83D\uDC81",
                "\uD83D\uDE47",
                "\uD83D\uDC86",
                "\uD83D\uDC87",
                "\uD83D\uDEB6",
                "\uD83C\uDFC3",
                "\uD83D\uDC6F",
                "\uD83D\uDD74",
                "\uD83D\uDDE3",
                "\uD83C\uDFCC",
                "\uD83C\uDFC4",
                "\uD83D\uDEA3",
                "\uD83C\uDFCA",
                "\u26F9\uD83C",
                "\uD83C\uDFCB",
                "\uD83D\uDEB4",
                "\uD83D\uDEB5",
                "\uD83C\uDFCE",
                "\uD83C\uDFCD",
                "\uD83D\uDC41",
                "\uD83D\uDECD",
                "\uD83D\uDD77",
                "\uD83D\uDD78",
                "\uD83C\uDFD5",
                "\uD83C\uDFD6",
                "\uD83C\uDFDC",
                "\uD83C\uDFDD",
                "\uD83C\uDFDF")

        /**
         * Initialize the table, must be call before use or otherwise the table is empty.
         */
        @JvmStatic
        fun initTable(context: Context) {
            // create HashMap from resources, where each of attribute is stored in a string-array
            val r = context.resources
            val infoCategory = cssToStrValue(r.getStringArray(R.array.emoji_category), false)
            val infoSubcategory = cssToStrValue(r.getStringArray(R.array.emoji_subcategory), false)
            val infoChildren = cssToListValue(r.getStringArray(R.array.emoji_has_modifier), true)
            val infoParent = cssToStrValue(r.getStringArray(R.array.emoji_parent), true)

            val keys = infoCategory.keys

            // create entries to the master table based on the key.
            keys.forEach { key: String ->
                // only include supported keys. not sure if not supported keys are useful.
                // will be different once we added EmojiCompat.
                if (Build.VERSION.SDK_INT > Build.VERSION_CODES.M) {
                    if (supported(key)) {
                        initializeTable(infoCategory, infoSubcategory,
                                infoParent, infoChildren, key)
                    }
                } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP &&
                        Build.VERSION.SDK_INT <= Build.VERSION_CODES.LOLLIPOP_MR1) {
                    isLollipop = true
                    if (supportedLollipopBelow(key)) {
                        initializeTable(infoCategory, infoSubcategory,
                                infoParent, infoChildren, key)
                    }
                } else if (Build.VERSION.SDK_INT == Build.VERSION_CODES.M) {
                    isMarshmellow = true
                    missingEmoji.forEach { missingKey: String ->
                        if (key.contains(missingKey) || supported(key)) {
                            initializeTable(infoCategory, infoSubcategory,
                                    infoParent, infoChildren, key)
                        }
                    }
                }
            }
            // Adding emoticons:
            val emoticon = r.getStringArray(R.array.emoticons)

            emoticon.forEach {
                val category = EmojiCategoryEnum.EMOTICON
                val subcategory = EmojiSubCategoryEnum.EMOTICON
                val parent = "\u0000"
                val children = arrayListOf<String>()

                var info = EmojiInfo(it, category, subcategory, parent)
                info.addChildren(children)
                MasterTable[it] = info
            }
        }

        @JvmStatic
        fun initializeTable(
            infoCategory: HashMap<String, String>,
            infoSubcategory: HashMap<String, String>,
            infoParent: HashMap<String, String>,
            infoChildren: HashMap<String, ArrayList<String>>,
            key: String
        ) {
            val category = EmojiCategoryEnum.fromString(infoCategory[key]!!)
            val subcategory = EmojiSubCategoryEnum.fromString(infoSubcategory[key]!!)
            val parent = infoParent[key]!!

            var info = EmojiInfo(key, category!!, subcategory!!, parent)
            if (isLollipop) {
                infoChildren[key]!!.forEach { childKey: String ->
                    if (supportedLollipopBelow(childKey)) {
                        info.addChild(childKey)
                    }
                }
            } else {
                infoChildren[key]!!.forEach { childKey: String ->
                    if (supported(childKey)) {
                        info.addChild(childKey)
                    }
                }
            }
            MasterTable[key] = info
            noVariation[key.replace("\uFE0F", "")] = key

            if (isMarshmellow) {
                missingEmoji.forEach { missingKey: String ->
                    if (key.contains(missingKey)) {
                        var newKey = key.substring(0, 3)
                        MasterTable.remove(key)
                        var info = EmojiInfo(newKey, category, subcategory, parent)
                        MasterTable[newKey] = info
                    }
                }
            }
            // Remove gender modifier, so we can delete some injected emojis and
            // able to identifies these codepoint
            if (key.contains("\u200d\u2640\uFE0F")) {
                noVariation[key.replace("\uFE0F", "")
                        .replace("\u200d\u2640", "")] = key
            }
        }

        @JvmStatic
        fun getGroupedSortedKeys(): EmojiList {
            // primary keys has no parents
            val primaryKeys = filterKey(listOf(f_parent("\u0000")))

            // Returning a Map of every emoji category and a list of primary emoji in
            // grouped (by subcategory) and sorted (by unicode value) order
            return EmojiCategoryEnum.values().map {
                val filterCategory = filterKey(listOf(f_category(it)), primaryKeys)
                val sorted = filterCategory.values.toList().sortedBy { it.unicode }
                val grouped = sorted.groupBy {
                    it.subcategory
                }.toSortedMap().values.flatten()
                it to grouped.map { it.unicode }
            }.toMap()
        }

        @JvmStatic
        fun initTable(context: Context, sdkTest: Boolean) {
            SDK_TEST_FLAG = sdkTest
            initTable(context)
        }

        /**
         * Filter a table of (unicode, EmojiInfo) satisfying the input Criteria.
         * Criteria are specified in a sequence of boolean functions, ordered from left to right
         *
         * Each function takes an EmojiInfo class and returns a boolean value.
         * An example would be the following, which includes everything but the classical smiley face
         *
         *      fun unicodeEquals(x:EmojiInfo) = { x.unicode != "\uD83D\uDE00" }
         *
         * The class provide methods to generate some common functions (In the static
         * fields/functions block), you could construct your own if needed.
         *
         * @param pipeline List of function that contains sequence of filtering function
         * @param table the input table to filter from, will be the default master table if
         *              leave blanked.
         * @return HashMap that contains all the filtered entries
         */
        @JvmStatic
        fun filterKey(pipeline: List<Criteria>, table: ETable = MasterTable): ETable =
                pipeline.fold(table,
                        { query: Map<String, EmojiInfo>, f: (EmojiInfo) -> Boolean ->
                            query.filter { f(it.value) }
                        }
                )

        /**
         * A function stolen from Google IME. Which uses some heuristic to determine if a given
         * Emoji codepoint is renderable with the current device.
         *
         * Called only once, the result will store in the table.
         */
        @TargetApi(Build.VERSION_CODES.M)
        @JvmStatic
        fun supported(str: String): Boolean {
            if (SDK_TEST_FLAG) {
                return true
            }
            return try {
                Paint().hasGlyph(str)
            } catch (e: NoSuchMethodError) {
                // use the older code....remove it when we no longer supports 23..
                EmojiTable.SUPPORTED_BY_ANDROID.contains(str)
            }
        }

        /**
         * Checker of whether the given string is renderable as a single glyph on
         * the current device or not.
         * Versions from Android L and below do not support the built in function -
         * {@link android.graphics.Paint#hasGlyph(String)}
         * This emulates {@link android.graphics.Paint#hasGlyph(String)} by comparing the
         * measured width and rendered bitmap of the given string with those of Unicode Noncharacter
         * code point
         */
        @TargetApi(Build.VERSION_CODES.LOLLIPOP)
        @JvmStatic
        fun supportedLollipopBelow(str: String): Boolean {
            if (SDK_TEST_FLAG) {
                return true
            }
            return try {
                isEmojiRenderable(str)
            } catch (e: NoSuchMethodError) {
                EmojiTable.SUPPORTED_BY_ANDROID.contains(str)
            }
        }

        /**
         * Check if the input string is a valid emoji in our set. Only Match Renderable emojis.
         * Also, filter any variation modifers in the sequence to make sure that we are detecting
         * emojis provided by lazy people/app before the match
         */
        @JvmStatic
        fun noVariationMatching(emoji: String) =
                noVariation[emoji.replace("\uFE0F", "")]

        /**
         * Reduce memory usage when the table is not needed...
         * if you ever need to call this function...
         */
        @JvmStatic
        fun clearTable() {
            MasterTable.clear()
            noVariation.clear()
        }

        @JvmStatic
        fun createMoreKeySpec(keyStr: String, locale: Locale): Array<MoreKeySpec> {
            val emoji = MasterTable[keyStr]
            return if (emoji == null) {
                arrayOf() // empty array
            } else {
                val emojiMoreKeys = emoji.children + emoji.unicode
                emojiMoreKeys.map {
                    MoreKeySpec(it, false, locale)
                }.toTypedArray()
            }
        }

        @JvmStatic
        fun createKeySpec(keyStr: String): KeySpec? {
            val emoji = MasterTable[keyStr]
            return if (emoji == null) {
                null
            } else {
                KeySpec(emoji.unicode, KeyboardIconsSet.ICON_UNDEFINED,
                        Constants.CODE_OUTPUT_TEXT, emoji.unicode)
            }
        }
    }
}

typealias ETable = Map<String, EmojiMasterTable.EmojiInfo>
typealias Criteria = (EmojiMasterTable.EmojiInfo) -> Boolean
typealias EmojiList = Map<EmojiCategoryEnum, List<String>>
