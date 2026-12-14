package com.amazon.rabbit.android.incidentreport.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.icon.MeridianIcon;
import com.amazon.rabbit.android.incidentreport.R;

/* JADX INFO: loaded from: classes5.dex */
public final class PhotoGuidanceBinding implements ViewBinding {

    @NonNull
    public final MeridianIcon closeButton;

    @NonNull
    public final LinearLayout guidanceContent;

    @NonNull
    private final LinearLayout rootView;

    private PhotoGuidanceBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianIcon meridianIcon, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.closeButton = meridianIcon;
        this.guidanceContent = linearLayout2;
    }

    @NonNull
    public static PhotoGuidanceBinding bind(@NonNull View view) {
        int i2 = R.id.close_button;
        MeridianIcon meridianIcon = (MeridianIcon) ViewBindings.findChildViewById(view, i2);
        if (meridianIcon != null) {
            i2 = R.id.guidance_content;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
            if (linearLayout != null) {
                return new PhotoGuidanceBinding((LinearLayout) view, meridianIcon, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static PhotoGuidanceBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PhotoGuidanceBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.photo_guidance, viewGroup, false);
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
