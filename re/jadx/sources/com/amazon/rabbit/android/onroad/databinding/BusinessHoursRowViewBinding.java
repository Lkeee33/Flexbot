package com.amazon.rabbit.android.onroad.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.onroad.R;

/* JADX INFO: loaded from: classes8.dex */
public final class BusinessHoursRowViewBinding implements ViewBinding {

    @NonNull
    public final MeridianText businessHoursRowDay;

    @NonNull
    public final ImageView businessHoursRowIcon;

    @NonNull
    public final MeridianText businessHoursRowTime;

    @NonNull
    private final RelativeLayout rootView;

    private BusinessHoursRowViewBinding(@NonNull RelativeLayout relativeLayout, @NonNull MeridianText meridianText, @NonNull ImageView imageView, @NonNull MeridianText meridianText2) {
        this.rootView = relativeLayout;
        this.businessHoursRowDay = meridianText;
        this.businessHoursRowIcon = imageView;
        this.businessHoursRowTime = meridianText2;
    }

    @NonNull
    public static BusinessHoursRowViewBinding bind(@NonNull View view) {
        int i2 = R.id.business_hours_row_day;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.business_hours_row_icon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                i2 = R.id.business_hours_row_time;
                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText2 != null) {
                    return new BusinessHoursRowViewBinding((RelativeLayout) view, meridianText, imageView, meridianText2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static BusinessHoursRowViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static BusinessHoursRowViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.business_hours_row_view, viewGroup, false);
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
