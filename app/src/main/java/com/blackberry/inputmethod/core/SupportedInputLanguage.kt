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

package com.blackberry.inputmethod.core

import android.content.Context
import com.blackberry.inputmethod.core.quicksubtypeswitcher.QuickSubtypeSwitchHandler
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils
import java.util.Locale
import java.util.Arrays
import kotlin.collections.ArrayList

/**
 * Singleton that keeps track of a complete list of supported languages by the IME.
 *
 * Combines EnabledSubtypeList and List of MutilangLocale for the correct List of enabled
 * Language and its supported Locales for the correct string output.
 *
 */
class SupportedInputLanguage {

    /**
     * A collection for language's display name
     * The first Locale in the list indicates the primary language
     */
    private val keyboardLanguageList = HashMap<String, String>()

    private val CODE_SEPARATOR = " - "
    private val SPACE_KEY_ICON = "!icon/space_key"

    // Used for testing
    constructor()

    constructor(context: Context) {
        populateLanguageList()
    }

    fun populateLanguageList() {
        // fetch all primary languages from enabled subtype list.
        val subtypes = QuickSubtypeSwitchHandler.getEnabledInputMethodSubtypeList()
        val localeList = ArrayList<Locale>()

        subtypes.forEach {
            if (!it.isAuxiliary) {
                val locale = SubtypeLocaleUtils.getSubtypeLocale(it)
                val additionalLocales = SubtypeLocaleUtils.getAdditionalLocalesFromSubtype(it)

                localeList.add(locale)
                val displayName: String
                if (additionalLocales != null) {
                    localeList.addAll(additionalLocales)
                    displayName = localeList.fold("") {
                        str, each ->
                        str + CODE_SEPARATOR + each.language
                    }.substring(CODE_SEPARATOR.length)
                } else {
                    displayName = locale.getDisplayLanguage(locale)
                }

                keyboardLanguageList[Arrays.toString(localeList.toArray())] = displayName
                localeList.clear()
            }
        }
    }

    // Manually populates the locale for testing purposes.
    fun addLocaleList(localeList: List<Locale>) {
        val displayName: String
        if (localeList.size > 1) {
            displayName = localeList.fold("") {
                str, each ->
                str + CODE_SEPARATOR + each.language
            }.substring(CODE_SEPARATOR.length)
        } else {
            displayName = localeList[0].getDisplayLanguage(localeList[0])
        }

        keyboardLanguageList[Arrays.toString(localeList.toTypedArray())] = displayName
    }

    // Clear HashTable
    fun clearLocaleList() {
        keyboardLanguageList.clear()
    }

    fun getDisplayElement(locale: Locale, additionalLocales: Set<Locale>?): String {
        return if (keyboardLanguageList.keys.size <= 1 || SubtypeLocaleUtils.isNoLanguage(locale)) {
            SPACE_KEY_ICON
        } else {
            val langList = ArrayList<Locale>()
            langList.add(locale)
            if (additionalLocales != null) {
                langList.addAll(additionalLocales)
            }

            var ret = keyboardLanguageList[Arrays.toString(langList.toArray())]
            if (ret != null) {
                ret.toString()
            } else {
                SPACE_KEY_ICON
            }
        }
    }
}
