package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.activityhub.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubShareButtonBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final MeridianButton shareButton;

    private ViewActivityhubShareButtonBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianButton meridianButton) {
        this.rootView = linearLayout;
        this.shareButton = meridianButton;
    }

    @NonNull
    public static ViewActivityhubShareButtonBinding bind(@NonNull View view) {
        int i2 = R.id.shareButton;
        MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
        if (meridianButton != null) {
            return new ViewActivityhubShareButtonBinding((LinearLayout) view, meridianButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubShareButtonBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubShareButtonBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_share_button, viewGroup, false);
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
