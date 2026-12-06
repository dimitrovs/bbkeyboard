package com.blackberry.inputmethod.core.settings.customsymbolpage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blackberry.keyboard.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.customsymbolpage.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0799a {
    /* JADX INFO: renamed from: a */
    public static void m5139a(Dialog dialog, Resources resources, Activity activity, View view, boolean z) {
        m5137a(activity, resources, dialog);
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(resources.getString(R.string.customize_symbol_layout_overlay_select_tab));
        arrayList.add(resources.getString(R.string.customize_symbol_layout_overlay_select_symbol));
        arrayList.add(resources.getString(R.string.customize_symbol_layout_overlay_select_key));
        arrayList.add(resources.getString(R.string.customize_symbol_overlay_option_menu_hint));
        ArrayList arrayList2 = new ArrayList(4);
        arrayList2.add((RelativeLayout) dialog.findViewById(R.id.custom_symbol_overlay_point_1));
        arrayList2.add((RelativeLayout) dialog.findViewById(R.id.custom_symbol_overlay_point_2));
        arrayList2.add((RelativeLayout) dialog.findViewById(R.id.custom_symbol_overlay_point_3));
        arrayList2.add((RelativeLayout) dialog.findViewById(R.id.custom_symbol_overlay_point_4));
        List<RelativeLayout.LayoutParams> listM5136a = m5136a(resources, view, z);
        ArrayList arrayList3 = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            RelativeLayout relativeLayout = (RelativeLayout) arrayList2.get(i);
            relativeLayout.setLayoutParams(listM5136a.get(i));
            ((TextView) relativeLayout.findViewById(R.id.overlay_point_text)).setText((CharSequence) arrayList.get(i));
            arrayList3.add(m5130a(relativeLayout));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(arrayList3);
        animatorSet.start();
        m5138a(dialog, 4);
    }

    /* JADX INFO: renamed from: a */
    private static void m5137a(Activity activity, Resources resources, Dialog dialog) {
        TypedValue typedValue = new TypedValue();
        if (activity.getTheme().resolveAttribute(android.R.attr.actionBarSize, typedValue, true)) {
            dialog.findViewById(R.id.overlay_title).setLayoutParams(new LinearLayout.LayoutParams(-1, TypedValue.complexToDimensionPixelSize(typedValue.data, resources.getDisplayMetrics())));
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m5138a(Dialog dialog, int i) {
        View viewFindViewById = dialog.findViewById(R.id.overlay_close_button);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(500L);
        alphaAnimation.setStartOffset((i * 2000) + 500);
        viewFindViewById.startAnimation(alphaAnimation);
    }

    /* JADX INFO: renamed from: a */
    private static Animator m5130a(View view) {
        View viewFindViewById = view.findViewById(R.id.empty_space_circle);
        View viewFindViewById2 = view.findViewById(R.id.empty_space_ripple);
        View viewFindViewById3 = view.findViewById(R.id.empty_space_under_circle);
        Animator animatorM5131a = m5131a(viewFindViewById, view.findViewById(R.id.overlay_point_text), view.findViewById(R.id.overlay_point_leader));
        Animator animatorM5140b = m5140b(viewFindViewById3);
        Animator animatorM5141c = m5141c(viewFindViewById2);
        Animator animatorM5142d = m5142d(viewFindViewById3);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(animatorM5131a, animatorM5140b, animatorM5141c, animatorM5142d);
        return animatorSet;
    }

    /* JADX INFO: renamed from: a */
    private static Animator m5131a(View view, View view2, View view3) {
        view2.setAlpha(0.0f);
        view.setAlpha(0.0f);
        view2.setVisibility(0);
        view.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        if (view3 != null) {
            view3.setAlpha(0.0f);
            view3.setVisibility(0);
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, ObjectAnimator.ofFloat(view3, "alpha", 0.0f, 1.0f));
        } else {
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        }
        animatorSet.setDuration(200L);
        return animatorSet;
    }

    /* JADX INFO: renamed from: b */
    private static Animator m5140b(View view) {
        view.setAlpha(0.0f);
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
        view.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 0.2f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 1.7f), ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 1.7f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat, animatorSet);
        animatorSet2.setDuration(700L);
        return animatorSet2;
    }

    /* JADX INFO: renamed from: c */
    private static Animator m5141c(View view) {
        view.setAlpha(0.0f);
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
        view.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 0.4f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 0.4f, 0.0f);
        objectAnimatorOfFloat2.setDuration(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 1.7f), ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 1.7f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat, animatorSet);
        animatorSet2.setDuration(700L);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playSequentially(animatorSet2, objectAnimatorOfFloat2);
        return animatorSet3;
    }

    /* JADX INFO: renamed from: d */
    private static Animator m5142d(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.2f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "scaleX", 1.7f, 1.0f), ObjectAnimator.ofFloat(view, "scaleY", 1.7f, 1.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat, animatorSet);
        animatorSet2.setDuration(100L);
        return animatorSet2;
    }

    /* JADX INFO: renamed from: a */
    private static List<RelativeLayout.LayoutParams> m5136a(Resources resources, View view, boolean z) {
        int dimension = (int) (resources.getDimension(R.dimen.config_symbol_overlay_bullet_diameter) / 2.0f);
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(m5133a(resources));
        arrayList.add(m5134a(resources, dimension));
        arrayList.add(m5135a(view, dimension, z));
        arrayList.add(m5132a());
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static RelativeLayout.LayoutParams m5133a(Resources resources) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(20, -1);
        layoutParams.addRule(15, -1);
        layoutParams.setMarginStart((int) resources.getDimension(R.dimen.config_symbol_list_tab_start_margin));
        return layoutParams;
    }

    /* JADX INFO: renamed from: a */
    private static RelativeLayout.LayoutParams m5134a(Resources resources, int i) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(20, -1);
        layoutParams.setMargins(0, (int) (((resources.getDimension(R.dimen.config_symbol_list_row_height) * (resources.getConfiguration().orientation == 1 ? 2.5f : 1.5f)) + resources.getDimension(R.dimen.config_symbol_list_margin)) - i), 0, 0);
        layoutParams.setMarginStart(((int) (((double) resources.getDimension(R.dimen.config_symbol_list_column_width)) * 0.5d)) - i);
        return layoutParams;
    }

    /* JADX INFO: renamed from: a */
    private static RelativeLayout.LayoutParams m5135a(View view, int i, boolean z) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(20, -1);
        layoutParams.addRule(15, -1);
        int width = (view == null || view.findViewById(R.id.tutorial_key) == null) ? 0 : ((int) (((double) view.findViewById(R.id.tutorial_key).getWidth()) * 1.5d)) - i;
        if (z) {
            layoutParams.setMarginStart(width);
        } else {
            layoutParams.setMarginEnd(width);
        }
        return layoutParams;
    }

    /* JADX INFO: renamed from: a */
    private static RelativeLayout.LayoutParams m5132a() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10, -1);
        layoutParams.addRule(21, -1);
        return layoutParams;
    }
}
