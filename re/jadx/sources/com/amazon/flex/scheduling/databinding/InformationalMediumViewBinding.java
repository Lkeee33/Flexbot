package com.amazon.flex.scheduling.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.flex.scheduling.R;
import com.amazon.meridian.text.MeridianText;

/* JADX INFO: loaded from: classes23.dex */
public final class InformationalMediumViewBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ImageView schedulingInformationalMediumImageView;

    @NonNull
    public final LinearLayout schedulingInformationalMediumLinearLayout;

    @NonNull
    public final MeridianText schedulingInformationalMediumTextView;

    private InformationalMediumViewBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout2, @NonNull MeridianText meridianText) {
        this.rootView = linearLayout;
        this.schedulingInformationalMediumImageView = imageView;
        this.schedulingInformationalMediumLinearLayout = linearLayout2;
        this.schedulingInformationalMediumTextView = meridianText;
    }

    @NonNull
    public static InformationalMediumViewBinding bind(@NonNull View view) {
        int i2 = R.id.scheduling_informational_medium_image_view;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i3 = R.id.scheduling_informational_medium_text_view;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i3);
            if (meridianText != null) {
                return new InformationalMediumViewBinding(linearLayout, imageView, linearLayout, meridianText);
            }
            i2 = i3;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static InformationalMediumViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static InformationalMediumViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.informational_medium_view, viewGroup, false);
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
