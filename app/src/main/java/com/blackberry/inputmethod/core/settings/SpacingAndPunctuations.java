package com.blackberry.inputmethod.core.settings;

import android.content.res.Resources;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.core.PunctuationSuggestions;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.inputmethod.keyboard.internal.MoreKeySpec;
import com.blackberry.keyboard.R;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.f */
/* JADX INFO: loaded from: classes.dex */
public final class SpacingAndPunctuations {

    /* JADX INFO: renamed from: a */
    public final int[] mSymbolsWordSeparators;

    /* JADX INFO: renamed from: b */
    public final int[] mSymbolsNotWordSeparatorsPinyin;

    /* JADX INFO: renamed from: c */
    public final int[] mSymbolsNotWordSeparatorsCangjie;

    /* JADX INFO: renamed from: d */
    public final int[] mSymbolsNotWordSeparatorsStroke;

    /* JADX INFO: renamed from: e */
    public final int[] mSymbolsNotWordSeparatorsZhuyin;

    /* JADX INFO: renamed from: f */
    public final int[] mSymbolsSwipeDeleteDelimiters;

    /* JADX INFO: renamed from: g */
    public final PunctuationSuggestions mSuggestPuncList;

    /* JADX INFO: renamed from: h */
    public final String mSentenceSeparatorAndSpace;

    /* JADX INFO: renamed from: i */
    public final boolean mCurrentLanguageHasSpaces;

    /* JADX INFO: renamed from: j */
    public final boolean mCurrentLanguageSupportsDoubleSpacePeriod;

    /* JADX INFO: renamed from: k */
    public final boolean f4179k;

    /* JADX INFO: renamed from: l */
    public final boolean f4180l;

    /* JADX INFO: renamed from: m */
    private final int[] mSymbolsPrecededBySpace;

    /* JADX INFO: renamed from: n */
    private final int[] f4182n = StringUtils.toSortedCodePointArray("!?«");

    /* JADX INFO: renamed from: o */
    private final int[] mSymbolsFollowedBySpace;

    /* JADX INFO: renamed from: p */
    private final int[] mSymbolsClusteringTogether;

    /* JADX INFO: renamed from: q */
    private final int[] mSymbolsWordConnectors;

    /* JADX INFO: renamed from: r */
    private final int mSentenceSeparator;

    public SpacingAndPunctuations(Resources resources) {
        this.mSymbolsPrecededBySpace = StringUtils.toSortedCodePointArray(resources.getString(R.string.symbols_preceded_by_space));
        this.mSymbolsFollowedBySpace = StringUtils.toSortedCodePointArray(resources.getString(R.string.symbols_followed_by_space));
        this.mSymbolsClusteringTogether = StringUtils.toSortedCodePointArray(resources.getString(R.string.symbols_clustering_together));
        this.mSymbolsWordConnectors = StringUtils.toSortedCodePointArray(resources.getString(R.string.symbols_word_connectors));
        this.mSymbolsWordSeparators = StringUtils.toSortedCodePointArray(resources.getString(R.string.symbols_word_separators));
        this.mSymbolsNotWordSeparatorsPinyin = StringUtils.toSortedCodePointArray(resources.getString(R.string.symbols_not_word_separators_pinyin));
        this.mSymbolsNotWordSeparatorsCangjie = StringUtils.toSortedCodePointArray(resources.getString(R.string.symbols_not_word_separators_cangjie));
        this.mSymbolsNotWordSeparatorsStroke = StringUtils.toSortedCodePointArray(resources.getString(R.string.symbols_not_word_separators_stroke));
        this.mSymbolsNotWordSeparatorsZhuyin = StringUtils.toSortedCodePointArray(resources.getString(R.string.symbols_not_word_separators_zhuyin));
        this.mSymbolsSwipeDeleteDelimiters = StringUtils.toSortedCodePointArray(resources.getString(R.string.symbols_swipe_delete_delimiters));
        this.mSentenceSeparator = resources.getInteger(R.integer.sentence_separator);
        this.mSentenceSeparatorAndSpace = new String(new int[]{this.mSentenceSeparator, 32}, 0, 2);
        this.mCurrentLanguageHasSpaces = resources.getBoolean(R.bool.current_language_has_spaces);
        this.mCurrentLanguageSupportsDoubleSpacePeriod = resources.getBoolean(R.bool.current_language_supports_double_space_period);
        Locale locale = resources.getConfiguration().locale;
        this.f4179k = Locale.ENGLISH.getLanguage().equals(locale.getLanguage());
        this.f4180l = Locale.GERMAN.getLanguage().equals(locale.getLanguage());
        this.mSuggestPuncList = PunctuationSuggestions.newPunctuationSuggestions(MoreKeySpec.splitKeySpecs(resources.getString(R.string.suggested_punctuations)));
    }

