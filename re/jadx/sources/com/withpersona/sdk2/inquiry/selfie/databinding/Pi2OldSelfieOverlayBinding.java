package com.withpersona.sdk2.inquiry.selfie.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.withpersona.sdk2.inquiry.selfie.R$id;
import com.withpersona.sdk2.inquiry.selfie.R$layout;
import com.withpersona.sdk2.inquiry.selfie.view.Pi2CircleMaskView;
import com.withpersona.sdk2.inquiry.selfie.view.Pi2ProgressArcView;
import com.withpersona.sdk2.inquiry.shared.ui.ThemeableLottieAnimationView;

/* JADX INFO: loaded from: classes19.dex */
public final class Pi2OldSelfieOverlayBinding implements ViewBinding {

    @NonNull
    public final View blindsView;

    @NonNull
    public final Pi2CircleMaskView circleMask;

    @NonNull
    public final ThemeableLottieAnimationView hintAnimation;

    @NonNull
    public final ImageView hintImage;

    @NonNull
    public final View hintOverlayView;

    @NonNull
    public final View imageOverlayView;

    @NonNull
    public final Pi2ProgressArcView progressArc;

    @NonNull
    public final View rootView;

    public Pi2OldSelfieOverlayBinding(@NonNull View view, @NonNull View view2, @NonNull Pi2CircleMaskView pi2CircleMaskView, @NonNull ThemeableLottieAnimationView themeableLottieAnimationView, @NonNull ImageView imageView, @NonNull View view3, @NonNull View view4, @NonNull Pi2ProgressArcView pi2ProgressArcView) {
        this.rootView = view;
        this.blindsView = view2;
        this.circleMask = pi2CircleMaskView;
        this.hintAnimation = themeableLottieAnimationView;
        this.hintImage = imageView;
        this.hintOverlayView = view3;
        this.imageOverlayView = view4;
        this.progressArc = pi2ProgressArcView;
    }

    @NonNull
    public static Pi2OldSelfieOverlayBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i2 = R$id.blinds_view;
        View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById3 != null) {
            i2 = R$id.circle_mask;
            Pi2CircleMaskView pi2CircleMaskView = (Pi2CircleMaskView) ViewBindings.findChildViewById(view, i2);
            if (pi2CircleMaskView != null) {
                i2 = R$id.hint_animation;
                ThemeableLottieAnimationView themeableLottieAnimationView = (ThemeableLottieAnimationView) ViewBindings.findChildViewById(view, i2);
                if (themeableLottieAnimationView != null) {
                    i2 = R$id.hint_image;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                    if (imageView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R$id.hint_overlay_view))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i2 = R$id.image_overlay_view))) != null) {
                        i2 = R$id.progress_arc;
                        Pi2ProgressArcView pi2ProgressArcView = (Pi2ProgressArcView) ViewBindings.findChildViewById(view, i2);
                        if (pi2ProgressArcView != null) {
                            return new Pi2OldSelfieOverlayBinding(view, viewFindChildViewById3, pi2CircleMaskView, themeableLottieAnimationView, imageView, viewFindChildViewById, viewFindChildViewById2, pi2ProgressArcView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static Pi2OldSelfieOverlayBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R$layout.pi2_old_selfie_overlay, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.rootView;
    }
}
