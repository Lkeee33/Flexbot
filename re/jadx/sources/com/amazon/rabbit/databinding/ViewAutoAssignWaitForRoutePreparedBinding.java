package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.progresstracker.MeridianProgressTracker;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewAutoAssignWaitForRoutePreparedBinding implements ViewBinding {

    @NonNull
    public final ImageView coverImage;

    @NonNull
    public final MeridianProgressTracker progressTracker;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final RelativeLayout routeProgressToolbar;

    @NonNull
    public final MeridianText screenDescription;

    @NonNull
    public final MeridianText screenTitle;

    private ViewAutoAssignWaitForRoutePreparedBinding(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull MeridianProgressTracker meridianProgressTracker, @NonNull RelativeLayout relativeLayout2, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = relativeLayout;
        this.coverImage = imageView;
        this.progressTracker = meridianProgressTracker;
        this.routeProgressToolbar = relativeLayout2;
        this.screenDescription = meridianText;
        this.screenTitle = meridianText2;
    }

    @NonNull
    public static ViewAutoAssignWaitForRoutePreparedBinding bind(@NonNull View view) {
        int i2 = R.id.cover_image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.progress_tracker;
            MeridianProgressTracker meridianProgressTracker = (MeridianProgressTracker) ViewBindings.findChildViewById(view, i2);
            if (meridianProgressTracker != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i2 = R.id.screen_description;
                MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText != null) {
                    i2 = R.id.screen_title;
                    MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText2 != null) {
                        return new ViewAutoAssignWaitForRoutePreparedBinding(relativeLayout, imageView, meridianProgressTracker, relativeLayout, meridianText, meridianText2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewAutoAssignWaitForRoutePreparedBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewAutoAssignWaitForRoutePreparedBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_auto_assign_wait_for_route_prepared, viewGroup, false);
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
