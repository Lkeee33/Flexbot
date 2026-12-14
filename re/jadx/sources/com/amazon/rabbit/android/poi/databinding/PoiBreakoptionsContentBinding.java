package com.amazon.rabbit.android.poi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.poi.R;

/* JADX INFO: loaded from: classes9.dex */
public final class PoiBreakoptionsContentBinding implements ViewBinding {

    @NonNull
    public final MeridianText breakSelectionMessage;

    @NonNull
    private final LinearLayout rootView;

    private PoiBreakoptionsContentBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText) {
        this.rootView = linearLayout;
        this.breakSelectionMessage = meridianText;
    }

    @NonNull
    public static PoiBreakoptionsContentBinding bind(@NonNull View view) {
        int i2 = R.id.break_selection_message;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            return new PoiBreakoptionsContentBinding((LinearLayout) view, meridianText);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static PoiBreakoptionsContentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PoiBreakoptionsContentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.poi_breakoptions_content, viewGroup, false);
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
