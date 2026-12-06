package com.blackberry.inputmethod.keyboard.emoji;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.Pair;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.utils.EmojiMasterTable;
import com.blackberry.inputmethod.keyboard.EmojiKeyboardBuilder;
import com.blackberry.inputmethod.keyboard.KeyboardLayoutSet;
import com.blackberry.keyboard.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.emoji.b */
/* JADX INFO: loaded from: classes.dex */
final class EmojiCategory {

    /* JADX INFO: renamed from: a */
    private static final String f5404a = "b";

    /* JADX INFO: renamed from: b */
    private static final String[] sCategoryName = {"Recents", EmojiCategoryEnum.SMILEYS_PEOPLE.getCategory(), EmojiCategoryEnum.ANIMALS_NATURE.getCategory(), EmojiCategoryEnum.FOOD_DRINK.getCategory(), EmojiCategoryEnum.TRAVEL_PLACES.getCategory(), EmojiCategoryEnum.ACTIVITIES.getCategory(), EmojiCategoryEnum.OBJECTS.getCategory(), EmojiCategoryEnum.SYMBOLS.getCategory(), EmojiCategoryEnum.FLAGS.getCategory(), EmojiCategoryEnum.EMOTICON.getCategory()};

    /* JADX INFO: renamed from: c */
    private static final int[] f5406c = {16, 14, 12, 11, 15, 8, 13, 17, 10, 9};

    /* JADX INFO: renamed from: d */
    private static final int[] f5407d = {R.string.spoken_descrption_emoji_category_recents, R.string.spoken_descrption_emoji_category_people, R.string.spoken_descrption_emoji_category_nature, R.string.spoken_descrption_emoji_category_eight_food_drink, R.string.spoken_descrption_emoji_category_places, R.string.spoken_descrption_emoji_category_eight_activity, R.string.spoken_descrption_emoji_category_objects, R.string.spoken_descrption_emoji_category_symbols, R.string.spoken_descrption_emoji_category_flags, R.string.spoken_descrption_emoji_category_emoticons};

    /* JADX INFO: renamed from: e */
    private final SharedPreferences mPrefs;

    /* JADX INFO: renamed from: f */
    private final Resources mRes;

    /* JADX INFO: renamed from: g */
    private final int mMaxPageKeyCount;

    /* JADX INFO: renamed from: h */
    private final KeyboardLayoutSet mLayoutSet;

    /* JADX INFO: renamed from: m */
    private int f5416m;

    /* JADX INFO: renamed from: o */
    private EmojiKeyboardBuilder f5418o;

    /* JADX INFO: renamed from: i */
    private final HashMap<String, Integer> mCategoryNameToIdMap = new HashMap<>();

    /* JADX INFO: renamed from: j */
    private final int[] mCategoryTabIconId = new int[sCategoryName.length];

    /* JADX INFO: renamed from: k */
    private final ArrayList<a> mShownCategories = new ArrayList<>();

    /* JADX INFO: renamed from: l */
    private final ConcurrentHashMap<Long, DynamicGridKeyboard> mCategoryKeyboardMap = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: n */
    private int f5417n = 0;

    /* JADX INFO: renamed from: p */
    private int[] f5419p = new int[sCategoryName.length];

    /* JADX INFO: renamed from: q */
    private int f5420q = EmojiCategoryEnum.SMILEYS_PEOPLE.getId();

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.emoji.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f5421a;

        /* JADX INFO: renamed from: b */
        public final int f5422b;

