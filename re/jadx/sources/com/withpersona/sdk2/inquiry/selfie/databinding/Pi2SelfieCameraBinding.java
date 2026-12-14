package com.withpersona.sdk2.inquiry.selfie.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.withpersona.sdk2.camera.camera2.Camera2PreviewView;
import com.withpersona.sdk2.inquiry.selfie.R$id;
import com.withpersona.sdk2.inquiry.selfie.R$layout;
import com.withpersona.sdk2.inquiry.selfie.view.SelfieOverlayView;
import com.withpersona.sdk2.inquiry.shared.ui.Pi2NavigationBar;
import com.withpersona.sdk2.inquiry.shared.ui.SpotlightView;

/* JADX INFO: loaded from: classes19.dex */
public final class Pi2SelfieCameraBinding implements ViewBinding {

    @NonNull
    public final TextView autoCaptureDisclaimer;

    @NonNull
    public final CircularProgressIndicator autoCaptureProgressBar;

    @NonNull
    public final Space bottomSpace;

    @NonNull
    public final ImageView button;

    @NonNull
    public final Camera2PreviewView camera2Preview;

    @NonNull
    public final View cameraCover;

    @NonNull
    public final TextView captureSuccess;

    @NonNull
    public final TextView countdown;

    @NonNull
    public final View cover;

    @NonNull
    public final Guideline endGuideline;

    @NonNull
    public final FrameLayout finalizingCover;

    @NonNull
    public final TextView hintMessageBody;

    @NonNull
    public final TextView hintMessageTitle;

    @NonNull
    public final ProgressBar initializingProgressBar;

    @NonNull
    public final Pi2NavigationBar navigationBar;

    @NonNull
    public final ImageView nextCamera;

    @NonNull
    public final FrameLayout previewContainer;

    @NonNull
    public final PreviewView previewviewSelfieCamera;

    @NonNull
    public final TextView realTimeHint;

    @NonNull
    public final ConstraintLayout rootView_;

    @NonNull
    public final TextView selfieCaptureDisclaimer;

    @NonNull
    public final View selfieFlash;

    @NonNull
    public final SelfieOverlayView selfieOverlay;

    @NonNull
    public final SpotlightView spotlight;

    @NonNull
    public final Guideline startGuideline;

    @NonNull
    public final TextView title;

    @NonNull
    public final ImageView toggleFlash;

    @NonNull
    public final Space topSpace;

    @NonNull
    public final TextView watermark;

