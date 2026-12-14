package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewCameraControlPanelBinding implements ViewBinding {

    @NonNull
    public final FrameLayout autoReasonSelectionView;

    @NonNull
    public final View bottomBar;

    @NonNull
    public final ConstraintLayout cameraControlPanel;

    @NonNull
    public final ImageButton flashIcon;

    @NonNull
    public final ImageView reticle;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final ImageButton shutterIcon;

    private ViewCameraControlPanelBinding(@NonNull ConstraintLayout constraintLayout, @NonNull FrameLayout frameLayout, @NonNull View view, @NonNull ConstraintLayout constraintLayout2, @NonNull ImageButton imageButton, @NonNull ImageView imageView, @NonNull ImageButton imageButton2) {
        this.rootView = constraintLayout;
        this.autoReasonSelectionView = frameLayout;
        this.bottomBar = view;
        this.cameraControlPanel = constraintLayout2;
        this.flashIcon = imageButton;
        this.reticle = imageView;
        this.shutterIcon = imageButton2;
    }

    @NonNull
    public static ViewCameraControlPanelBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i2 = R.id.auto_reason_selection_view;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
        if (frameLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.bottom_bar))) != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i2 = R.id.flash_icon;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i2);
            if (imageButton != null) {
                i2 = R.id.reticle;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView != null) {
                    i2 = R.id.shutter_icon;
                    ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i2);
                    if (imageButton2 != null) {
                        return new ViewCameraControlPanelBinding(constraintLayout, frameLayout, viewFindChildViewById, constraintLayout, imageButton, imageView, imageButton2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewCameraControlPanelBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewCameraControlPanelBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_camera_control_panel, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
