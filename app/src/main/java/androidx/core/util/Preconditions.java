package androidx.core.util;

import java.util.Locale;

/**
 * Stand-in for the class of the same name in androidx.core, holding only the two methods that
 * androidx.autofill calls. androidx.core itself is left out of the build because it contains
 * classes that are also in the support library this app is built on (see app/build.gradle).
 * Delete this file when the project moves to AndroidX.
 */
public final class Preconditions {
    private Preconditions() {
    }

    public static <T> T checkNotNull(T reference, Object errorMessage) {
        if (reference == null) {
            throw new NullPointerException(String.valueOf(errorMessage));
        }
        return reference;
    }

    public static int checkArgumentInRange(int value, int lower, int upper, String valueName) {
        if (value < lower) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", valueName, lower, upper));
        }
        if (value > upper) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", valueName, lower, upper));
        }
        return value;
    }
}