    public Pi2SelfieCameraBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull CircularProgressIndicator circularProgressIndicator, @NonNull Space space, @NonNull ImageView imageView, @NonNull Camera2PreviewView camera2PreviewView, @NonNull View view, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull View view2, @NonNull Guideline guideline, @NonNull FrameLayout frameLayout, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull ProgressBar progressBar, @NonNull Pi2NavigationBar pi2NavigationBar, @NonNull ImageView imageView2, @NonNull FrameLayout frameLayout2, @NonNull PreviewView previewView, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull View view3, @NonNull SelfieOverlayView selfieOverlayView, @NonNull SpotlightView spotlightView, @NonNull Guideline guideline2, @NonNull TextView textView8, @NonNull ImageView imageView3, @NonNull Space space2, @NonNull TextView textView9) {
        this.rootView_ = constraintLayout;
        this.autoCaptureDisclaimer = textView;
        this.autoCaptureProgressBar = circularProgressIndicator;
        this.bottomSpace = space;
        this.button = imageView;
        this.camera2Preview = camera2PreviewView;
        this.cameraCover = view;
        this.captureSuccess = textView2;
        this.countdown = textView3;
        this.cover = view2;
        this.endGuideline = guideline;
        this.finalizingCover = frameLayout;
        this.hintMessageBody = textView4;
        this.hintMessageTitle = textView5;
        this.initializingProgressBar = progressBar;
        this.navigationBar = pi2NavigationBar;
        this.nextCamera = imageView2;
        this.previewContainer = frameLayout2;
        this.previewviewSelfieCamera = previewView;
        this.realTimeHint = textView6;
        this.selfieCaptureDisclaimer = textView7;
        this.selfieFlash = view3;
        this.selfieOverlay = selfieOverlayView;
        this.spotlight = spotlightView;
        this.startGuideline = guideline2;
        this.title = textView8;
        this.toggleFlash = imageView3;
        this.topSpace = space2;
        this.watermark = textView9;
    }

    @NonNull
    public static Pi2SelfieCameraBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        int i2 = R$id.auto_capture_disclaimer;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R$id.auto_capture_progress_bar;
            CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) ViewBindings.findChildViewById(view, i2);
            if (circularProgressIndicator != null) {
                i2 = R$id.bottom_space;
                Space space = (Space) ViewBindings.findChildViewById(view, i2);
                if (space != null) {
                    i2 = R$id.button;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                    if (imageView != null) {
                        i2 = R$id.camera2_preview;
                        Camera2PreviewView camera2PreviewView = (Camera2PreviewView) ViewBindings.findChildViewById(view, i2);
                        if (camera2PreviewView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R$id.camera_cover))) != null) {
                            i2 = R$id.capture_success;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                            if (textView2 != null) {
                                i2 = R$id.countdown;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                                if (textView3 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i2 = R$id.cover))) != null) {
                                    i2 = R$id.end_guideline;
                                    Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i2);
                                    if (guideline != null) {
                                        i2 = R$id.finalizing_cover;
                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                                        if (frameLayout != null) {
                                            i2 = R$id.hint_message_body;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i2);
                                            if (textView4 != null) {
                                                i2 = R$id.hint_message_title;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i2);
                                                if (textView5 != null) {
                                                    i2 = R$id.initializing_progress_bar;
                                                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
                                                    if (progressBar != null) {
                                                        i2 = R$id.navigation_bar;
                                                        Pi2NavigationBar pi2NavigationBar = (Pi2NavigationBar) ViewBindings.findChildViewById(view, i2);
                                                        if (pi2NavigationBar != null) {
                                                            i2 = R$id.next_camera;
                                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
                                                            if (imageView2 != null) {
                                                                i2 = R$id.preview_bottom_barrier;
                                                                if (((Barrier) ViewBindings.findChildViewById(view, i2)) != null) {
                                                                    i2 = R$id.preview_container;
                                                                    FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                                                                    if (frameLayout2 != null) {
                                                                        i2 = R$id.previewview_selfie_camera;
                                                                        PreviewView previewView = (PreviewView) ViewBindings.findChildViewById(view, i2);
                                                                        if (previewView != null) {
                                                                            i2 = R$id.progress_bar;
                                                                            if (((CircularProgressIndicator) ViewBindings.findChildViewById(view, i2)) != null) {
                                                                                i2 = R$id.real_time_hint;
                                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i2);
                                                                                if (textView6 != null) {
                                                                                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                                                                    i2 = R$id.selfie_capture_disclaimer;
                                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i2);
                                                                                    if (textView7 != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i2 = R$id.selfie_flash))) != null) {
                                                                                        i2 = R$id.selfie_overlay;
                                                                                        SelfieOverlayView selfieOverlayView = (SelfieOverlayView) ViewBindings.findChildViewById(view, i2);
                                                                                        if (selfieOverlayView != null) {
                                                                                            i2 = R$id.spotlight;
                                                                                            SpotlightView spotlightView = (SpotlightView) ViewBindings.findChildViewById(view, i2);
                                                                                            if (spotlightView != null) {
                                                                                                i2 = R$id.start_guideline;
                                                                                                Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i2);
                                                                                                if (guideline2 != null) {
                                                                                                    i2 = R$id.title;
                                                                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i2);
                                                                                                    if (textView8 != null) {
                                                                                                        i2 = R$id.title_top_space;
                                                                                                        if (((Space) ViewBindings.findChildViewById(view, i2)) != null) {
                                                                                                            i2 = R$id.toggle_flash;
                                                                                                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i2);
                                                                                                            if (imageView3 != null) {
                                                                                                                i2 = R$id.top_space;
                                                                                                                Space space2 = (Space) ViewBindings.findChildViewById(view, i2);
                                                                                                                if (space2 != null) {
                                                                                                                    i2 = R$id.watermark;
                                                                                                                    TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i2);
                                                                                                                    if (textView9 != null) {
                                                                                                                        return new Pi2SelfieCameraBinding(constraintLayout, textView, circularProgressIndicator, space, imageView, camera2PreviewView, viewFindChildViewById, textView2, textView3, viewFindChildViewById2, guideline, frameLayout, textView4, textView5, progressBar, pi2NavigationBar, imageView2, frameLayout2, previewView, textView6, textView7, viewFindChildViewById3, selfieOverlayView, spotlightView, guideline2, textView8, imageView3, space2, textView9);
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
    public static Pi2SelfieCameraBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static Pi2SelfieCameraBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R$layout.pi2_selfie_camera, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.rootView_;
    }
}
