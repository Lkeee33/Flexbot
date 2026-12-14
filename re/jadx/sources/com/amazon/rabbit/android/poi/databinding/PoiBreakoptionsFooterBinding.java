package com.amazon.rabbit.android.poi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.android.poi.R;

/* JADX INFO: loaded from: classes9.dex */
public final class PoiBreakoptionsFooterBinding implements ViewBinding {

    @NonNull
    public final MeridianButton cancelButton;

    @NonNull
    public final MeridianButton mealBreakButton;

    @NonNull
    public final MeridianButton restBreakButton;

    @NonNull
    private final LinearLayout rootView;

    private PoiBreakoptionsFooterBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianButton meridianButton, @NonNull MeridianButton meridianButton2, @NonNull MeridianButton meridianButton3) {
        this.rootView = linearLayout;
        this.cancelButton = meridianButton;
        this.mealBreakButton = meridianButton2;
        this.restBreakButton = meridianButton3;
    }

    @NonNull
    public static PoiBreakoptionsFooterBinding bind(@NonNull View view) {
        int i2 = R.id.cancel_button;
        MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
        if (meridianButton != null) {
            i2 = R.id.meal_break_button;
            MeridianButton meridianButton2 = (MeridianButton) ViewBindings.findChildViewById(view, i2);
            if (meridianButton2 != null) {
                i2 = R.id.rest_break_button;
                MeridianButton meridianButton3 = (MeridianButton) ViewBindings.findChildViewById(view, i2);
                if (meridianButton3 != null) {
                    return new PoiBreakoptionsFooterBinding((LinearLayout) view, meridianButton, meridianButton2, meridianButton3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static PoiBreakoptionsFooterBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PoiBreakoptionsFooterBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.poi_breakoptions_footer, viewGroup, false);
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