        public a(int i, int i2) {
            this.f5421a = i;
            this.f5422b = i2;
        }
    }

    public EmojiCategory(SharedPreferences sharedPreferences, Context context, KeyboardLayoutSet keyboardLayoutSet, TypedArray typedArray) {
        this.f5416m = -1;
        this.mPrefs = sharedPreferences;
        this.mRes = context.getResources();
        this.mMaxPageKeyCount = this.mRes.getInteger(R.integer.config_emoji_keyboard_max_page_key_count);
        this.mLayoutSet = keyboardLayoutSet;
        int i = 0;
        while (true) {
            String[] strArr = sCategoryName;
            if (i >= strArr.length) {
                break;
            }
            this.mCategoryNameToIdMap.put(strArr[i], Integer.valueOf(i));
            this.mCategoryTabIconId[i] = typedArray.getResourceId(f5406c[i], 0);
            i++;
        }
        this.f5418o = new EmojiKeyboardBuilder(context, sharedPreferences, keyboardLayoutSet, EmojiMasterTable.getGroupedSortedKeys());
        m6658k(0);
        for (EmojiCategoryEnum enumC0972c : EmojiCategoryEnum.values()) {
            m6658k(enumC0972c.getId());
        }
        this.f5416m = Settings.m5001c(this.mPrefs, this.f5420q);
        if (this.f5416m >= this.mShownCategories.size()) {
            this.f5416m = this.f5420q;
        }
        DynamicGridKeyboard keyboard = getKeyboard(0, 0);
        if (this.f5416m == 0 && keyboard.getSortedKeys().isEmpty()) {
            Log.i(f5404a, "No recent emojis found, starting in category " + this.f5416m);
            this.f5416m = this.f5420q;
        }
    }

    /* JADX INFO: renamed from: k */
    private void m6658k(int i) {
        getKeyboard(i, 0);
        if (this.f5419p[i] > 0) {
            this.mShownCategories.add(new a(i, m6659l(i)));
        }
    }

    /* JADX INFO: renamed from: a */
    public String getCategoryName(int i, int i2) {
        return sCategoryName[i] + "-" + i2;
    }

    /* JADX INFO: renamed from: a */
    public int getCategoryId(String str) {
        return this.mCategoryNameToIdMap.get(str.split("-")[0]).intValue();
    }

    /* JADX INFO: renamed from: a */
    public int m6660a(int i) {
        return this.mCategoryTabIconId[i];
    }

    /* JADX INFO: renamed from: b */
    public String m6666b(int i) {
        return this.mRes.getString(f5407d[i]);
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<a> getShownCategories() {
        return this.mShownCategories;
    }

    /* JADX INFO: renamed from: b */
    public int m6664b() {
        return this.f5416m;
    }

    /* JADX INFO: renamed from: c */
    public int m6667c() {
        return m6668c(this.f5416m);
    }

    /* JADX INFO: renamed from: c */
    public int m6668c(int i) {
        for (a aVar : this.mShownCategories) {
            if (aVar.f5421a == i) {
                return aVar.f5422b;
            }
        }
        Log.w(f5404a, "Invalid category id: " + i);
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public void m6670d(int i) {
        this.f5416m = i;
        Settings.m4997b(this.mPrefs, i);
    }

    /* JADX INFO: renamed from: e */
    public void m6671e(int i) {
        this.f5417n = i;
    }

    /* JADX INFO: renamed from: d */
    public int m6669d() {
        return this.f5417n;
    }

    /* JADX INFO: renamed from: e */
    public boolean isInRecentTab() {
        return this.f5416m == 0;
    }

    /* JADX INFO: renamed from: f */
    public int m6674f(int i) {
        for (int i2 = 0; i2 < this.mShownCategories.size(); i2++) {
            if (this.mShownCategories.get(i2).f5421a == i) {
                return i2;
            }
        }
        Log.w(f5404a, "categoryId not found: " + i);
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public int m6676g(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < this.mShownCategories.size(); i3++) {
            a aVar = this.mShownCategories.get(i3);
            if (aVar.f5421a == i) {
                return i2;
            }
            i2 += aVar.f5422b;
        }
        Log.w(f5404a, "categoryId not found: " + i);
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public String m6677h(int i) {
        return sCategoryName[i];
    }

    /* JADX INFO: renamed from: f */
    public int m6673f() {
        return m6674f(0);
    }

    /* JADX INFO: renamed from: l */
    private int m6659l(int i) {
        return this.f5419p[i];
    }

    /* JADX INFO: renamed from: i */
    public Pair<Integer, Integer> getCategoryIdAndPageIdFromPagePosition(int i) {
        int i2 = 0;
        for (a aVar : this.mShownCategories) {
            int i3 = aVar.f5422b + i2;
            if (i3 > i) {
                return new Pair<>(Integer.valueOf(aVar.f5421a), Integer.valueOf(i - i2));
            }
            i2 = i3;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public DynamicGridKeyboard getKeyboardFromPagePosition(int i) {
        Pair<Integer, Integer> categoryIdAndPageIdFromPagePosition = getCategoryIdAndPageIdFromPagePosition(i);
        if (categoryIdAndPageIdFromPagePosition != null) {
            return getKeyboard(((Integer) categoryIdAndPageIdFromPagePosition.first).intValue(), ((Integer) categoryIdAndPageIdFromPagePosition.second).intValue());
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static final Long getCategoryKeyboardMapKey(int i, int i2) {
        return Long.valueOf(((long) i2) | (((long) i) << 32));
    }

    /* JADX INFO: renamed from: b */
    public DynamicGridKeyboard getKeyboard(int i, int i2) {
        synchronized (this.mCategoryKeyboardMap) {
            Long categoryKeyboardMapKey = getCategoryKeyboardMapKey(i, i2);
            if (this.mCategoryKeyboardMap.containsKey(categoryKeyboardMapKey)) {
                return this.mCategoryKeyboardMap.get(categoryKeyboardMapKey);
            }
            if (i == 0) {
                DynamicGridKeyboard dynamicGridKeyboard = new DynamicGridKeyboard(this.mPrefs, this.mLayoutSet.getKeyboard(12), this.mMaxPageKeyCount, i, this.f5418o.getLocale());
                dynamicGridKeyboard.m6654h();
                this.mCategoryKeyboardMap.put(categoryKeyboardMapKey, dynamicGridKeyboard);
                this.f5419p[i] = 1;
                return dynamicGridKeyboard;
            }
            List<DynamicGridKeyboard> listM6584a = this.f5418o.getKeyboard(EmojiCategoryEnum.fromID(i));
            this.f5419p[i] = listM6584a.size();
            for (int i3 = 0; i3 < listM6584a.size(); i3++) {
                this.mCategoryKeyboardMap.put(getCategoryKeyboardMapKey(i, i3), listM6584a.get(i3));
            }
            return this.mCategoryKeyboardMap.get(categoryKeyboardMapKey);
        }
    }

    /* JADX INFO: renamed from: g */
    public int m6675g() {
        Iterator<a> it = this.mShownCategories.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += it.next().f5422b;
        }
        return i;
    }
}
