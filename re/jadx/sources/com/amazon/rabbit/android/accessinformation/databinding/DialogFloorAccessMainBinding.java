package com.amazon.rabbit.android.accessinformation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.divider.MeridianDivider;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.accessinformation.R;

/* JADX INFO: loaded from: classes27.dex */
public final class DialogFloorAccessMainBinding implements ViewBinding {

    @NonNull
    public final MeridianDivider divider;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final MeridianText secureFloorAccessHeader;

    @NonNull
    public final FrameLayout secureFloorAccessSceneHolder;

    private DialogFloorAccessMainBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianDivider meridianDivider, @NonNull MeridianText meridianText, @NonNull FrameLayout frameLayout) {
        this.rootView = linearLayout;
        this.divider = meridianDivider;
        this.secureFloorAccessHeader = meridianText;
        this.secureFloorAccessSceneHolder = frameLayout;
    }

    @NonNull
    public static DialogFloorAccessMainBinding bind(@NonNull View view) {
        int i2 = R.id.divider;
        MeridianDivider meridianDivider = (MeridianDivider) ViewBindings.findChildViewById(view, i2);
        if (meridianDivider != null) {
            i2 = R.id.secure_floor_access_header;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                i2 = R.id.secure_floor_access_scene_holder;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                if (frameLayout != null) {
                    return new DialogFloorAccessMainBinding((LinearLayout) view, meridianDivider, meridianText, frameLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static DialogFloorAccessMainBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogFloorAccessMainBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_floor_access_main, viewGroup, false);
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
