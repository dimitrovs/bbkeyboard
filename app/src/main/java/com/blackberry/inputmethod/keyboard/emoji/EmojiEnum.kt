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

package com.blackberry.inputmethod.keyboard.emoji

/* Enums created to express Emoji fields better ... than Strings */

enum class EmojiCategoryEnum(val category: String, val id: Int) {
    SMILEYS_PEOPLE("Smileys and People", 1),
    ANIMALS_NATURE("Animals and Nature", 2),
    FOOD_DRINK("Food and Drink", 3),
    TRAVEL_PLACES("Travel and Places", 4),
    ACTIVITIES("Activities", 5),
    OBJECTS("Objects", 6),
    SYMBOLS("Symbols", 7),
    FLAGS("Flags", 8),
    EMOTICON("Emoticon", 9);

    companion object {
        // creating map for reverse look up from string
        val map = EmojiCategoryEnum.values().associateBy(EmojiCategoryEnum::category)
        @JvmStatic fun fromString(category: String) = map[category]

        /**
         * reverse look up from category ID. null if it is not a category or recent category.
         */
        @JvmStatic
        fun fromID(id: Int): EmojiCategoryEnum? {
            if (id <= 0 || id > EmojiCategoryEnum.values().size) {
                return null
            }
            return EmojiCategoryEnum.values()[id - 1]
        }
    }
}

enum class EmojiSubCategoryEnum(val subcategory: String) {
    FACE_POSITIVE("face-positive"),
    FACE_NEUTRAL("face-neutral"),
    FACE_NEGATIVE("face-negative"),
    FACE_SICK("face-sick"),
    FACE_ROLE("face-role"),
    FACE_FANTASY("face-fantasy"),
    CAT_FACE("cat-face"),
    MONKEY_FACE("monkey-face"),
    PERSON("person"),
    PERSON_ROLE("person-role"),
    PERSON_FANTASY("person-fantasy"),
    PERSON_GESTURE("person-gesture"),
    PERSON_ACTIVITY("person-activity"),
    PERSON_SPORT("person-sport"),
    FAMILY("family"),
    BODY("body"),
    EMOTION("emotion"),
    CLOTHING("clothing"),
    ANIMAL_MAMMAL("animal-mammal"),
    ANIMAL_BIRD("animal-bird"),
    ANIMAL_AMPHIBIAN("animal-amphibian"),
    ANIMAL_REPTILE("animal-reptile"),
    ANIMAL_MARINE("animal-marine"),
    ANIMAL_BUG("animal-bug"),
    PLANT_FLOWER("plant-flower"),
    PLANT_OTHER("plant-other"),
    FOOD_FRUIT("food-fruit"),
    FOOD_VEGETABLE("food-vegetable"),
    FOOD_PREPARED("food-prepared"),
    FOOD_ASIAN("food-asian"),
    FOOD_SWEET("food-sweet"),
    DRINK("drink"),
    DISHWARE("dishware"),
    PLACE_MAP("place-map"),
    PLACE_GEOGRAPHIC("place-geographic"),
    PLACE_BUILDING("place-building"),
    PLACE_RELIGIOUS("place-religious"),
    PLACE_OTHER("place-other"),
    TRANSPORT_GROUND("transport-ground"),
    TRANSPORT_WATER("transport-water"),
    TRANSPORT_AIR("transport-air"),
    HOTEL("hotel"),
    TIME("time"),
    SKY_WEATHER("sky and weather"),
    EVENT("event"),
    AWARD_MEDAL("award-medal"),
    SPORT("sport"),
    GAME("game"),
    SOUND("sound"),
    MUSIC("music"),
    MUSICAL_INSTRUMENT("musical-instrument"),
    PHONE("phone"),
    COMPUTER("computer"),
    LIGHT_VIDEO("Light and Video"),
    BOOK_PAPER("book-paper"),
    MONEY("money"),
    MAIL("mail"),
    WRITING("writing"),
    OFFICE("office"),
    LOCK("lock"),
    TOOL("tool"),
    MEDICAL("medical"),
    OTHER_OBJECT("other-object"),
    TRANSPORT_SIGN("transport-sign"),
    WARNING("warning"),
    ARROW("arrow"),
    RELIGION("religion"),
    ZODIAC("zodiac"),
    AV_SYMBOL("av-symbol"),
    OTHER_SYMBOL("other-symbol"),
    KEYCAP("keycap"),
    ALPHANUM("alphanum"),
    GEOMETRIC("geometric"),
    FLAG("flag"),
    COUNTRY_FLAG("country-flag"),
    SUBDIVISION_FLAG("subdivision-flag"),
    EMOTICON("Emoticons");

    companion object {
        // creating map for reverse look up.
        val map = EmojiSubCategoryEnum.values().associateBy(EmojiSubCategoryEnum::subcategory)
        fun fromString(subcategory: String) = map[subcategory]
    }
}
