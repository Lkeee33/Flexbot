package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.activityhub.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ComplimentsWidgetItemBinding implements ViewBinding {

    @NonNull
    public final ImageView complimentBadgeIcon;

    @NonNull
    public final MeridianText complimentBadgeText;

    @NonNull
    public final MeridianText complimentCountText;

    @NonNull
    public final FrameLayout complimentImageAndText;

    @NonNull
    private final FrameLayout rootView;

    private ComplimentsWidgetItemBinding(@NonNull FrameLayout frameLayout, @NonNull ImageView imageView, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.complimentBadgeIcon = imageView;
        this.complimentBadgeText = meridianText;
        this.complimentCountText = meridianText2;
        this.complimentImageAndText = frameLayout2;
    }

    @NonNull
    public static ComplimentsWidgetItemBinding bind(@NonNull View view) {
        int i2 = R.id.complimentBadgeIcon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.complimentBadgeText;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                i2 = R.id.complimentCountText;
                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText2 != null) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    return new ComplimentsWidgetItemBinding(frameLayout, imageView, meridianText, meridianText2, frameLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ComplimentsWidgetItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ComplimentsWidgetItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.compliments_widget_item, viewGroup, false);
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