    @UsedForTesting
    public SpacingAndPunctuations(SpacingAndPunctuations spacingAndPunctuations, int[] iArr) {
        this.mSymbolsPrecededBySpace = spacingAndPunctuations.mSymbolsPrecededBySpace;
        this.mSymbolsFollowedBySpace = spacingAndPunctuations.mSymbolsFollowedBySpace;
        this.mSymbolsClusteringTogether = spacingAndPunctuations.mSymbolsClusteringTogether;
        this.mSymbolsWordConnectors = spacingAndPunctuations.mSymbolsWordConnectors;
        this.mSymbolsWordSeparators = iArr;
        this.mSymbolsNotWordSeparatorsPinyin = spacingAndPunctuations.mSymbolsNotWordSeparatorsPinyin;
        this.mSymbolsNotWordSeparatorsCangjie = spacingAndPunctuations.mSymbolsNotWordSeparatorsCangjie;
        this.mSymbolsNotWordSeparatorsStroke = spacingAndPunctuations.mSymbolsNotWordSeparatorsStroke;
        this.mSymbolsNotWordSeparatorsZhuyin = spacingAndPunctuations.mSymbolsNotWordSeparatorsZhuyin;
        this.mSymbolsSwipeDeleteDelimiters = spacingAndPunctuations.mSymbolsSwipeDeleteDelimiters;
        this.mSuggestPuncList = spacingAndPunctuations.mSuggestPuncList;
        this.mSentenceSeparator = spacingAndPunctuations.mSentenceSeparator;
        this.mSentenceSeparatorAndSpace = spacingAndPunctuations.mSentenceSeparatorAndSpace;
        this.mCurrentLanguageHasSpaces = spacingAndPunctuations.mCurrentLanguageHasSpaces;
        this.mCurrentLanguageSupportsDoubleSpacePeriod = spacingAndPunctuations.mCurrentLanguageSupportsDoubleSpacePeriod;
        this.f4179k = spacingAndPunctuations.f4179k;
        this.f4180l = spacingAndPunctuations.f4180l;
    }

    /* JADX INFO: renamed from: a */
    public boolean m5191a(int i) {
        return Arrays.binarySearch(this.mSymbolsWordSeparators, i) >= 0;
    }

    /* JADX INFO: renamed from: a */
    public boolean m5192a(int i, Locale locale) {
        int iBinarySearch;
        if (C0860aa.m5513c(locale)) {
            iBinarySearch = Arrays.binarySearch(this.mSymbolsNotWordSeparatorsPinyin, i);
        } else if (C0860aa.m5519f(locale)) {
            iBinarySearch = Arrays.binarySearch(this.mSymbolsNotWordSeparatorsCangjie, i);
        } else if (C0860aa.m5515d(locale)) {
            iBinarySearch = Arrays.binarySearch(this.mSymbolsNotWordSeparatorsStroke, i);
        } else {
            iBinarySearch = C0860aa.m5517e(locale) ? Arrays.binarySearch(this.mSymbolsNotWordSeparatorsZhuyin, i) : -1;
        }
        return iBinarySearch >= 0;
    }

