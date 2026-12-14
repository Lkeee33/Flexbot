package com.amazon.rabbit.pickupprerequisites.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.pickupprerequisites.R;

/* JADX INFO: loaded from: classes16.dex */
public final class ViewPillBinding implements ViewBinding {

    @NonNull
    public final View pillAccentDot;

    @NonNull
    public final LinearLayout pillRoot;

    @NonNull
    public final MeridianText pillText;

    @NonNull
    private final LinearLayout rootView;

    private ViewPillBinding(@NonNull LinearLayout linearLayout, @NonNull View view, @NonNull LinearLayout linearLayout2, @NonNull MeridianText meridianText) {
        this.rootView = linearLayout;
        this.pillAccentDot = view;
        this.pillRoot = linearLayout2;
        this.pillText = meridianText;
    }

    @NonNull
    public static ViewPillBinding bind(@NonNull View view) {
        int i2 = R.id.pill_accent_dot;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i3 = R.id.pill_text;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i3);
            if (meridianText != null) {
                return new ViewPillBinding(linearLayout, viewFindChildViewById, linearLayout, meridianText);
            }
            i2 = i3;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewPillBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewPillBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_pill, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
