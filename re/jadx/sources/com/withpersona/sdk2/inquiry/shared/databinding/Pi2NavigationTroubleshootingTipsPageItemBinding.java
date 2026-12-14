package com.withpersona.sdk2.inquiry.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.withpersona.sdk2.inquiry.shared.R$id;
import com.withpersona.sdk2.inquiry.shared.R$layout;
import com.withpersona.sdk2.inquiry.shared.ui.ThemeableLottieAnimationView;

/* JADX INFO: loaded from: classes19.dex */
public final class Pi2NavigationTroubleshootingTipsPageItemBinding implements ViewBinding {

    @NonNull
    public final TextView description;

    @NonNull
    public final ThemeableLottieAnimationView lottieView;

    @NonNull
    public final LinearLayout rootView;

    public Pi2NavigationTroubleshootingTipsPageItemBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull ThemeableLottieAnimationView themeableLottieAnimationView) {
        this.rootView = linearLayout;
        this.description = textView;
        this.lottieView = themeableLottieAnimationView;
    }

    @NonNull
    public static Pi2NavigationTroubleshootingTipsPageItemBinding bind(@NonNull View view) {
        int i2 = R$id.description;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R$id.lottie_view;
            ThemeableLottieAnimationView themeableLottieAnimationView = (ThemeableLottieAnimationView) ViewBindings.findChildViewById(view, i2);
            if (themeableLottieAnimationView != null) {
                return new Pi2NavigationTroubleshootingTipsPageItemBinding((LinearLayout) view, textView, themeableLottieAnimationView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static Pi2NavigationTroubleshootingTipsPageItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static Pi2NavigationTroubleshootingTipsPageItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R$layout.pi2_navigation_troubleshooting_tips_page_item, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.rootView;
    }
}
