package com.amazon.rabbit.android.lasthundredyards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.lasthundredyards.R;
import com.amazon.rabbit.android.lasthundredyards.presentation.view.TouchImageView;
import com.amazon.rabbit.android.shared.view.DialogToolbar;

/* JADX INFO: loaded from: classes7.dex */
public final class LhyViewZoomableImageDialogBinding implements ViewBinding {

    @NonNull
    public final DialogToolbar dialogHeader;

    @NonNull
    public final TouchImageView expandedImage;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final LinearLayout zoomableImageLayout;

    private LhyViewZoomableImageDialogBinding(@NonNull LinearLayout linearLayout, @NonNull DialogToolbar dialogToolbar, @NonNull TouchImageView touchImageView, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.dialogHeader = dialogToolbar;
        this.expandedImage = touchImageView;
        this.zoomableImageLayout = linearLayout2;
    }

    @NonNull
    public static LhyViewZoomableImageDialogBinding bind(@NonNull View view) {
        int i2 = R.id.dialog_header;
        DialogToolbar dialogToolbar = (DialogToolbar) ViewBindings.findChildViewById(view, i2);
        if (dialogToolbar != null) {
            i2 = R.id.expanded_image;
            TouchImageView touchImageView = (TouchImageView) ViewBindings.findChildViewById(view, i2);
            if (touchImageView != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                return new LhyViewZoomableImageDialogBinding(linearLayout, dialogToolbar, touchImageView, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static LhyViewZoomableImageDialogBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LhyViewZoomableImageDialogBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.lhy_view_zoomable_image_dialog, viewGroup, false);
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
