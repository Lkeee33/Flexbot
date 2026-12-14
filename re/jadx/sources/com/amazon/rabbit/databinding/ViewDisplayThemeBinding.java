package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;
import com.amazon.rds.buttongroup.RDSButtonGroup;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewDisplayThemeBinding implements ViewBinding {

    @NonNull
    public final RDSButtonGroup buttonGroup;

    @NonNull
    public final MeridianText hintText;

    @NonNull
    private final LinearLayout rootView;

    private ViewDisplayThemeBinding(@NonNull LinearLayout linearLayout, @NonNull RDSButtonGroup rDSButtonGroup, @NonNull MeridianText meridianText) {
        this.rootView = linearLayout;
        this.buttonGroup = rDSButtonGroup;
        this.hintText = meridianText;
    }

    @NonNull
    public static ViewDisplayThemeBinding bind(@NonNull View view) {
        int i2 = R.id.button_group;
        RDSButtonGroup rDSButtonGroup = (RDSButtonGroup) ViewBindings.findChildViewById(view, i2);
        if (rDSButtonGroup != null) {
            i2 = R.id.hint_text;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                return new ViewDisplayThemeBinding((LinearLayout) view, rDSButtonGroup, meridianText);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewDisplayThemeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewDisplayThemeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_display_theme, viewGroup, false);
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
