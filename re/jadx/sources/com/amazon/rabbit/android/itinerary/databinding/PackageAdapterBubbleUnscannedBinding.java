package com.amazon.rabbit.android.itinerary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.itinerary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class PackageAdapterBubbleUnscannedBinding implements ViewBinding {

    @NonNull
    public final ImageView packageBubbleHandleWithCareIcon;

    @NonNull
    public final ImageView packageBubbleIcon;

    @NonNull
    public final MeridianText packageBubbleText;

    @NonNull
    public final MeridianText packageIdText;

    @NonNull
    private final LinearLayout rootView;

    private PackageAdapterBubbleUnscannedBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = linearLayout;
        this.packageBubbleHandleWithCareIcon = imageView;
        this.packageBubbleIcon = imageView2;
        this.packageBubbleText = meridianText;
        this.packageIdText = meridianText2;
    }

    @NonNull
    public static PackageAdapterBubbleUnscannedBinding bind(@NonNull View view) {
        int i2 = R.id.package_bubble_handle_with_care_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.package_bubble_icon;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView2 != null) {
                i2 = R.id.package_bubble_text;
                MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText != null) {
                    i2 = R.id.package_id_text;
                    MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText2 != null) {
                        return new PackageAdapterBubbleUnscannedBinding((LinearLayout) view, imageView, imageView2, meridianText, meridianText2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static PackageAdapterBubbleUnscannedBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PackageAdapterBubbleUnscannedBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.package_adapter_bubble_unscanned, viewGroup, false);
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
