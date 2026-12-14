package com.withpersona.sdk2.inquiry.governmentid.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Space;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.withpersona.sdk2.camera.camera2.Camera2PreviewView;
import com.withpersona.sdk2.inquiry.governmentid.R$id;
import com.withpersona.sdk2.inquiry.governmentid.R$layout;
import com.withpersona.sdk2.inquiry.governmentid.captureTips.StaticCaptureTipsView;
import com.withpersona.sdk2.inquiry.governmentid.view.ScanningView;
import com.withpersona.sdk2.inquiry.shared.ui.Pi2NavigationBar;
import com.withpersona.sdk2.inquiry.shared.ui.SpotlightView;
import com.withpersona.sdk2.inquiry.shared.ui.ThemeableLottieAnimationView;

/* JADX INFO: loaded from: classes19.dex */
public final class Pi2GovernmentidCameraBinding implements ViewBinding {

    @NonNull
    public final Camera2PreviewView camera2Preview;

    @NonNull
    public final ProgressBar cameraInitializingProgressBar;

    @NonNull
    public final ConstraintLayout cameraView;

    @NonNull
    public final Button captureButton;

    @NonNull
    public final TextView captureTips;

    @NonNull
    public final TextView description;

    @NonNull
    public final TextView disclaimer;

    @NonNull
    public final LinearLayout disclaimerLayout;

    @NonNull
    public final Guideline endGuideline;

    @NonNull
    public final ToggleButton flashlightToggle;

    @NonNull
    public final TextView hint;

    @NonNull
    public final FrameLayout innerContentView;

    @NonNull
    public final Pi2NavigationBar navigationBar;

    @NonNull
    public final View overlay;

    @NonNull
    public final ImageView overlayGuide;

    @NonNull
    public final ConstraintLayout overlayHint;

    @NonNull
    public final ThemeableLottieAnimationView overlayIcon;

    @NonNull
    public final ConstraintLayout overlayIconContainer;

    @NonNull
    public final TextView overlayText;

    @NonNull
    public final FrameLayout previewContainer;

    @NonNull
    public final View previewDim;

    @NonNull
    public final PreviewView previewView;

    @NonNull
    public final ProgressBar progressBar;

    @NonNull
    public final FrameLayout rootView;

    @NonNull
    public final LottieAnimationView scanningAnimation;

    @NonNull
    public final ScanningView scanningView;

    @NonNull
    public final SpotlightView spotlightView;

    @NonNull
    public final Guideline startGuideline;

    @NonNull
    public final StaticCaptureTipsView staticCaptureTips;

    @NonNull
    public final TextView title;

    @NonNull
    public final TextView watermark;

    public Pi2GovernmentidCameraBinding(@NonNull FrameLayout frameLayout, @NonNull Camera2PreviewView camera2PreviewView, @NonNull ProgressBar progressBar, @NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull LinearLayout linearLayout, @NonNull Guideline guideline, @NonNull ToggleButton toggleButton, @NonNull TextView textView4, @NonNull FrameLayout frameLayout2, @NonNull Pi2NavigationBar pi2NavigationBar, @NonNull View view, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull ThemeableLottieAnimationView themeableLottieAnimationView, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView5, @NonNull FrameLayout frameLayout3, @NonNull View view2, @NonNull PreviewView previewView, @NonNull ProgressBar progressBar2, @NonNull LottieAnimationView lottieAnimationView, @NonNull ScanningView scanningView, @NonNull SpotlightView spotlightView, @NonNull Guideline guideline2, @NonNull StaticCaptureTipsView staticCaptureTipsView, @NonNull TextView textView6, @NonNull TextView textView7) {
        this.rootView = frameLayout;
        this.camera2Preview = camera2PreviewView;
        this.cameraInitializingProgressBar = progressBar;
        this.cameraView = constraintLayout;
        this.captureButton = button;
        this.captureTips = textView;
        this.description = textView2;
        this.disclaimer = textView3;
        this.disclaimerLayout = linearLayout;
        this.endGuideline = guideline;
        this.flashlightToggle = toggleButton;
        this.hint = textView4;
        this.innerContentView = frameLayout2;
        this.navigationBar = pi2NavigationBar;
        this.overlay = view;
        this.overlayGuide = imageView;
        this.overlayHint = constraintLayout2;
        this.overlayIcon = themeableLottieAnimationView;
        this.overlayIconContainer = constraintLayout3;
        this.overlayText = textView5;
        this.previewContainer = frameLayout3;
        this.previewDim = view2;
        this.previewView = previewView;
        this.progressBar = progressBar2;
        this.scanningAnimation = lottieAnimationView;
        this.scanningView = scanningView;
        this.spotlightView = spotlightView;
        this.startGuideline = guideline2;
        this.staticCaptureTips = staticCaptureTipsView;
        this.title = textView6;
        this.watermark = textView7;
    }