    /* JADX INFO: renamed from: b */
    public boolean m5194b(int i) {
        return Arrays.binarySearch(this.mSymbolsSwipeDeleteDelimiters, i) >= 0;
    }

    /* JADX INFO: renamed from: c */
    public boolean m5195c(int i) {
        return Arrays.binarySearch(this.mSymbolsWordConnectors, i) >= 0;
    }

    /* JADX INFO: renamed from: d */
    public boolean m5196d(int i) {
        return Character.isLetter(i) || m5195c(i);
    }

    /* JADX INFO: renamed from: e */
    public boolean m5197e(int i) {
        return Arrays.binarySearch(this.mSymbolsPrecededBySpace, i) >= 0;
    }

    /* JADX INFO: renamed from: f */
    public boolean m5198f(int i) {
        return C0860aa.m5520g() && Arrays.binarySearch(this.f4182n, i) >= 0;
    }

    /* JADX INFO: renamed from: g */
    public boolean m5199g(int i) {
        return Arrays.binarySearch(this.mSymbolsFollowedBySpace, i) >= 0;
    }

    /* JADX INFO: renamed from: h */
    public boolean m5200h(int i) {
        return Arrays.binarySearch(this.mSymbolsClusteringTogether, i) >= 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m5201i(int i) {
        return i == this.mSentenceSeparator;
    }

    /* JADX INFO: renamed from: a */
    public String m5190a() {
        if (C0860aa.m5518f()) {
            return new String(new int[]{2404, 32}, 0, 2);
        }
        return this.mSentenceSeparatorAndSpace;
    }

    /* JADX INFO: renamed from: b */
    public String m5193b() {
        StringBuilder sb = new StringBuilder();
        sb.append("mSortedSymbolsPrecededBySpace = ");
        sb.append("" + Arrays.toString(this.mSymbolsPrecededBySpace));
        sb.append("\n   mSortedSymbolsFollowedBySpace = ");
        sb.append("" + Arrays.toString(this.mSymbolsFollowedBySpace));
        sb.append("\n   mSortedWordConnectors = ");
        sb.append("" + Arrays.toString(this.mSymbolsWordConnectors));
        sb.append("\n   mSortedWordSeparators = ");
        sb.append("" + Arrays.toString(this.mSymbolsWordSeparators));
        sb.append("\n   mSortedNotWordSeparatorsPinyin = ");
        sb.append("" + Arrays.toString(this.mSymbolsNotWordSeparatorsPinyin));
        sb.append("\n   mSortedNotWordSeparatorsCangjie = ");
        sb.append("" + Arrays.toString(this.mSymbolsNotWordSeparatorsCangjie));
        sb.append("\n   mSortedNotWordSeparatorsStroke = ");
        sb.append("" + Arrays.toString(this.mSymbolsNotWordSeparatorsStroke));
        sb.append("\n   mSortedNotWordSeparatorsZhuyin = ");
        sb.append("" + Arrays.toString(this.mSymbolsNotWordSeparatorsZhuyin));
        sb.append("\n   mSwipeDeleteDelimiters = ");
        sb.append("" + Arrays.toString(this.mSymbolsSwipeDeleteDelimiters));
        sb.append("\n   mSuggestPuncList = ");
        sb.append("" + this.mSuggestPuncList);
        sb.append("\n   mSentenceSeparator = ");
        sb.append("" + this.mSentenceSeparator);
        sb.append("\n   mSentenceSeparatorAndSpace = ");
        sb.append("" + this.mSentenceSeparatorAndSpace);
        sb.append("\n   mCurrentLanguageHasSpaces = ");
        sb.append("" + this.mCurrentLanguageHasSpaces);
        sb.append("\n   mCurrentLanguageSupportsDoubleSpacePeriod = ");
        sb.append("" + this.mCurrentLanguageSupportsDoubleSpacePeriod);
        sb.append("\n   mUsesAmericanTypography = ");
        sb.append("" + this.f4179k);
        sb.append("\n   mUsesGermanRules = ");
        sb.append("" + this.f4180l);
        return sb.toString();
    }
}
