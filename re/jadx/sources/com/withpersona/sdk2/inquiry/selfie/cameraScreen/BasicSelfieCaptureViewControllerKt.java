package com.withpersona.sdk2.inquiry.selfie.cameraScreen;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import androidx.camera.core.impl.ConstantObservable$$ExternalSyntheticLambda0;
import androidx.camera.video.internal.encoder.EncoderImpl$$ExternalSyntheticLambda3;
import androidx.camera.video.internal.encoder.EncoderImpl$$ExternalSyntheticLambda5;
import androidx.compose.ui.tooling.ComposeViewAdapter$$ExternalSyntheticLambda5;
import com.amazon.majixplatform.settings.BottomSheet$$ExternalSyntheticLambda0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BasicSelfieCaptureViewController.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class BasicSelfieCaptureViewControllerKt {
    public static final void animateIn(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setVisibility(0);
        textView.setAlpha(0.8f);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = textView.animate();
        viewPropertyAnimatorAnimate.setStartDelay(700L);
        viewPropertyAnimatorAnimate.setDuration(200L).alpha(0.0f).withEndAction(new EncoderImpl$$ExternalSyntheticLambda3(textView, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateIn$lambda$1(TextView textView) {
        textView.setAlpha(0.8f);
        textView.setVisibility(8);
    }

    public static final void animateInAndOut(final View view, final Function0<Unit> onMidWay, final Function0<Unit> onEnd) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onMidWay, "onMidWay");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        view.setVisibility(0);
        view.setAlpha(0.0f);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        viewPropertyAnimatorAnimate.setStartDelay(0L);
        viewPropertyAnimatorAnimate.alpha(1.0f).withEndAction(new Runnable() { // from class: com.withpersona.sdk2.inquiry.selfie.cameraScreen.BasicSelfieCaptureViewControllerKt$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                BasicSelfieCaptureViewControllerKt.animateInAndOut$lambda$9(onMidWay, view, onEnd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateInAndOut$lambda$9(Function0 function0, View view, Function0 function1) {
        function0.invoke();
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        viewPropertyAnimatorAnimate.setStartDelay(1000L);
        viewPropertyAnimatorAnimate.withStartAction(new EncoderImpl$$ExternalSyntheticLambda5(function1, 3)).withEndAction(new BottomSheet$$ExternalSyntheticLambda0(view, 3)).alpha(0.0f);
    }

    public static final void animateOut(View view, long j2, Function0<Unit> onEnd) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        if (view.getVisibility() == 0) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            viewPropertyAnimatorAnimate.setStartDelay(j2);
            viewPropertyAnimatorAnimate.alpha(0.0f).withEndAction(new ConstantObservable$$ExternalSyntheticLambda0(1, view, onEnd));
        }
    }

    public static /* synthetic */ void animateOut$default(View view, long j2, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = 0;
        }
        if ((i2 & 2) != 0) {
            function0 = new ComposeViewAdapter$$ExternalSyntheticLambda5(13);
        }
        animateOut(view, j2, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateOut$lambda$4(View view, Function0 function0) {
        view.setVisibility(4);
        function0.invoke();
    }
}
