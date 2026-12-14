package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ScanFeedbackViewBinding implements ViewBinding {

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final FrameLayout scanfeedbackFeedbackFrameLayout;

    @NonNull
    public final MeridianText scanfeedbackFeedbackTextview;

    @NonNull
    public final FrameLayout scanfeedbackOverlayLayout;

    @NonNull
    public final MeridianText scanfeedbackOverlayText;

    private ScanFeedbackViewBinding(@NonNull RelativeLayout relativeLayout, @NonNull FrameLayout frameLayout, @NonNull MeridianText meridianText, @NonNull FrameLayout frameLayout2, @NonNull MeridianText meridianText2) {
        this.rootView = relativeLayout;
        this.scanfeedbackFeedbackFrameLayout = frameLayout;
        this.scanfeedbackFeedbackTextview = meridianText;
        this.scanfeedbackOverlayLayout = frameLayout2;
        this.scanfeedbackOverlayText = meridianText2;
    }

    @NonNull
    public static ScanFeedbackViewBinding bind(@NonNull View view) {
        int i2 = R.id.scanfeedback_feedback_frame_layout;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
        if (frameLayout != null) {
            i2 = R.id.scanfeedback_feedback_textview;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                i2 = R.id.scanfeedback_overlay_layout;
                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                if (frameLayout2 != null) {
                    i2 = R.id.scanfeedback_overlay_text;
                    MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText2 != null) {
                        return new ScanFeedbackViewBinding((RelativeLayout) view, frameLayout, meridianText, frameLayout2, meridianText2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ScanFeedbackViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ScanFeedbackViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.scan_feedback_view, viewGroup, false);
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
