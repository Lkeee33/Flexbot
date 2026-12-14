package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.view.ScanFeedbackView;
import com.amazon.rabbit.android.presentation.view.Viewfinder;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentCameraScannerBinding implements ViewBinding {

    @NonNull
    public final FrameLayout cameraScannerCaptureFragment;

    @NonNull
    public final ScanFeedbackView cameraScannerFeedbackView;

    @NonNull
    public final RelativeLayout cameraScannerFrame;

    @NonNull
    public final FrameLayout cameraScannerOverlayLayout;

    @NonNull
    public final TextView cameraScannerOverlayText;

    @NonNull
    public final ImageView directiveOverlayFlashIcon;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final Viewfinder viewFinderView;

    private FragmentCameraScannerBinding(@NonNull RelativeLayout relativeLayout, @NonNull FrameLayout frameLayout, @NonNull ScanFeedbackView scanFeedbackView, @NonNull RelativeLayout relativeLayout2, @NonNull FrameLayout frameLayout2, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull Viewfinder viewfinder) {
        this.rootView = relativeLayout;
        this.cameraScannerCaptureFragment = frameLayout;
        this.cameraScannerFeedbackView = scanFeedbackView;
        this.cameraScannerFrame = relativeLayout2;
        this.cameraScannerOverlayLayout = frameLayout2;
        this.cameraScannerOverlayText = textView;
        this.directiveOverlayFlashIcon = imageView;
        this.viewFinderView = viewfinder;
    }

    @NonNull
    public static FragmentCameraScannerBinding bind(@NonNull View view) {
        int i2 = R.id.camera_scanner_capture_fragment;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
        if (frameLayout != null) {
            i2 = R.id.camera_scanner_feedback_view;
            ScanFeedbackView scanFeedbackView = (ScanFeedbackView) ViewBindings.findChildViewById(view, i2);
            if (scanFeedbackView != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i2 = R.id.camera_scanner_overlay_layout;
                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                if (frameLayout2 != null) {
                    i2 = R.id.camera_scanner_overlay_text;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView != null) {
                        i2 = R.id.directive_overlay_flash_icon;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                        if (imageView != null) {
                            i2 = R.id.view_finder_view;
                            Viewfinder viewfinder = (Viewfinder) ViewBindings.findChildViewById(view, i2);
                            if (viewfinder != null) {
                                return new FragmentCameraScannerBinding(relativeLayout, frameLayout, scanFeedbackView, relativeLayout, frameLayout2, textView, imageView, viewfinder);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentCameraScannerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentCameraScannerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_camera_scanner, viewGroup, false);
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
