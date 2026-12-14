package com.amazon.rabbit.android.securedelivery.performlockoperation;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.amazon.rabbit.android.securedelivery.R;
import com.amazon.rabbit.android.securedelivery.databinding.ViewPerformLockOperationBinding;
import com.amazon.rabbit.android.securedelivery.utils.AnimationHelperKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformLockOperationView.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u0018J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u0015H\u0002J\b\u0010\u001e\u001a\u00020\u0015H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "binding", "Lcom/amazon/rabbit/android/securedelivery/databinding/ViewPerformLockOperationBinding;", "secureDeliveryRecordingBanner", "Landroid/widget/TextView;", "lockOperationActionLayout", "Landroid/widget/RelativeLayout;", "lockOperationImage", "Landroid/widget/ImageView;", "lockActionText", "lockAnimationInnerCircle", "animatorInnerCircle", "Landroid/animation/ObjectAnimator;", "lockAnimationOuterCircle", "animatorOuterCircle", "render", "", "viewState", "Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationViewState;", "render$RabbitAndroidSecureDelivery_release", "displayInProgress", "Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationViewState$InProgress;", "displaySuccess", "Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationViewState$Success;", "startAnimation", "stopAnimation", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PerformLockOperationView extends FrameLayout {
    private ObjectAnimator animatorInnerCircle;
    private ObjectAnimator animatorOuterCircle;
    private final ViewPerformLockOperationBinding binding;
    private final TextView lockActionText;
    private final ImageView lockAnimationInnerCircle;
    private final ImageView lockAnimationOuterCircle;
    private final RelativeLayout lockOperationActionLayout;
    private final ImageView lockOperationImage;
    private final TextView secureDeliveryRecordingBanner;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerformLockOperationView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewPerformLockOperationBinding viewPerformLockOperationBindingInflate = ViewPerformLockOperationBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewPerformLockOperationBindingInflate, "inflate(...)");
        this.binding = viewPerformLockOperationBindingInflate;
        TextView secureDeliveryRecordingBanner = viewPerformLockOperationBindingInflate.performLockOperationBanner.secureDeliveryRecordingBanner;
        Intrinsics.checkNotNullExpressionValue(secureDeliveryRecordingBanner, "secureDeliveryRecordingBanner");
        this.secureDeliveryRecordingBanner = secureDeliveryRecordingBanner;
        RelativeLayout lockOperationActionLayout = viewPerformLockOperationBindingInflate.lockOperationActionLayout;
        Intrinsics.checkNotNullExpressionValue(lockOperationActionLayout, "lockOperationActionLayout");
        this.lockOperationActionLayout = lockOperationActionLayout;
        ImageView lockOperationImage = viewPerformLockOperationBindingInflate.lockOperationImage;
        Intrinsics.checkNotNullExpressionValue(lockOperationImage, "lockOperationImage");
        this.lockOperationImage = lockOperationImage;
        TextView lockActionText = viewPerformLockOperationBindingInflate.lockActionText;
        Intrinsics.checkNotNullExpressionValue(lockActionText, "lockActionText");
        this.lockActionText = lockActionText;
        ImageView lockAnimationInnerCircle = viewPerformLockOperationBindingInflate.lockAnimationInnerCircle;
        Intrinsics.checkNotNullExpressionValue(lockAnimationInnerCircle, "lockAnimationInnerCircle");
        this.lockAnimationInnerCircle = lockAnimationInnerCircle;
        ImageView lockAnimationOuterCircle = viewPerformLockOperationBindingInflate.lockAnimationOuterCircle;
        Intrinsics.checkNotNullExpressionValue(lockAnimationOuterCircle, "lockAnimationOuterCircle");
        this.lockAnimationOuterCircle = lockAnimationOuterCircle;
        secureDeliveryRecordingBanner.setVisibility(8);
    }

    private final void displayInProgress(PerformLockOperationViewState.InProgress viewState) {
        this.lockOperationActionLayout.setBackgroundColor(getContext().getColor(viewState.getBackgroundColor()));
        ImageView imageView = this.lockOperationImage;
        imageView.setImageDrawable(imageView.getContext().getDrawable(viewState.getLockOperationImage()));
        imageView.setVisibility(0);
        TextView textView = this.lockActionText;
        textView.setText(viewState.getLockOperationMessage());
        textView.setVisibility(0);
        if (viewState.isRecorded()) {
            this.secureDeliveryRecordingBanner.setVisibility(0);
            this.secureDeliveryRecordingBanner.setBackgroundColor(getContext().getColor(viewState.getBackgroundColor()));
        }
        startAnimation();
    }

    private final void displaySuccess(PerformLockOperationViewState.Success viewState) {
        this.lockOperationActionLayout.setBackgroundColor(getContext().getColor(viewState.getBackGroundColor()));
        this.secureDeliveryRecordingBanner.setBackgroundColor(getContext().getColor(viewState.getBackGroundColor()));
        ImageView imageView = this.lockOperationImage;
        imageView.setImageDrawable(imageView.getContext().getDrawable(viewState.getLockOperationImage()));
        imageView.setVisibility(0);
        TextView textView = this.lockActionText;
        textView.setText(viewState.getLockOperationMessage());
        textView.setVisibility(0);
        stopAnimation();
    }

    private final void startAnimation() {
        this.lockAnimationInnerCircle.setVisibility(0);
        this.lockAnimationOuterCircle.setVisibility(0);
        this.animatorInnerCircle = AnimationHelperKt.animateRotatingView(this.lockAnimationInnerCircle, false);
        this.animatorOuterCircle = AnimationHelperKt.animateRotatingView(this.lockAnimationOuterCircle, true);
    }

    private final void stopAnimation() {
        this.lockAnimationInnerCircle.setVisibility(8);
        ObjectAnimator objectAnimator = this.animatorInnerCircle;
        if (objectAnimator != null) {
            AnimationHelperKt.stopAnimator(objectAnimator);
        }
        ObjectAnimator objectAnimator2 = this.animatorOuterCircle;
        if (objectAnimator2 != null) {
            AnimationHelperKt.stopAnimator(objectAnimator2);
        }
        ImageView imageView = this.lockAnimationOuterCircle;
        imageView.setImageDrawable(imageView.getContext().getDrawable(R.drawable.secure_delivery_full_circle));
    }

    public final void render$RabbitAndroidSecureDelivery_release(PerformLockOperationViewState viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        if (viewState instanceof PerformLockOperationViewState.InProgress) {
            displayInProgress((PerformLockOperationViewState.InProgress) viewState);
        } else if (viewState instanceof PerformLockOperationViewState.Success) {
            displaySuccess((PerformLockOperationViewState.Success) viewState);
        }
    }
}
