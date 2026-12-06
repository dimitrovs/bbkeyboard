package com.blackberry.inputmethod.core;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.IBinder;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.compat.InputMethodManagerCompatWrapper;
import com.blackberry.inputmethod.core.multilanguageinput.C0708c;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.utils.C0859a;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.C0896p;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.y */
/* JADX INFO: loaded from: classes.dex */
public class RichInputMethodManager {

    /* JADX INFO: renamed from: d */
    private static final String TAG = "y";

    /* JADX INFO: renamed from: e */
    private static final RichInputMethodManager sInstance = new RichInputMethodManager();

    /* JADX INFO: renamed from: a */
    final HashMap<InputMethodInfo, List<InputMethodSubtype>> f4608a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    final HashMap<InputMethodInfo, List<InputMethodSubtype>> f4609b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    final ArrayList<InputMethodSubtype> f4610c = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    private InputMethodManagerCompatWrapper mImmWrapper;

    /* JADX INFO: renamed from: g */
    private InputMethodInfoCache mInputMethodInfoCache;

    private RichInputMethodManager() {
    }

    /* JADX INFO: renamed from: a */
    public static RichInputMethodManager getInstance() {
        sInstance.m5875j();
        return sInstance;
    }

    /* JADX INFO: renamed from: a */
    public static void init(Context context) {
        sInstance.initInternal(context);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5870b() {
        return sInstance.isInitialized();
    }

    /* JADX INFO: renamed from: i */
    private synchronized boolean isInitialized() {
        return this.mImmWrapper != null;
    }

    /* JADX INFO: renamed from: j */
    private void m5875j() {
        if (isInitialized()) {
            return;
        }
        throw new RuntimeException(TAG + " is used before initialization");
    }

    /* JADX INFO: renamed from: c */
    private synchronized void initInternal(Context context) {
        if (isInitialized()) {
            return;
        }
        this.mImmWrapper = new InputMethodManagerCompatWrapper(context);
        this.mInputMethodInfoCache = new InputMethodInfoCache(context.getPackageName());
        SubtypeLocaleUtils.m5616a(context);
        if (C0896p.m5749a()) {
            setAdditionalInputMethodSubtypes(getAdditionalSubtypes(context));
        }
    }

    /* JADX INFO: renamed from: b */
    public InputMethodSubtype[] getAdditionalSubtypes(Context context) {
        SubtypeLocaleUtils.m5616a(context);
        ArrayList arrayList = new ArrayList();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        arrayList.addAll(Arrays.asList(C0859a.m5504a(Settings.m5024j(defaultSharedPreferences, context.getResources()))));
        arrayList.addAll(C0708c.m4743a(defaultSharedPreferences));
        return (InputMethodSubtype[]) arrayList.toArray(new InputMethodSubtype[arrayList.size()]);
    }

    /* JADX INFO: renamed from: c */
    public InputMethodManager getInputMethodManager() {
        m5875j();
        return this.mImmWrapper.f3172a;
    }

    /* JADX INFO: renamed from: a */
    public List<InputMethodSubtype> getMyEnabledInputMethodSubtypeList(boolean z) {
        return getEnabledInputMethodSubtypeList(getInputMethodInfoOfThisIme(), z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m5881a(IBinder iBinder, boolean z) {
        if (this.mImmWrapper.switchToNextInputMethod(iBinder, z) || m5872b(iBinder, z)) {
            return true;
        }
        return m5871b(iBinder);
    }

    /* JADX INFO: renamed from: b */
    private boolean m5872b(IBinder iBinder, boolean z) {
        InputMethodSubtype currentInputMethodSubtype = this.mImmWrapper.f3172a.getCurrentInputMethodSubtype();
        List<InputMethodSubtype> myEnabledInputMethodSubtypeList = getMyEnabledInputMethodSubtypeList(true);
        int subtypeIndexInList = getSubtypeIndexInList(currentInputMethodSubtype, myEnabledInputMethodSubtypeList);
        if (subtypeIndexInList == -1) {
            Log.w(TAG, "Can't find current subtype in enabled subtypes");
            return false;
        }
        int size = (subtypeIndexInList + 1) % myEnabledInputMethodSubtypeList.size();
        if (size <= subtypeIndexInList && !z) {
            return false;
        }
        setInputMethodAndSubtype(iBinder, myEnabledInputMethodSubtypeList.get(size));
        return true;
    }

    /* JADX INFO: renamed from: b */
    private boolean m5871b(IBinder iBinder) {
        InputMethodManager inputMethodManager = this.mImmWrapper.f3172a;
        List<InputMethodInfo> enabledInputMethodList = inputMethodManager.getEnabledInputMethodList();
        int imiIndexInList = getImiIndexInList(getInputMethodInfoOfThisIme(), enabledInputMethodList);
        if (imiIndexInList == -1) {
            Log.w(TAG, "Can't find current IME in enabled IMEs: IME package=" + getInputMethodInfoOfThisIme().getPackageName());
            return false;
        }
        InputMethodInfo nextNonAuxiliaryIme = getNextNonAuxiliaryIme(imiIndexInList, enabledInputMethodList);
        List<InputMethodSubtype> enabledInputMethodSubtypeList = getEnabledInputMethodSubtypeList(nextNonAuxiliaryIme, true);
        if (enabledInputMethodSubtypeList.isEmpty()) {
            inputMethodManager.setInputMethod(iBinder, nextNonAuxiliaryIme.getId());
            return true;
        }
        inputMethodManager.setInputMethodAndSubtype(iBinder, nextNonAuxiliaryIme.getId(), enabledInputMethodSubtypeList.get(0));
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static int getImiIndexInList(InputMethodInfo inputMethodInfo, List<InputMethodInfo> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).equals(inputMethodInfo)) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    private static InputMethodInfo getNextNonAuxiliaryIme(int i, List<InputMethodInfo> list) {
        int size = list.size();
        for (int i2 = 1; i2 < size; i2++) {
            InputMethodInfo inputMethodInfo = list.get((i + i2) % size);
            if (!isAuxiliaryIme(inputMethodInfo)) {
                return inputMethodInfo;
            }
        }
        return list.get(i);
    }

    /* JADX INFO: renamed from: a */
    private static boolean isAuxiliaryIme(InputMethodInfo inputMethodInfo) {
        int subtypeCount = inputMethodInfo.getSubtypeCount();
        if (subtypeCount == 0) {
            return false;
        }
        for (int i = 0; i < subtypeCount; i++) {
            if (!inputMethodInfo.getSubtypeAt(i).isAuxiliary()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.y$a */
    private class InputMethodInfoCache {

        /* JADX INFO: renamed from: b */
        private final String mImePackageName;

        /* JADX INFO: renamed from: c */
        private InputMethodInfo mCachedValue;

        public InputMethodInfoCache(String str) {
            this.mImePackageName = str;
        }

        /* JADX INFO: renamed from: a */
        public synchronized InputMethodInfo get() {
            if (this.mCachedValue == null) {
                for (InputMethodInfo inputMethodInfo : RichInputMethodManager.this.mImmWrapper.f3172a.getInputMethodList()) {
                    if (inputMethodInfo.getPackageName().equals(this.mImePackageName)) {
                        this.mCachedValue = inputMethodInfo;
                        return inputMethodInfo;
                    }
                }
                throw new RuntimeException("Input method id for " + this.mImePackageName + " not found.");
            }
            return this.mCachedValue;
        }

        /* JADX INFO: renamed from: b */
        public synchronized void clear() {
            this.mCachedValue = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public InputMethodInfo getInputMethodInfoOfThisIme() {
        try {
            return this.mInputMethodInfoCache.get();
        } catch (RuntimeException e) {
            C0861ab.m5531b(TAG, e, "getInputMethodInfoOfThisIme() failed to get InputMethodInfo.");
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public String getInputMethodIdOfThisIme() {
        return getInputMethodInfoOfThisIme().getId();
    }

    /* JADX INFO: renamed from: a */
    public boolean m5883a(InputMethodSubtype inputMethodSubtype) {
        return checkIfSubtypeBelongsToImeAndEnabled(getInputMethodInfoOfThisIme(), inputMethodSubtype);
    }

    /* JADX INFO: renamed from: b */
    public boolean m5884b(InputMethodSubtype inputMethodSubtype) {
        return m5883a(inputMethodSubtype) && !checkIfSubtypeBelongsToList(inputMethodSubtype, getMyEnabledInputMethodSubtypeList(false));
    }

    /* JADX INFO: renamed from: a */
    public boolean checkIfSubtypeBelongsToImeAndEnabled(InputMethodInfo inputMethodInfo, InputMethodSubtype inputMethodSubtype) {
        return checkIfSubtypeBelongsToList(inputMethodSubtype, getEnabledInputMethodSubtypeList(inputMethodInfo, true));
    }

    /* JADX INFO: renamed from: a */
    private static boolean checkIfSubtypeBelongsToList(InputMethodSubtype inputMethodSubtype, List<InputMethodSubtype> list) {
        return getSubtypeIndexInList(inputMethodSubtype, list) != -1;
    }

    /* JADX INFO: renamed from: b */
    private static int getSubtypeIndexInList(InputMethodSubtype inputMethodSubtype, List<InputMethodSubtype> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).equals(inputMethodSubtype)) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public InputMethodSubtype getCurrentInputMethodSubtype(InputMethodSubtype inputMethodSubtype) {
        InputMethodSubtype currentInputMethodSubtype = this.mImmWrapper.f3172a.getCurrentInputMethodSubtype();
        return currentInputMethodSubtype != null ? currentInputMethodSubtype : inputMethodSubtype;
    }

    /* JADX INFO: renamed from: b */
    public boolean m5885b(boolean z) {
        return hasMultipleEnabledSubtypes(z, this.mImmWrapper.f3172a.getEnabledInputMethodList());
    }

    /* JADX INFO: renamed from: c */
    public boolean m5889c(boolean z) {
        return hasMultipleEnabledSubtypes(z, Collections.singletonList(getInputMethodInfoOfThisIme()));
    }

    /* JADX INFO: renamed from: a */
    private boolean hasMultipleEnabledSubtypes(boolean z, List<InputMethodInfo> list) {
        int i = 0;
        for (InputMethodInfo inputMethodInfo : list) {
            if (i > 1) {
                return true;
            }
            List<InputMethodSubtype> enabledInputMethodSubtypeList = getEnabledInputMethodSubtypeList(inputMethodInfo, true);
            if (enabledInputMethodSubtypeList.isEmpty()) {
                i++;
            } else {
                Iterator<InputMethodSubtype> it = enabledInputMethodSubtypeList.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    if (it.next().isAuxiliary()) {
                        i2++;
                    }
                }
                if (enabledInputMethodSubtypeList.size() - i2 > 0 || (z && i2 > 1)) {
                    i++;
                }
            }
        }
        if (i > 1) {
            return true;
        }
        Iterator<InputMethodSubtype> it2 = getMyEnabledInputMethodSubtypeList(true).iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            if ("keyboard".equals(it2.next().getMode())) {
                i3++;
            }
        }
        return i3 > 1;
    }

    /* JADX INFO: renamed from: a */
    public InputMethodSubtype findSubtypeByLocaleAndKeyboardLayoutSet(String str, String str2) {
        InputMethodInfo inputMethodInfoOfThisIme = getInputMethodInfoOfThisIme();
        if (inputMethodInfoOfThisIme == null) {
            return null;
        }
        int subtypeCount = inputMethodInfoOfThisIme.getSubtypeCount();
        for (int i = 0; i < subtypeCount; i++) {
            InputMethodSubtype subtypeAt = inputMethodInfoOfThisIme.getSubtypeAt(i);
            String strM5628e = SubtypeLocaleUtils.m5628e(subtypeAt);
            if (str.equals(subtypeAt.getLocale()) && str2.equals(strM5628e)) {
                return subtypeAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void setInputMethodAndSubtype(IBinder iBinder, InputMethodSubtype inputMethodSubtype) {
        this.mImmWrapper.f3172a.setInputMethodAndSubtype(iBinder, getInputMethodIdOfThisIme(), inputMethodSubtype);
    }

    /* JADX INFO: renamed from: a */
    public void setAdditionalInputMethodSubtypes(InputMethodSubtype[] inputMethodSubtypeArr) {
        InputMethodInfo inputMethodInfoOfThisIme = getInputMethodInfoOfThisIme();
        if (inputMethodInfoOfThisIme != null) {
            this.mImmWrapper.f3172a.setAdditionalInputMethodSubtypes(inputMethodInfoOfThisIme.getId(), inputMethodSubtypeArr);
        }
        m5895h();
    }

    /* JADX INFO: renamed from: a */
    private List<InputMethodSubtype> getEnabledInputMethodSubtypeList(InputMethodInfo inputMethodInfo, boolean z) {
        HashMap<InputMethodInfo, List<InputMethodSubtype>> map = z ? this.f4608a : this.f4609b;
        List<InputMethodSubtype> list = map.get(inputMethodInfo);
        if (list != null) {
            return list;
        }
        List<InputMethodSubtype> enabledInputMethodSubtypeList = this.mImmWrapper.f3172a.getEnabledInputMethodSubtypeList(inputMethodInfo, z);
        map.put(inputMethodInfo, enabledInputMethodSubtypeList);
        return enabledInputMethodSubtypeList;
    }

    /* JADX INFO: renamed from: f */
    public InputMethodSubtype m5893f() {
        return this.mImmWrapper.f3172a.getLastInputMethodSubtype();
    }

    /* JADX INFO: renamed from: d */
    public void m5891d(InputMethodSubtype inputMethodSubtype) {
        if (this.f4610c.isEmpty()) {
            this.f4610c.add(m5893f());
        }
        this.f4610c.add(inputMethodSubtype);
    }

    /* JADX INFO: renamed from: g */
    public ArrayList<InputMethodSubtype> m5894g() {
        return this.f4610c;
    }

    /* JADX INFO: renamed from: h */
    public void m5895h() {
        this.f4608a.clear();
        this.f4609b.clear();
        this.mInputMethodInfoCache.clear();
    }

    /* JADX INFO: renamed from: a */
    public boolean m5880a(IBinder iBinder) {
        return this.mImmWrapper.shouldOfferSwitchingToNextInputMethod(iBinder);
    }

    @UsedForTesting
    public void setInputMethodManager(InputMethodManager inputMethodManager) {
        if (inputMethodManager != null) {
            this.mImmWrapper.f3172a = inputMethodManager;
        } else {
            InputMethodManagerCompatWrapper inputMethodManagerCompatWrapper = this.mImmWrapper;
            inputMethodManagerCompatWrapper.f3172a = inputMethodManagerCompatWrapper.f3173b;
        }
    }
}
