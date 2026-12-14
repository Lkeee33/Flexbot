package com.amazon.rabbit.android.breaks.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.breaks.R;

/* JADX INFO: loaded from: classes28.dex */
public final class FloatingDebugButtonBinding implements ViewBinding {

    @NonNull
    public final MeridianText debugButtonText;

    @NonNull
    private final FrameLayout rootView;

    private FloatingDebugButtonBinding(@NonNull FrameLayout frameLayout, @NonNull MeridianText meridianText) {
        this.rootView = frameLayout;
        this.debugButtonText = meridianText;
    }

    @NonNull
    public static FloatingDebugButtonBinding bind(@NonNull View view) {
        int i2 = R.id.debug_button_text;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            return new FloatingDebugButtonBinding((FrameLayout) view, meridianText);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FloatingDebugButtonBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FloatingDebugButtonBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.floating_debug_button, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
