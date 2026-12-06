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

package com.blackberry.inputmethod.keyboard

import android.content.Context
import android.content.SharedPreferences

import com.blackberry.inputmethod.keyboard.emoji.EmojiCategoryEnum
import com.blackberry.inputmethod.core.utils.EmojiMasterTable
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils
import com.blackberry.inputmethod.keyboard.emoji.DynamicGridKeyboard
import com.blackberry.keyboard.R
import java.util.Locale
import kotlin.collections.ArrayList

class EmojiKeyboardBuilder (
    var context: Context,
    var pref: SharedPreferences,
    var keyboardLayoutSet: KeyboardLayoutSet,
    var supportedPrimaryKeys: Map<EmojiCategoryEnum, List<String>>
) {
    private val TEMPLATE_KEY_CODE = 0x30

    private val templateLayoutID = KeyboardId.ELEMENT_EMOJI_RECENTS
    private val template: Keyboard
    private val locale: Locale
    private val maxKeyCount: Int

    private val templatedKey: Key

    init {
        val params = keyboardLayoutSet.getmParams()

        locale = SubtypeLocaleUtils.getSubtypeLocale(params.mSubtype)

        maxKeyCount = context.resources
                .getInteger(R.integer.config_emoji_keyboard_max_page_key_count)

        template = keyboardLayoutSet.getKeyboard(templateLayoutID)
        templatedKey = template.getKey(TEMPLATE_KEY_CODE)
    }

    fun getKeyboard(category: EmojiCategoryEnum): List<DynamicGridKeyboard> {
        val keyinfo = supportedPrimaryKeys[category]
        val list = ArrayList<Key> ()

        // building the keys from key template
        keyinfo!!.forEach {
            val keySpec = EmojiMasterTable.createKeySpec(it)
            val moreKeySpec = EmojiMasterTable.createMoreKeySpec(it, locale)

            val key = Key(templatedKey, keySpec, moreKeySpec)
            list.add(key)
        }

        val keyboardPages = sortKeysIntoPages(list, maxKeyCount)

        return keyboardPages.map {
            val tempKeyboard = DynamicGridKeyboard(pref, template, maxKeyCount, category.id, locale)
            if (it.isNotEmpty()) {
                it.forEach { it2: Key? ->
                    tempKeyboard.addKeyLast(it2)
                }
            }
            tempKeyboard
        }
    }

    private fun sortKeysIntoPages(inKeys: List<Key>, maxKeyCount: Int): Array<Array<Key?>> {
        val keys = ArrayList(inKeys)
        val pageCount = (keys.size - 1) / maxKeyCount + 1
        val retval = Array<Array<Key?>>(pageCount) { arrayOfNulls(maxKeyCount) }
        for (i in keys.indices) {
            retval[i / maxKeyCount][i % maxKeyCount] = keys[i]
        }
        return retval
    }

    public fun getLocale() = locale
}
