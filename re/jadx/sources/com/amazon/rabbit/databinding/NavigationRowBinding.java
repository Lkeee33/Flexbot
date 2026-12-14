package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class NavigationRowBinding implements ViewBinding {

    @NonNull
    public final MeridianText navigationRowAction;

    @NonNull
    public final FrameLayout navigationRowBorderBottom;

    @NonNull
    public final ImageView navigationRowIcon;

    @NonNull
    public final RelativeLayout navigationRowLayout;

    @NonNull
    public final MeridianText navigationRowTitle;

    @NonNull
    private final LinearLayout rootView;

    private NavigationRowBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull FrameLayout frameLayout, @NonNull ImageView imageView, @NonNull RelativeLayout relativeLayout, @NonNull MeridianText meridianText2) {
        this.rootView = linearLayout;
        this.navigationRowAction = meridianText;
        this.navigationRowBorderBottom = frameLayout;
        this.navigationRowIcon = imageView;
        this.navigationRowLayout = relativeLayout;
        this.navigationRowTitle = meridianText2;
    }

    @NonNull
    public static NavigationRowBinding bind(@NonNull View view) {
        int i2 = R.id.navigation_row_action;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.navigation_row_border_bottom;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
            if (frameLayout != null) {
                i2 = R.id.navigation_row_icon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView != null) {
                    i2 = R.id.navigation_row_layout;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
                    if (relativeLayout != null) {
                        i2 = R.id.navigation_row_title;
                        MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                        if (meridianText2 != null) {
                            return new NavigationRowBinding((LinearLayout) view, meridianText, frameLayout, imageView, relativeLayout, meridianText2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static NavigationRowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static NavigationRowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.navigation_row, viewGroup, false);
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
