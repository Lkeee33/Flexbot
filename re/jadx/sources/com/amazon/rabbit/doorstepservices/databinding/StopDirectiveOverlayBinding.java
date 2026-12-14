package com.amazon.rabbit.doorstepservices.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.doorstepservices.R;

/* JADX INFO: loaded from: classes15.dex */
public final class StopDirectiveOverlayBinding implements ViewBinding {

    @NonNull
    public final RelativeLayout directiveOverlayLayout;

    @NonNull
    public final MeridianText directiveOverlayPrimaryText;

    @NonNull
    public final MeridianText directiveOverlaySecondaryText;

    @NonNull
    private final RelativeLayout rootView;

    private StopDirectiveOverlayBinding(@NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = relativeLayout;
        this.directiveOverlayLayout = relativeLayout2;
        this.directiveOverlayPrimaryText = meridianText;
        this.directiveOverlaySecondaryText = meridianText2;
    }

    @NonNull
    public static StopDirectiveOverlayBinding bind(@NonNull View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i2 = R.id.directive_overlay_primary_text;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.directive_overlay_secondary_text;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                return new StopDirectiveOverlayBinding(relativeLayout, relativeLayout, meridianText, meridianText2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static StopDirectiveOverlayBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static StopDirectiveOverlayBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.stop_directive_overlay, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