    @NonNull
    public static Pi2GovernmentidCameraBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i2 = R$id.bottom_spacer;
        if (((Space) ViewBindings.findChildViewById(view, i2)) != null) {
            i2 = R$id.camera2_preview;
            Camera2PreviewView camera2PreviewView = (Camera2PreviewView) ViewBindings.findChildViewById(view, i2);
            if (camera2PreviewView != null) {
                i2 = R$id.camera_initializing_progress_bar;
                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
                if (progressBar != null) {
                    i2 = R$id.camera_view;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                    if (constraintLayout != null) {
                        i2 = R$id.capture_button;
                        Button button = (Button) ViewBindings.findChildViewById(view, i2);
                        if (button != null) {
                            i2 = R$id.capture_button_spacer;
                            if (((Space) ViewBindings.findChildViewById(view, i2)) != null) {
                                i2 = R$id.capture_tips;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                                if (textView != null) {
                                    i2 = R$id.description;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                                    if (textView2 != null) {
                                        i2 = R$id.disclaimer;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                                        if (textView3 != null) {
                                            i2 = R$id.disclaimer_layout;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                            if (linearLayout != null) {
                                                i2 = R$id.end_guideline;
                                                Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i2);
                                                if (guideline != null) {
                                                    i2 = R$id.flashlight_toggle;
                                                    ToggleButton toggleButton = (ToggleButton) ViewBindings.findChildViewById(view, i2);
                                                    if (toggleButton != null) {
                                                        i2 = R$id.hint;
                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i2);
                                                        if (textView4 != null) {
                                                            i2 = R$id.inner_content_view;
                                                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                                                            if (frameLayout != null) {
                                                                i2 = R$id.navigation_bar;
                                                                Pi2NavigationBar pi2NavigationBar = (Pi2NavigationBar) ViewBindings.findChildViewById(view, i2);
                                                                if (pi2NavigationBar != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R$id.overlay))) != null) {
                                                                    i2 = R$id.overlay_guide;
                                                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                                                                    if (imageView != null) {
                                                                        i2 = R$id.overlay_hint;
                                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                                                                        if (constraintLayout2 != null) {
                                                                            i2 = R$id.overlay_icon;
                                                                            ThemeableLottieAnimationView themeableLottieAnimationView = (ThemeableLottieAnimationView) ViewBindings.findChildViewById(view, i2);
                                                                            if (themeableLottieAnimationView != null) {
                                                                                i2 = R$id.overlay_icon_container;
                                                                                ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                                                                                if (constraintLayout3 != null) {
                                                                                    i2 = R$id.overlay_text;
                                                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i2);
                                                                                    if (textView5 != null) {
                                                                                        i2 = R$id.preview_bottom;
                                                                                        if (((Barrier) ViewBindings.findChildViewById(view, i2)) != null) {
                                                                                            i2 = R$id.preview_container;
                                                                                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                                                                                            if (frameLayout2 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i2 = R$id.preview_dim))) != null) {
                                                                                                i2 = R$id.preview_top;
                                                                                                if (((Barrier) ViewBindings.findChildViewById(view, i2)) != null) {
                                                                                                    i2 = R$id.preview_view;
                                                                                                    PreviewView previewView = (PreviewView) ViewBindings.findChildViewById(view, i2);
                                                                                                    if (previewView != null) {
                                                                                                        i2 = R$id.progress_bar;
                                                                                                        ProgressBar progressBar2 = (ProgressBar) ViewBindings.findChildViewById(view, i2);
                                                                                                        if (progressBar2 != null) {
                                                                                                            i2 = R$id.scanning_animation;
                                                                                                            LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i2);
                                                                                                            if (lottieAnimationView != null) {
                                                                                                                i2 = R$id.scanning_view;
                                                                                                                ScanningView scanningView = (ScanningView) ViewBindings.findChildViewById(view, i2);
                                                                                                                if (scanningView != null) {
                                                                                                                    i2 = R$id.spotlight_view;
                                                                                                                    SpotlightView spotlightView = (SpotlightView) ViewBindings.findChildViewById(view, i2);
                                                                                                                    if (spotlightView != null) {
                                                                                                                        i2 = R$id.start_guideline;
                                                                                                                        Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i2);
                                                                                                                        if (guideline2 != null) {
                                                                                                                            i2 = R$id.static_capture_tips;
                                                                                                                            StaticCaptureTipsView staticCaptureTipsView = (StaticCaptureTipsView) ViewBindings.findChildViewById(view, i2);
                                                                                                                            if (staticCaptureTipsView != null) {
                                                                                                                                i2 = R$id.title;
                                                                                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i2);
                                                                                                                                if (textView6 != null) {
                                                                                                                                    i2 = R$id.top_spacer;
                                                                                                                                    if (((Space) ViewBindings.findChildViewById(view, i2)) != null) {
                                                                                                                                        i2 = R$id.watermark;
                                                                                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i2);
                                                                                                                                        if (textView7 != null) {
                                                                                                                                            return new Pi2GovernmentidCameraBinding((FrameLayout) view, camera2PreviewView, progressBar, constraintLayout, button, textView, textView2, textView3, linearLayout, guideline, toggleButton, textView4, frameLayout, pi2NavigationBar, viewFindChildViewById, imageView, constraintLayout2, themeableLottieAnimationView, constraintLayout3, textView5, frameLayout2, viewFindChildViewById2, previewView, progressBar2, lottieAnimationView, scanningView, spotlightView, guideline2, staticCaptureTipsView, textView6, textView7);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static Pi2GovernmentidCameraBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static Pi2GovernmentidCameraBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R$layout.pi2_governmentid_camera, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.rootView;
    }
}
