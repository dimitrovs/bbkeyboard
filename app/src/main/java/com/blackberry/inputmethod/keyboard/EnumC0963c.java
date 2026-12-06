package com.blackberry.inputmethod.keyboard;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.c */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC0963c {
    HIDDEN("hidden", 0),
    TOP_RIGHT_CORNER("topRightCorner", 1),
    TOP_LEFT_CORNER("topLeftCorner", 2),
    BOTTOM_RIGHT_CORNER("bottomRightCorner", 3),
    BOTTOM_LEFT_CORNER("bottomLeftCorner", 4);


    /* JADX INFO: renamed from: f */
    private final String f5297f;

    /* JADX INFO: renamed from: g */
    private final int f5298g;

    EnumC0963c(String str, int i) {
        this.f5297f = str;
        this.f5298g = i;
    }

    /* JADX INFO: renamed from: a */
    public int m6587a() {
        return this.f5298g;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f5297f;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC0963c m6586a(int i) {
        switch (i) {
            case 0:
                return HIDDEN;
            case 1:
                return TOP_RIGHT_CORNER;
            case 2:
                return TOP_LEFT_CORNER;
            case 3:
                return BOTTOM_RIGHT_CORNER;
            case 4:
                return BOTTOM_LEFT_CORNER;
            default:
                throw new IllegalArgumentException("Invalid display style value: " + i);
        }
    }
}
