package com.blackberry.inputmethod.keyboard.internal;

import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.am */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardTextsTable {

    /* JADX INFO: renamed from: a */
    private static final HashMap<String, Integer> sNameToIndexesMap = new HashMap<>();

    /* JADX INFO: renamed from: b */
    private static final HashMap<String, String[]> sLocaleToTextsTableMap = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private static final HashMap<String[], String> sTextsTableToLocaleMap = new HashMap<>();

    /* JADX INFO: renamed from: d */
    private static final String[] f6051d = {"morekeys_o", "morekeys_a", "keylabel_to_alpha", "morekeys_e", "morekeys_u", "morekeys_i", "morekeys_c", "morekeys_c", "morekeys_n", "keyspec_currency", "morekeys_s", "double_quotes", "single_quotes", "morekeys_y", "morekeys_d", "morekeys_t", "morekeys_z", "morekeys_t", "morekeys_r", "morekeys_r", "keyspec_comma", "morekeys_l", "morekeys_g", "keyspec_symbols_1", "keyspec_symbols_2", "keyspec_symbols_3", "keyspec_symbols_4", "keyspec_symbols_5", "keyspec_symbols_6", "keyspec_symbols_7", "keyspec_symbols_8", "keyspec_symbols_9", "keyspec_symbols_0", "keyspec_period", "single_angle_quotes", "double_angle_quotes", "additional_morekeys_symbols_1", "additional_morekeys_symbols_2", "additional_morekeys_symbols_3", "additional_morekeys_symbols_4", "additional_morekeys_symbols_5", "additional_morekeys_symbols_6", "additional_morekeys_symbols_7", "additional_morekeys_symbols_8", "additional_morekeys_symbols_9", "additional_morekeys_symbols_0", "morekeys_symbols_1", "morekeys_symbols_2", "morekeys_symbols_3", "morekeys_symbols_4", "morekeys_symbols_5", "morekeys_symbols_6", "morekeys_symbols_7", "morekeys_symbols_8", "morekeys_symbols_9", "morekeys_symbols_0", "morekeys_k", "keyspec_nordic_row1_11", "keyspec_nordic_row2_10", "keyspec_nordic_row2_11", "morekeys_nordic_row2_10", "morekeys_pkb_nordic_a", "morekeys_pkb_nordic_o", "keyspec_east_slavic_row1_9", "keyspec_east_slavic_row2_2", "keyspec_east_slavic_row2_11", "keyspec_east_slavic_row3_5", "morekeys_cyrillic_ie", "morekeys_cyrillic_soft_sign", "morekeys_nordic_row2_11", "morekeys_punctuation", "morekeys_star", "keyspec_tablet_comma", "keyhintlabel_period", "morekeys_w", "morekeys_cyrillic_u", "keyspec_swiss_row1_11", "keyspec_swiss_row2_10", "keyspec_swiss_row2_11", "morekeys_swiss_row1_11", "morekeys_swiss_row2_10", "morekeys_swiss_row2_11", "keylabel_to_symbol", "keyspec_left_parenthesis", "keyspec_right_parenthesis", "keyspec_left_square_bracket", "keyspec_right_square_bracket", "keyspec_left_curly_bracket", "keyspec_right_curly_bracket", "keyspec_less_than", "keyspec_greater_than", "keyspec_less_than_equal", "keyspec_greater_than_equal", "keyspec_left_double_angle_quote", "keyspec_right_double_angle_quote", "keyspec_left_single_angle_quote", "keyspec_right_single_angle_quote", "morekeys_tablet_comma", "morekeys_tablet_period", "morekeys_question", "keyspecs_left_parenthesis_more_keys", "keyspecs_right_parenthesis_more_keys", "morekeys_h", "morekeys_j", "morekeys_x", "morekeys_east_slavic_row2_2", "morekeys_cyrillic_en", "morekeys_cyrillic_ghe", "morekeys_cyrillic_o", "morekeys_tablet_punctuation", "keyspec_spanish_row2_10", "morekeys_bullet", "morekeys_left_parenthesis", "morekeys_right_parenthesis", "morekeys_arabic_diacritics", "keyhintlabel_tablet_comma", "morekeys_period", "keyspec_tablet_period", "keyhintlabel_tablet_period", "keyspec_symbols_question", "keyspec_symbols_semicolon", "keyspec_symbols_percent", "morekeys_symbols_semicolon", "morekeys_symbols_percent", "morekeys_v", "morekeys_q", "morekeys_f", "keyspec_i", "keyspec_q", "keyspec_w", "keyspec_y", "keyspec_x", "morekeys_east_slavic_row2_11", "morekeys_cyrillic_ka", "morekeys_cyrillic_a", "morekeys_cyrillic_i", "keyspec_south_slavic_row1_6", "keyspec_south_slavic_row2_11", "keyspec_south_slavic_row3_1", "keyspec_south_slavic_row3_8", "morekeys_currency_dollar", "morekeys_plus", "morekeys_less_than", "morekeys_greater_than", "morekeys_symbols_tilde", "morekeys_exclamation", "morekeys_currency_generic", "keyspec_symbols_fullwidth_1", "keyspec_symbols_fullwidth_2", "keyspec_symbols_fullwidth_3", "keyspec_symbols_fullwidth_4", "keyspec_symbols_fullwidth_5", "keyspec_symbols_fullwidth_6", "keyspec_symbols_fullwidth_7", "keyspec_symbols_fullwidth_8", "keyspec_symbols_fullwidth_9", "keyspec_symbols_fullwidth_0", "keyspec_symbols_tilde", "keyspec_left_parenthesis_fullwidth", "keyspec_right_parenthesis_fullwidth", "keyspec_left_square_bracket_fullwidth", "keyspec_right_square_bracket_fullwidth", "keyspec_left_curly_bracket_fullwidth", "keyspec_right_curly_bracket_fullwidth", "keyspec_less_than_fullwidth", "keyspec_greater_than_fullwidth", "keyspec_less_than_equal_fullwidth", "keyspec_greater_than_equal_fullwidth", "keyspec_left_double_angle_quote_fullwidth", "keyspec_right_double_angle_quote_fullwidth", "keyspec_left_single_angle_quote_fullwidth", "keyspec_right_single_angle_quote_fullwidth", "keyspec_fullwidth_comma", "keyspec_fullwidth_period", "morekeys_am_pm", "keyspec_settings", "keyspec_shortcut", "keyspec_action_next", "keyspec_action_previous", "keylabel_to_more_symbol", "keylabel_tablet_to_more_symbol", "keylabel_to_phone_numeric", "keylabel_to_phone_symbols", "keylabel_time_am", "keylabel_time_pm", "keyspec_popular_domain", "morekeys_popular_domain", "single_laqm_raqm", "single_raqm_laqm", "double_laqm_raqm", "double_raqm_laqm", "single_lqm_rqm", "single_9qm_lqm", "single_9qm_rqm", "single_rqm_9qm", "double_lqm_rqm", "double_9qm_lqm", "double_9qm_rqm", "double_rqm_9qm", "morekeys_single_quote", "morekeys_double_quote", "morekeys_tablet_double_quote", "keyspec_emoji_action_key", "keylabel_to_cangjie_switch", "keylabel_to_cangjie_quick_switch"};

    /* JADX INFO: renamed from: e */
    private static final String[] f6052e = {"", "", "ABC", "", "", "", "©", "©", "", "$", "", "!text/double_lqm_rqm", "!text/single_lqm_rqm", "", "", "™", "", "™", "®", "®", ",", "", "", "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", ".", "!text/single_laqm_raqm", "!text/double_laqm_raqm", "", "", "", "", "", "", "", "", "", "", "¹,½,⅓,¼,⅛", "²,⅔", "³,¾,⅜", "⁴", "⅝", "", "⅞", "", "", "ⁿ,∅", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "!autoColumnOrder!8,\\,,?,!,#,!text/keyspec_right_parenthesis,!text/keyspec_left_parenthesis,/,;,',@,:,-,\",+,\\%,&", "†,‡,★", ",", "", "", "", "", "", "", "", "", "", "?123", "(", ")", "[", "]", "{", "}", "<", ">", "≤", "≥", "«", "»", "‹", "›", "", "", "¿", "!text/keyspec_left_curly_bracket,!text/keyspec_left_square_bracket,!text/keyspec_less_than,!text/keyspec_left_double_angle_quote,〖,《,〔,「,『,【,〈", "!text/keyspec_right_curly_bracket,!text/keyspec_right_square_bracket,!text/keyspec_greater_than,!text/keyspec_right_double_angle_quote,〗,》,〕,」,』,】,〉", "", "", "", "", "", "", "", "!autoColumnOrder!7,\\,,',#,!text/keyspec_right_parenthesis,!text/keyspec_left_parenthesis,/,;,@,:,-,\",+,\\%,&", "ñ", "♪,♥,♠,♦,♣", "!fixedColumnOrder!6,!text/keyspecs_left_parenthesis_more_keys", "!fixedColumnOrder!6,!text/keyspecs_right_parenthesis_more_keys", "", "", "", ".", "", "?", ";", "%", "", "‰,°", "", "", "", "i", "q", "w", "y", "x", "", "", "", "", "", "", "", "", "€,¥,£,₱,¢", "±", "!fixedColumnOrder!3,!text/keyspec_left_single_angle_quote,!text/keyspec_less_than_equal,!text/keyspec_left_double_angle_quote", "!fixedColumnOrder!3,!text/keyspec_right_single_angle_quote,!text/keyspec_greater_than_equal,!text/keyspec_right_double_angle_quote", "§,¶", "¡", "!fixedColumnOrder!7,₪,₹,¢,₱,¥,$,€,₽,₺,₫,¤,฿,£,₩", "１", "２", "３", "４", "５", "６", "７", "８", "９", "０", "~", "（", "）", "［", "］", "｛", "｝", "＜", "＞", "≦", "≧", "《", "》", "〈", "〉", "，", "。", "!fixedColumnOrder!2,!hasLabels!,!text/keylabel_time_am,!text/keylabel_time_pm", "!icon/settings_key|!code/key_settings", "!icon/shortcut_key|!code/key_shortcut", "!hasLabels!,!text/label_next_key|!code/key_action_next", "!hasLabels!,!text/label_previous_key|!code/key_action_previous", "! ? .", "~ [ <", "@123", "＊＃", "am", "pm", ".com", "!hasLabels!,.net,.org,.gov,.edu", "!text/keyspec_left_single_angle_quote,!text/keyspec_right_single_angle_quote", "!text/keyspec_right_single_angle_quote,!text/keyspec_left_single_angle_quote", "!text/keyspec_left_double_angle_quote,!text/keyspec_right_double_angle_quote", "!text/keyspec_right_double_angle_quote,!text/keyspec_left_double_angle_quote", "‚,‘,’", "’,‚,‘", "‘,‚,’", "‘,’,‚", "„,“,”", "”,„,“", "“,„,”", "“,”,„", "!fixedColumnOrder!5,!text/single_quotes,!text/single_angle_quotes", "!fixedColumnOrder!5,!text/double_quotes,!text/double_angle_quotes", "!fixedColumnOrder!6,!text/double_quotes,!text/single_quotes,!text/double_angle_quotes,!text/single_angle_quotes", "!icon/emoji_action_key|!code/key_emoji", "速", "倉"};

    /* JADX INFO: renamed from: f */
    private static final String[] f6053f = {"ó,ô,ö,ò,õ,œ,ø,ō", "á,â,ä,à,æ,ã,å,ā", null, "é,è,ê,ë,ę,ė,ē", "ú,û,ü,ù,ū", "í,ì,ï,î,į,ī,ĳ", null, null, "ñ,ń", null, null, null, null, "ý,ĳ"};

    /* JADX INFO: renamed from: g */
    private static final String[] f6054g = {null, null, "أ\u200cب\u200cت", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "،", null, null, "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", null, null, null, "١", "٢", "٣", "٤", "٥", "٦", "٧", "٨", "٩", "٠", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "★,٭", "،", "ّ", null, null, null, null, null, null, null, null, null, "(|)", ")|(", "[|]", "]|[", "{|}", "}|{", "<|>", ">|<", "≤|≥", "≥|≤", "«|»", "»|«", "‹|›", "›|‹", "!fixedColumnOrder!4,:,!,؟,؛,-,\",'", "!text/morekeys_arabic_diacritics", "?,¿", "!text/keyspec_left_curly_bracket,!text/keyspec_left_square_bracket,!text/keyspec_less_than,!text/keyspec_left_double_angle_quote,〖|〗,《|》,〔|〕,「|」,『|』,【|】,〈|〉", "!text/keyspec_right_curly_bracket,!text/keyspec_right_square_bracket,!text/keyspec_greater_than,!text/keyspec_right_double_angle_quote,〗|〖,》|《,〕|〔,」|「,』|『,】|【,〉|〈", null, null, null, null, null, null, null, null, null, "♪", "!fixedColumnOrder!4,﴾,!text/keyspecs_left_parenthesis_more_keys", "!fixedColumnOrder!4,﴿,!text/keyspecs_right_parenthesis_more_keys", "!fixedColumnOrder!7, ٕ|ٕ, ٔ|ٔ, ْ|ْ, ٍ|ٍ, ٌ|ٌ, ً|ً, ّ|ّ, ٖ|ٖ, ٰ|ٰ, ٓ|ٓ, ِ|ِ, ُ|ُ, َ|َ,ـــ|ـ", "؟", "!text/morekeys_arabic_diacritics", null, "ّ", "؟", "؛", "٪", ";", "\\%,‰,°"};

    /* JADX INFO: renamed from: h */
    private static final String[] f6055h = {"ö,ô,œ,ò,ó,õ,ø,ō", "â", null, "ə", "ü,û,ù,ú,ū", "ı,î,ï,ì,í,į,ī", "ç,ć,č,©", "ç,ć,č,©", null, null, "ş,ß,ś,š", null, null, null, null, "™", null, "™", "®", "®", null, null, "ğ"};

    /* JADX INFO: renamed from: i */
    private static final String[] f6056i = {null, null, "АБВ", null, null, null, null, null, null, null, null, "!text/double_9qm_lqm", "!text/single_9qm_lqm", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "ў", "ы", "э", "і", "ё", "ъ", null, null, null, null, null, null, "ў"};

    /* JADX INFO: renamed from: j */
    private static final String[] f6057j = {null, null, "АБВ", null, null, null, null, null, null, null, null, "!text/double_9qm_lqm"};

    /* JADX INFO: renamed from: k */
    private static final String[] f6058k = {null, null, "কখগ", null, null, null, null, null, null, "₹", null, null, null, null, null, null, null, null, null, null, null, null, null, "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", null, null, null, "¹,½,⅓,¼,⅛", "²,⅔", "³,¾,⅜", "⁴", "⅝", "", "⅞", "", "", "ⁿ,∅", "১", "২", "৩", "৪", "৫", "৬", "৭", "৮", "৯", "০"};

    /* JADX INFO: renamed from: l */
    private static final String[] f6059l = {null, null, null, null, null, null, "č,ć,ç,©", "č,ć,ç,©", "ñ,ń", null, "š,ś,ß", "!text/double_9qm_rqm", "!text/single_9qm_rqm", null, "đ", "™", "ž,ź,ż", "™", "®", "®", null, null, null, null, null, null, null, null, null, null, null, null, null, null, "!text/single_raqm_laqm", "!text/double_raqm_laqm"};

    /* JADX INFO: renamed from: m */
    private static final String[] f6060m = {"ò,ó,ö,ô,õ,ø,œ,ō,º", "à,á,ä,â,ã,å,ą,æ,ā,ª", null, "è,é,ë,ê,ę,ė,ē", "ú,ü,ù,û,ū", "í,ï,ì,î,į,ī", "ç,ć,č,©", "ç,ć,č,©", "ñ,ń", null, null, null, null, null, null, null, null, null, null, null, null, "l·l,ł", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "!autoColumnOrder!9,\\,,?,!,·,#,),(,/,;,',@,:,-,\",+,\\%,&", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "!autoColumnOrder!8,\\,,',·,#,),(,/,;,@,:,-,\",+,\\%,&", "ç"};

    /* JADX INFO: renamed from: n */
    private static final String[] f6061n = {"ó,ö,ô,ò,õ,œ,ø,ō", "á,à,â,ä,æ,ã,å,ā", null, "é,ě,è,ê,ë,ę,ė,ē", "ú,ů,û,ü,ù,ū", "í,î,ï,ì,į,ī", "č,ç,ć,©", "č,ç,ć,©", "ň,ñ,ń", null, "š,ß,ś", "!text/double_9qm_lqm", "!text/single_9qm_lqm", "ý,ÿ", "ď", "ť,™", "ž,ź,ż", "ť,™", "ř,®", "ř,®", null, null, null, null, null, null, null, null, null, null, null, null, null, null, "!text/single_raqm_laqm", "!text/double_raqm_laqm"};

    /* JADX INFO: renamed from: o */
    private static final String[] f6062o = {"ó,ô,ö,ò,ō", "à,á,â,ä,ā", null, "é,è,ê,ë,ē", "ú,û,ü,ù,ū", "í,î,ï,ī,ì", null, null, null, null, null, null, null, "ý,ŷ,ÿ,ỳ,ȳ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "ẃ,ŵ,ẅ,ẁ"};

    /* JADX INFO: renamed from: p */
    private static final String[] f6063p = {"ó,ô,ò,õ,œ,ō,ö", "á,ä,à,â,ã,ā", null, "é,ë", "ú,ü,û,ù,ū", "í,ï", null, null, "ñ,ń", null, "ß,ś,š", "!text/double_9qm_lqm", "!text/single_9qm_lqm", "ý,ÿ", "ð", null, null, null, null, null, null, "ł", null, null, null, null, null, null, null, null, null, null, null, null, "!text/single_raqm_laqm", "!text/double_raqm_laqm", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "å", "æ", "ø", "ä", "å,æ,ä,á,à,â,ã,ā", "ø,ö,ó,ô,ò,õ,œ,ō", null, null, null, null, null, null, "ö"};

    /* JADX INFO: renamed from: q */
    private static final String[] f6064q = {"ö,%,ô,ò,ó,õ,œ,ø,ō", "ä,%,â,à,á,æ,ã,å,ā", null, "é,è,ê,ë,ė", "ü,%,û,ù,ú,ū", "í,î,ï,ī,ì", null, null, "ñ,ń", null, "ß,ś,š", "!text/double_9qm_lqm", "!text/single_9qm_lqm", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "!text/single_raqm_laqm", "!text/double_raqm_laqm", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "ü", "ö", "ä", "è", "é", "à"};

    /* JADX INFO: renamed from: r */
    private static final String[] f6065r = {null, null, "ΑΒΓ"};

    /* JADX INFO: renamed from: s */
    private static final String[] f6066s = {"ó,ô,ö,ò,œ,ø,ō,õ", "à,á,â,ä,æ,ã,å,ā", null, "é,è,ê,ë,ē", "ú,û,ü,ù,ū", "í,î,ï,ī,ì", "ç,©", "ç,©", "ñ", null, "ß"};

    /* JADX INFO: renamed from: t */
    private static final String[] f6067t = {"ó,ö,ô,ò,õ,œ,ø,ō,ő,º", "á,à,â,ä,æ,ã,å,ā,ă,ą,ª", null, "é,ě,è,ê,ë,ę,ė,ē", "ú,ů,û,ü,ù,ū,ũ,ű,ų,µ", "í,î,ï,ĩ,ì,į,ī,ı,ĳ", "ć,č,ç,ċ,©", "ć,č,ç,ċ,©", "ñ,ń,ņ,ň,ŉ,ŋ", null, "ß,š,ś,ș,ş", null, null, "y,ý,ŷ,ÿ,þ", "ð,ď,đ", "ť,ț,ţ,ŧ,™", "ź,ż,ž", "ť,ț,ţ,ŧ,™", "ř,ŕ,ŗ,®", "ř,ŕ,ŗ,®", null, "ĺ,ļ,ľ,ŀ,ł", "ğ,ġ,ģ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "ķ,ĸ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "w,ŵ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "ĥ,ħ", null, "x", null, null, null, null, null, "ĵ", null, null, null, null, null, null, null, null, null, null, null, null, null, "w,ŵ", "q", null, null, "ŝ", "ĝ", "ŭ", "ĉ"};

    /* JADX INFO: renamed from: u */
    private static final String[] f6068u = {"ó,ò,ö,ô,õ,ø,œ,ō,º", "á,à,ä,â,ã,å,ą,æ,ā,ª", null, "é,è,ë,ê,ę,ė,ē", "ú,ü,ù,û,ū", "í,ï,ì,î,į,ī", "ç,ć,č,©", "ç,ć,č,©", "ñ,ń", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "!autoColumnOrder!9,\\,,?,!,#,),(,/,;,¡,',@,:,-,\",+,\\%,&,¿"};

    /* JADX INFO: renamed from: v */
    private static final String[] f6069v = {"ö,õ,ò,ó,ô,œ,ő,ø", "ä,ā,à,á,â,ã,å,æ,ą", null, "ē,è,ė,é,ê,ë,ę,ě", "ü,ū,ų,ù,ú,û,ů,ű", "ī,ì,į,í,î,ï,ı", "č,ç,ć,©", "č,ç,ć,©", "ņ,ñ,ń", null, "š,ß,ś,ş", "!text/double_9qm_lqm", "!text/single_9qm_lqm", "ý,ÿ", "ď", "ţ,ť,™", "ž,ż,ź", "ţ,ť,™", "ŗ,ř,ŕ,®", "ŗ,ř,ŕ,®", null, "ļ,ł,ĺ,ľ", "ģ,ğ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "ķ", "ü", "ö", "ä", "õ", "ä,ā,à,á,â,ã,å,æ,ą", "ö,õ,ò,ó,ô,œ,ő,ø"};

    /* JADX INFO: renamed from: w */
    private static final String[] f6070w = {"ó,ò,ö,ô,õ,ø,œ,ō,º", "á,à,ä,â,ã,å,ą,æ,ā,ª", null, "é,è,ë,ê,ę,ė,ē", "ú,ü,ù,û,ū", "í,ï,ì,î,į,ī", "ç,ć,č,©", "ç,ć,č,©", "ñ,ń"};

    /* JADX INFO: renamed from: x */
    private static final String[] f6071x = {null, null, "ا\u200cب\u200cپ", null, null, null, null, null, null, "﷼", null, null, null, null, null, null, null, null, null, null, "،", null, null, "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", null, null, null, "¹,½,⅓,¼,⅛", "²,⅔", "³,¾,⅜", "⁴", "⅝", "", "⅞", "", "", "ⁿ,∅,٫,٬", "۱", "۲", "۳", "۴", "۵", "۶", "۷", "۸", "۹", "۰", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "★,٭", "،", "ً", null, null, null, null, null, null, null, null, null, "(|)", ")|(", "[|]", "]|[", "{|}", "}|{", "<|>", ">|<", "≤|≥", "≥|≤", "«|»", "»|«", "‹|›", "›|‹", "!fixedColumnOrder!4,:,!,؟,؛,-,!text/keyspec_left_double_angle_quote,!text/keyspec_right_double_angle_quote", "!text/morekeys_arabic_diacritics", "?,¿", "!text/keyspec_left_curly_bracket,!text/keyspec_left_square_bracket,!text/keyspec_less_than,!text/keyspec_left_double_angle_quote,〖|〗,《|》,〔|〕,「|」,『|』,【|】,〈|〉", "!text/keyspec_right_curly_bracket,!text/keyspec_right_square_bracket,!text/keyspec_greater_than,!text/keyspec_right_double_angle_quote,〗|〖,》|《,〕|〔,」|「,』|『,】|【,〉|〈", null, null, null, null, null, null, null, null, null, "♪", "!fixedColumnOrder!4,﴾,!text/keyspecs_left_parenthesis_more_keys", "!fixedColumnOrder!4,﴿,!text/keyspecs_right_parenthesis_more_keys", "!fixedColumnOrder!7, ٕ|ٕ, ْ|ْ, ّ|ّ, ٌ|ٌ, ٍ|ٍ, ً|ً, ٔ|ٔ, ٖ|ٖ, ٰ|ٰ, ٓ|ٓ, ُ|ُ, ِ|ِ, َ|َ,ـــ|ـ", "؟", "!text/morekeys_arabic_diacritics", null, "ً", "؟", "؛", "٪", ";", "\\%,‰,°", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "!fixedColumnOrder!3,!text/keyspec_left_single_angle_quote,!text/keyspec_less_than_equal,!text/keyspec_less_than", "!fixedColumnOrder!3,!text/keyspec_right_single_angle_quote,!text/keyspec_greater_than_equal,!text/keyspec_greater_than"};

    /* JADX INFO: renamed from: y */
    private static final String[] f6072y = {"ø,ô,ò,ó,õ,œ,ō", "æ,à,á,â,ã,ā", null, null, "ü", null, "©", "©", null, null, "š,ß,ś", null, null, null, null, "™", "ž,ź,ż", "™", "®", "®", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "å", "ö", "ä", "ø", "ä,å,æ,à,á,â,ã,ā", "ö,ø,ô,ò,ó,õ,œ,ō", null, null, null, null, null, null, "æ"};

    /* JADX INFO: renamed from: z */
    private static final String[] f6073z = {"ó,ò,ö,ô,õ,ø,œ,ō,º", "á,à,ä,â,ã,å,ą,æ,ā,ª", null, "é,è,ë,ê,ę,ė,ē", "ú,ü,ù,û,ū", "í,ï,ì,î,į,ī", "ç,ć,č,©", "ç,ć,č,©", "ñ,ń"};

    /* JADX INFO: renamed from: A */
    private static final String[] f5986A = {"ô,œ,%,ö,ò,ó,õ,ø,ō,º", "à,â,%,æ,á,ä,ã,å,ā,ª", null, "é,è,ê,ë,%,ę,ė,ē", "ù,û,%,ü,ú,ū", "î,%,ï,ì,í,į,ī", "ç,%,ć,č,©", "ç,%,ć,č,©", null, null, null, null, null, "%,ÿ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "è", "é", "à", "ü", "ö", "ä"};

    /* JADX INFO: renamed from: B */
    private static final String[] f5987B = {"ó,ô,ö,ò,œ,ø,õ", "á,à,â,ä,æ,ã,å", null, "é,è,ê,ë", "ú,û,ü,ù", "í,î,ï,ì"};

    /* JADX INFO: renamed from: C */
    private static final String[] f5988C = {"ó,ò,ö,ô,õ,ø,œ,ō,º", "á,à,ä,â,ã,å,ą,æ,ā,ª", null, "é,è,ë,ê,ę,ė,ē", "ú,ü,ù,û,ū", "í,ï,ì,î,į,ī", "ç,ć,č,©", "ç,ć,č,©", "ñ,ń"};

    /* JADX INFO: renamed from: D */
    private static final String[] f5989D = {null, null, "कखग", null, null, null, null, null, null, "₹", null, null, null, null, null, null, null, null, null, null, null, null, null, "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", null, null, null, "¹,½,⅓,¼,⅛", "²,⅔", "³,¾,⅜", "⁴", "⅝", "", "⅞", "", "", "ⁿ,∅", "१", "२", "३", "४", "५", "६", "७", "८", "९", "०", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "?१२३"};

    /* JADX INFO: renamed from: E */
    private static final String[] f5990E = {null, null, null, null, null, null, "č,ć,ç,©", "č,ć,ç,©", "ñ,ń", null, "š,ś,ß", "!text/double_9qm_rqm", "!text/single_9qm_rqm", null, "đ", null, "ž,ź,ż", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "!text/single_raqm_laqm", "!text/double_raqm_laqm"};

    /* JADX INFO: renamed from: F */
    private static final String[] f5991F = {"ó,ö,ő,ô,ò,õ,œ,ø,ō", "á,à,â,ä,æ,ã,å,ā", null, "é,è,ê,ë,ę,ė,ē", "ú,ü,ű,û,ù,ū", "í,î,ï,ì,į,ī", null, null, null, null, null, "!text/double_9qm_rqm", "!text/single_9qm_rqm", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "!text/single_raqm_laqm", "!text/double_raqm_laqm"};

    /* JADX INFO: renamed from: G */
    private static final String[] f5992G = {null, null, "ԱԲԳ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "՝", null, null, null, null, null, null, null, null, null, null, null, null, "։", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "!autoColumnOrder!8,\\,,՞,՜,.,՚,ՙ,?,!,՝,՛,֊,»,«,՟,;,:", null, "՝", "՞", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "!text/morekeys_punctuation", "՞,¿", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "։", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "՜,¡"};

    /* JADX INFO: renamed from: H */
    private static final String[] f5993H = {"ó,ö,ô,ò,õ,œ,ø,ō", "á,ä,æ,å,à,â,ã,ā", null, "é,ë,è,ê,ę,ė,ē", "ú,ü,û,ù,ū", "í,ï,î,ì,į,ī", null, null, null, null, null, "!text/double_9qm_lqm", "!text/single_9qm_lqm", "ý,ÿ", "ð", "þ,™", null, "þ,™"};

    /* JADX INFO: renamed from: I */
    private static final String[] f5994I = {"ò,ó,ô,ö,õ,œ,ø,ō,º", "à,á,â,ä,æ,ã,å,ā,ª", null, "è,é,ê,ë,ę,ė,ē", "ù,ú,û,ü,ū", "ì,í,î,ï,į,ī", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "ü", "ö", "ä", "è", "é", "à"};

    /* JADX INFO: renamed from: J */
    private static final String[] f5995J = {null, null, "אבג", null, null, null, null, null, null, "₪", null, "!text/double_rqm_9qm", "!text/single_rqm_9qm", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "★", null, null, null, null, null, null, null, null, null, null, null, "(|)", ")|(", "[|]", "]|[", "{|}", "}|{", "<|>", ">|<", "≤|≥", "≥|≤", "«|»", "»|«", "‹|›", "›|‹", null, null, null, "!text/keyspec_left_curly_bracket,!text/keyspec_left_square_bracket,!text/keyspec_less_than,!text/keyspec_left_double_angle_quote,〖|〗,《|》,〔|〕,「|」,『|』,【|】,〈|〉", "!text/keyspec_right_curly_bracket,!text/keyspec_right_square_bracket,!text/keyspec_greater_than,!text/keyspec_right_double_angle_quote,〗|〖,》|《,〕|〔,」|「,』|『,】|【,〉|〈", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "±,﬩"};

    /* JADX INFO: renamed from: K */
    private static final String[] f5996K = {null, null, "あいう", null, null, null, null, null, null, "¥", null, null, null, null, null, null, null, null, null, null, "、", null, null, null, null, null, null, null, null, null, null, null, null, "。", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "†,‡,★,・,※,＊", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "〜,§,¶"};

    /* JADX INFO: renamed from: L */
    private static final String[] f5997L = {"ò,ó,ô,ö,œ,ø,õ", "â,å,à,á,ä,æ,ã", null, "è,é,ê,ë", "ù,ú,û,ü", "ì,í,î,ï"};

    /* JADX INFO: renamed from: M */
    private static final String[] f5998M = {null, null, "აბგ", null, null, null, null, null, null, null, null, "!text/double_9qm_lqm", "!text/single_9qm_lqm"};

    /* JADX INFO: renamed from: N */
    private static final String[] f5999N = {null, null, "АБВ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "щ", "ы", "э", "и", "ё", "ъ", null, null, null, null, null, null, "ү,ұ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "і", "ң", "ғ", "ө", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "һ", "қ", "ә"};

    /* JADX INFO: renamed from: O */
    private static final String[] f6000O = {null, null, "កខគ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "៛,¢,£,€,¥,₱"};

    /* JADX INFO: renamed from: P */
    private static final String[] f6001P = {null, null, "ಅಆಇ", null, null, null, null, null, null, "₹", null, null, null, null, null, null, null, null, null, null, null, null, null, "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", null, null, null, "¹,½,⅓,¼,⅛", "²,⅔", "³,¾,⅜", "⁴", "⅝", "", "⅞", "", "", "ⁿ,∅", "೧", "೨", "೩", "೪", "೫", "೬", "೭", "೮", "೯", "೦"};

    /* JADX INFO: renamed from: Q */
    private static final String[] f6002Q = {null, null, "한글", null, null, null, null, null, null, "₩"};

    /* JADX INFO: renamed from: R */
    private static final String[] f6003R = {null, null, "АБВ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "щ", "ы", "э", "и", "ё", "ъ", null, null, null, null, null, null, "ү", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "ң", null, "ө"};

    /* JADX INFO: renamed from: S */
    private static final String[] f6004S = {null, null, "ກຂຄ", null, null, null, null, null, null, "₭"};

    /* JADX INFO: renamed from: T */
    private static final String[] f6005T = {"ö,õ,ò,ó,ô,œ,ő,ø", "ą,ä,ā,à,á,â,ã,å,æ", null, "ė,ę,ē,è,é,ê,ë,ě", "ū,ų,ü,ū,ù,ú,û,ů,ű", "į,ī,ì,í,î,ï,ı", "č,ç,ć,©", "č,ç,ć,©", "ņ,ñ,ń", null, "š,ß,ś,ş", "!text/double_9qm_lqm", "!text/single_9qm_lqm", "ý,ÿ", "ď", "ţ,ť,™", "ž,ż,ź", "ţ,ť,™", "ŗ,ř,ŕ,®", "ŗ,ř,ŕ,®", null, "ļ,ł,ĺ,ľ", "ģ,ğ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "ķ"};

    /* JADX INFO: renamed from: U */
    private static final String[] f6006U = {"ò,ó,ô,õ,ö,œ,ő,ø", "ā,à,á,â,ã,ä,å,æ,ą", null, "ē,ė,è,é,ê,ë,ę,ě", "ū,ų,ù,ú,û,ü,ů,ű", "ī,į,ì,í,î,ï,ı", "č,ç,ć,©", "č,ç,ć,©", "ņ,ñ,ń", null, "š,ß,ś,ş", "!text/double_9qm_lqm", "!text/single_9qm_lqm", "ý,ÿ", "ď", "ţ,ť,™", "ž,ż,ź", "ţ,ť,™", "ŗ,ř,ŕ,®", "ŗ,ř,ŕ,®", null, "ļ,ł,ĺ,ľ", "ģ,ğ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "ķ"};

    /* JADX INFO: renamed from: V */
    private static final String[] f6007V = {null, null, "АБВ", null, null, null, null, null, null, null, null, "!text/double_9qm_lqm", "!text/single_9qm_lqm", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "ѐ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "ѝ", "ѕ", "ќ", "з", "ѓ"};

    /* JADX INFO: renamed from: W */
    private static final String[] f6008W = {null, null, "അ", null, null, null, null, null, null, "₹", null, null, null, null, null, null, null, null, null, null, null, null, null, "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", null, null, null, "¹,½,൴,⅓,¼,൳,⅛,൱,൲", "²,⅔", "³,¾,൵,⅜", "⁴", "⅝", "", "⅞", "", "", "ⁿ,∅,൰,൹", "൧", "൨", "൩", "൪", "൫", "൬", "൭", "൮", "൯", "൦"};

    /* JADX INFO: renamed from: X */
    private static final String[] f6009X = {null, null, "АБВ", null, null, null, null, null, null, "₮"};

    /* JADX INFO: renamed from: Y */
    private static final String[] f6010Y = {null, null, "कखग", null, null, null, null, null, null, "₹", null, null, null, null, null, null, null, null, null, null, null, null, null, "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", null, null, null, "¹,½,⅓,¼,⅛", "²,⅔", "³,¾,⅜", "⁴", "⅝", "", "⅞", "", "", "ⁿ,∅", "१", "२", "३", "४", "५", "६", "७", "८", "९", "०", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "?१२३"};

    /* JADX INFO: renamed from: Z */
    private static final String[] f6011Z = {null, null, "ကခဂ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "။", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "!autoColumnOrder!9,၊,.,?,!,#,),(,/,;,...,',@,:,-,\",+,\\%,&", null, "၊", "၊", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "\\,", null, null, null, null, null, null, null, null, null, null, null, "!autoColumnOrder!8,.,',#,),(,/,;,@,...,:,-,\",+,\\%,&", null, null, null, null, null, null, null, "။"};

    /* JADX INFO: renamed from: aa */
    private static final String[] f6023aa = {"ô,ò,ó,ö,õ,œ,ō", "à,ä,á,â,ã,ā", null, "é,è,ê,ë,ę,ė,ē", "ü,û,ù,ú,ū", null, null, null, null, null, null, "!text/double_9qm_rqm", "!text/single_9qm_rqm", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "å", "ø", "æ", "ö", "å,æ,ä,à,á,â,ã,ā", "ø,ö,ô,ò,ó,õ,œ,ō", null, null, null, null, null, null, "ä"};

    /* JADX INFO: renamed from: ab */
    private static final String[] f6024ab = {null, null, "कखग", null, null, null, null, null, null, "रु.", null, null, null, null, null, null, null, null, null, null, null, null, null, "१", "२", "३", "४", "५", "६", "७", "८", "९", "०", null, null, null, "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "?१२३"};

    /* JADX INFO: renamed from: ac */
    private static final String[] f6025ac = {"ó,ö,ô,ò,õ,œ,ø,ō", "á,ä,â,à,æ,ã,å,ā", null, "é,ë,ê,è,ę,ė,ē", "ú,ü,û,ù,ū", "í,ï,ì,î,į,ī,ĳ", null, null, "ñ,ń", null, null, "!text/double_9qm_rqm", "!text/single_9qm_rqm", "ĳ"};

    /* JADX INFO: renamed from: ad */
    private static final String[] f6026ad = {"ó,ö,ô,ò,õ,œ,ø,ō", "ą,á,à,â,ä,æ,ã,å,ā", null, "ę,è,é,ê,ë,ė,ē", null, null, "ć,ç,č,©", "ć,ç,č,©", "ń,ñ", null, "ś,ß,š", "!text/double_9qm_rqm", "!text/single_9qm_rqm", null, null, null, "ż,ź,ž", null, null, null, null, "ł"};

    /* JADX INFO: renamed from: ae */
    private static final String[] f6027ae = {"ó,õ,ô,ò,ö,œ,ø,ō,º", "á,ã,à,â,ä,å,æ,ª", null, "é,ê,è,ę,ė,ē,ë", "ú,ü,ù,û,ū", "í,î,ì,ï,į,ī", "ç,č,ć,©", "ç,č,ć,©"};

    /* JADX INFO: renamed from: af */
    private static final String[] f6028af = {"ò,ó,ö,ô,õ,œ,ø", null, null, null, null, null, "©", "©", null, null, null, null, null, null, null, "™", null, "™", "®", "®"};

    /* JADX INFO: renamed from: ag */
    private static final String[] f6029ag = {null, "â,ã,ă,à,á,ä,æ,å,ā", null, null, null, "î,ï,ì,í,į,ī", null, null, null, null, "ș,ß,ś,š", "!text/double_9qm_rqm", "!text/single_9qm_rqm", null, null, "ț,™", null, "ț,™"};

    /* JADX INFO: renamed from: ah */
    private static final String[] f6030ah = {null, null, "АБВ", null, null, null, null, null, null, "₽", null, "!text/double_9qm_lqm", "!text/single_9qm_lqm", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "щ", "ы", "э", "и", "ё", "ъ"};

    /* JADX INFO: renamed from: ai */
    private static final String[] f6031ai = {null, null, "අ,ආ", null, null, null, null, null, null, "රු"};

    /* JADX INFO: renamed from: aj */
    private static final String[] f6032aj = {"ô,ó,ö,ò,õ,œ,ő,ø", "á,ä,ā,à,â,ã,å,æ,ą", null, "é,ě,ē,ė,è,ê,ë,ę", "ú,ů,ü,ū,ų,ù,û,ű", "í,ī,į,ì,î,ï,ı", "č,ç,ć,©", "č,ç,ć,©", "ň,ņ,ñ,ń", null, "š,ß,ś,ş", "!text/double_9qm_lqm", "!text/single_9qm_lqm", "ý,ÿ", "ď", "ť,ţ,™", "ž,ż,ź", "ť,ţ,™", "ŕ,ř,ŗ,®", "ŕ,ř,ŗ,®", null, "ľ,ĺ,ļ,ł", "ģ,ğ", null, null, null, null, null, null, null, null, null, null, null, "!text/single_raqm_laqm", "!text/double_raqm_laqm", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "ķ"};

    /* JADX INFO: renamed from: ak */
    private static final String[] f6033ak = {null, null, null, null, null, null, "č,ć,©", "č,ć,©", null, null, "š", "!text/double_9qm_lqm", "!text/single_9qm_lqm", null, "đ", null, "ž", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "!text/single_raqm_laqm", "!text/double_raqm_laqm"};

    /* JADX INFO: renamed from: al */
    private static final String[] f6034al = {null, null, null, "ë", null, null, "ç,©", "ç,©"};

    /* JADX INFO: renamed from: am */
    private static final String[] f6035am = {"ó,ô,ö,ò,œ,ø,ō,õ", "à,á,â,ä,æ,ã,å,ā", null, "é,è,ê,ë,ē", "ú,û,ü,ù,ū", "í,î,ï,ī,ì", "ç,ć,č,©", "ç,ć,č,©", "ñ", null, "ß,š", null, null, null, "đ", null, "ž"};

    /* JADX INFO: renamed from: an */
    private static final String[] f6036an = {"ò,ó,ô,ö,œ,ø,õ", "â,å,à,á,ä,æ,ã", null, "è,é,ê,ë", "ù,ú,û,ü", "ì,í,î,ï"};

    /* JADX INFO: renamed from: ao */
    private static final String[] f6037ao = {"ó,ò,ô,õ,ō,ø,œ", "á,à,â,ą,ã,æ", null, "é,è,ê,ë,ę", "ü,ú,ù,û,ū", "í,ì,î,ï", "ç,ć,č,©", "ç,ć,č,©", "ń,ñ,ň", null, "ś,š,ş,ß", null, null, "ý,ÿ", "ð,ď", "ť,þ,™", "ź,ž,ż", "ť,þ,™", "ř,®", "ř,®", null, "ł", null, null, null, null, null, null, null, null, null, null, null, null, "!text/single_raqm_laqm", "!text/double_raqm_laqm", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "å", "ö", "ä", "ø,œ", "ä,å,æ,á,à,â,ą,ã", "ö,ø,œ,ó,ò,ô,õ,ō", null, null, null, null, null, null, "æ"};

    /* JADX INFO: renamed from: ap */
    private static final String[] f6038ap = {"ô,ö,ò,ó,œ,ø,ō,õ", "à,á,â,ä,æ,ã,å,ā", null, "è,é,ê,ë,ē", "û,ü,ù,ú,ū", "î,ï,í,ī,ì", "ç", "ç", "ñ", null, "ß", null, null, null, null, null, null, null, null, null, null, null, "g'"};

    /* JADX INFO: renamed from: aq */
    private static final String[] f6039aq = {null, null, "தமிழ்", null, null, null, null, null, null, "௹"};

    /* JADX INFO: renamed from: ar */
    private static final String[] f6040ar = {null, null, "தமிழ்", null, null, null, null, null, null, "රු"};

    /* JADX INFO: renamed from: as */
    private static final String[] f6041as = {null, null, "தமிழ்"};

    /* JADX INFO: renamed from: at */
    private static final String[] f6042at = {null, null, "అఆఇ", null, null, null, null, null, null, "₹"};

    /* JADX INFO: renamed from: au */
    private static final String[] f6043au = {null, null, "กขค", null, null, null, null, null, null, "฿", null, null, null, null, null, null, null, null, null, null, null, null, null, "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", null, null, null, "¹,½,⅓,¼,⅛", "²,⅔", "³,¾,⅜", "⁴", "⅝", "", "⅞", "", "", "ⁿ,∅", "๑", "๒", "๓", "๔", "๕", "๖", "๗", "๘", "๙", "๐"};

    /* JADX INFO: renamed from: av */
    private static final String[] f6044av = {"ó,ò,ö,ô,õ,ø,œ,ō,º", "á,à,ä,â,ã,å,ą,æ,ā,ª", null, "é,è,ë,ê,ę,ė,ē", "ú,ü,ù,û,ū", "í,ï,ì,î,į,ī", "ç,ć,č,©", "ç,ć,č,©", "ñ,ń"};

    /* JADX INFO: renamed from: aw */
    private static final String[] f6045aw = {"ö,ô,œ,ò,ó,õ,ø,ō", "â", null, null, "ü,û,ù,ú,ū", "i,î,ï,ì,í,į,ī", "ç,ć,č,©", "ç,ć,č,©", null, "₺", "ş,ß,ś,š", null, null, null, null, null, null, null, null, null, null, null, "ğ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "ı"};

    /* JADX INFO: renamed from: ax */
    private static final String[] f6046ax = {null, null, "АБВ", null, null, null, null, null, null, "₴", null, "!text/double_9qm_lqm", "!text/single_9qm_lqm", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "щ", "і", "є", "и", null, "ъ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "ї", null, "ґ"};

    /* JADX INFO: renamed from: ay */
    private static final String[] f6047ay = {"oʻ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "gʻ"};

    /* JADX INFO: renamed from: az */
    private static final String[] f6048az = {"ò,ó,ỏ,õ,ọ,ô,ồ,ố,ổ,ỗ,ộ,ơ,ờ,ớ,ở,ỡ,ợ", "à,á,ả,ã,ạ,ă,ằ,ắ,ẳ,ẵ,ặ,â,ầ,ấ,ẩ,ẫ,ậ", null, "è,é,ẻ,ẽ,ẹ,ê,ề,ế,ể,ễ,ệ", "ù,ú,ủ,ũ,ụ,ư,ừ,ứ,ử,ữ,ự", "ì,í,ỉ,ĩ,ị", null, null, null, "₫", "́", null, null, "ỳ,ý,ỷ,ỹ,ỵ", "đ", null, null, null, "̉,®", "̉,®", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "̣", "̃", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "̀"};

    /* JADX INFO: renamed from: aA */
    private static final String[] f6013aA = {null, null, "拼音", null, null, null, null, null, null, "￥", null, null, null, null, null, null, null, null, null, null, "，", null, null, null, null, null, null, null, null, null, null, null, null, "。"};

    /* JADX INFO: renamed from: aB */
    private static final String[] f6014aB = {null, null, "笔画", null, null, null, null, null, null, "￥", null, null, null, null, null, null, null, null, null, null, "，", null, null, null, null, null, null, null, null, null, null, null, null, "。"};

    /* JADX INFO: renamed from: aC */
    private static final String[] f6015aC = {null, null, "倉頡", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "，", null, null, null, null, null, null, null, null, null, null, null, null, "。"};

    /* JADX INFO: renamed from: aD */
    private static final String[] f6016aD = {null, null, "筆劃", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "，", null, null, null, null, null, null, null, null, null, null, null, null, "。"};

    /* JADX INFO: renamed from: aE */
    private static final String[] f6017aE = {null, null, "拼音", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "，", null, null, null, null, null, null, null, null, null, null, null, null, "。"};

    /* JADX INFO: renamed from: aF */
    private static final String[] f6018aF = {null, null, "筆劃", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "，", null, null, null, null, null, null, null, null, null, null, null, null, "。"};

    /* JADX INFO: renamed from: aG */
    private static final String[] f6019aG = {null, null, "注音", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "，", null, null, null, null, null, null, null, null, null, null, null, null, "。"};

    /* JADX INFO: renamed from: aH */
    private static final String[] f6020aH = {"ó,ô,ö,ò,œ,ø,ō,õ", "à,á,â,ä,æ,ã,å,ā", null, "é,è,ê,ë,ē", "ú,û,ü,ù,ū", "í,î,ï,ī,ì", "ç,©", "ç,©", "ñ", null, "ß"};

    /* JADX INFO: renamed from: aI */
    private static final String[] f6021aI = {"ò,ó,ô,õ,ö,ø,ō,ŏ,ő,œ,º", "à,á,â,ã,ä,å,æ,ā,ă,ą,ª", null, "è,é,ê,ë,ē,ĕ,ė,ę,ě", "ù,ú,û,ü,ũ,ū,ŭ,ů,ű,ų", "ì,í,î,ï,ĩ,ī,ĭ,į,ı,ĳ", "ç,ć,ĉ,ċ,č,©", "ç,ć,ĉ,ċ,č,©", "ñ,ń,ņ,ň,ŉ,ŋ", null, "ß,ś,ŝ,ş,š,ſ", null, null, "ý,ŷ,ÿ,ĳ", "ď,đ,ð", "þ,ţ,ť,ŧ,™", "ź,ż,ž", "þ,ţ,ť,ŧ,™", "ŕ,ŗ,ř,®", "ŕ,ŗ,ř,®", null, "ĺ,ļ,ľ,ŀ,ł", "ĝ,ğ,ġ,ģ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "ķ,ĸ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "ŵ", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "ĥ", "ĵ"};

    /* JADX INFO: renamed from: aJ */
    private static final Object[] LOCALES_AND_TEXTS = {"DEFAULT", f6052e, "af", f6053f, "ar", f6054g, "az_AZ", f6055h, "be", f6056i, "bg", f6057j, "bn_IN", f6058k, "bs", f6059l, "ca", f6060m, "cs", f6061n, "cy", f6062o, "da", f6063p, "de", f6064q, "el", f6065r, "en", f6066s, "eo", f6067t, "es", f6068u, "et_EE", f6069v, "eu_ES", f6070w, "fa", f6071x, "fi", f6072y, "fil", f6073z, "fr", f5986A, "ga", f5987B, "gl_ES", f5988C, "hi", f5989D, "hr", f5990E, "hu", f5991F, "hy_AM", f5992G, "is", f5993H, "it", f5994I, "iw", f5995J, "ja", f5996K, "jv", f5997L, "ka_GE", f5998M, "kk", f5999N, "km_KH", f6000O, "kn_IN", f6001P, "ko", f6002Q, "ky", f6003R, "lo_LA", f6004S, "lt", f6005T, "lv", f6006U, "mk", f6007V, "ml_IN", f6008W, "mn_MN", f6009X, "mr_IN", f6010Y, "my_MM", f6011Z, "nb", f6023aa, "ne_NP", f6024ab, "nl", f6025ac, "pl", f6026ad, "pt", f6027ae, "rm", f6028af, "ro", f6029ag, "ru", f6030ah, "si_LK", f6031ai, "sk", f6032aj, "sl", f6033ak, "sq", f6034al, "sr", f6035am, "su", f6036an, "sv", f6037ao, "sw", f6038ap, "ta_IN", f6039aq, "ta_LK", f6040ar, "ta_SG", f6041as, "te_IN", f6042at, "th", f6043au, "tl", f6044av, "tr", f6045aw, "uk", f6046ax, "uz", f6047ay, "vi", f6048az, "zh_CN_pinyin", f6013aA, "zh_CN_stroke", f6014aB, "zh_HK_cangjie", f6015aC, "zh_HK_stroke", f6016aD, "zh_TW_pinyin", f6017aE, "zh_TW_stroke", f6018aF, "zh_TW_zhuyin", f6019aG, "zu", f6020aH, "zz", f6021aI};

    static {
        for (int i = 0; i < f6051d.length; i++) {
            sNameToIndexesMap.put(f6051d[i], Integer.valueOf(i));
        }
        for (int i = 0; i < LOCALES_AND_TEXTS.length; i += 2) {
            String str = (String) LOCALES_AND_TEXTS[i];
            String[] strArr2 = (String[]) LOCALES_AND_TEXTS[i + 1];
            sLocaleToTextsTableMap.put(str, strArr2);
            sTextsTableToLocaleMap.put(strArr2, str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String getText(String str, String[] strArr) {
        Integer num = sNameToIndexesMap.get(str);
        if (num == null) {
            throw new RuntimeException("Unknown text name=" + str + " locale=" + sTextsTableToLocaleMap.get(strArr));
        }
        int iIntValue = num.intValue();
        String str2 = iIntValue < strArr.length ? strArr[iIntValue] : null;
        if (str2 != null) {
            return str2;
        }
        if (iIntValue >= 0) {
            String[] strArr2 = f6052e;
            if (iIntValue < strArr2.length) {
                return strArr2[iIntValue];
            }
        }
        throw new RuntimeException("Illegal index=" + iIntValue + " for name=" + str + " locale=" + sTextsTableToLocaleMap.get(strArr));
    }

    /* JADX INFO: renamed from: a */
    public static String[] getTextsTable(Locale locale) {
        String string = locale.toString();
        if (sLocaleToTextsTableMap.containsKey(string)) {
            return sLocaleToTextsTableMap.get(string);
        }
        String language = locale.getLanguage();
        if (sLocaleToTextsTableMap.containsKey(language)) {
            return sLocaleToTextsTableMap.get(language);
        }
        return f6052e;
    }
}
