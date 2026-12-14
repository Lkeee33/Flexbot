package com.amazon.rabbit.databinding;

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
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class LoadingGuidanceOvPckageLayoutBinding implements ViewBinding {

    @NonNull
    public final ImageView loadingGuidanceHandleWithCareIcon;

    @NonNull
    public final ImageView loadingGuidancePackageIcon;

    @NonNull
    public final MeridianText loadingGuidancePackageName;

    @NonNull
    public final MeridianText loadingGuidancePackageSequence;

    @NonNull
    public final MeridianText loadingGuidanceSortZone;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final MeridianText scannableId;

    private LoadingGuidanceOvPckageLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3, @NonNull MeridianText meridianText4) {
        this.rootView = linearLayout;
        this.loadingGuidanceHandleWithCareIcon = imageView;
        this.loadingGuidancePackageIcon = imageView2;
        this.loadingGuidancePackageName = meridianText;
        this.loadingGuidancePackageSequence = meridianText2;
        this.loadingGuidanceSortZone = meridianText3;
        this.scannableId = meridianText4;
    }

    @NonNull
    public static LoadingGuidanceOvPckageLayoutBinding bind(@NonNull View view) {
        int i2 = R.id.loading_guidance_handle_with_care_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.loading_guidance_package_icon;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView2 != null) {
                i2 = R.id.loading_guidance_package_name;
                MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText != null) {
                    i2 = R.id.loading_guidance_package_sequence;
                    MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText2 != null) {
                        i2 = R.id.loading_guidance_sort_zone;
                        MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                        if (meridianText3 != null) {
                            i2 = R.id.scannable_id;
                            MeridianText meridianText4 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                            if (meridianText4 != null) {
                                return new LoadingGuidanceOvPckageLayoutBinding((LinearLayout) view, imageView, imageView2, meridianText, meridianText2, meridianText3, meridianText4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static LoadingGuidanceOvPckageLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LoadingGuidanceOvPckageLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.loading_guidance_ov_pckage_layout, viewGroup, false);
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
