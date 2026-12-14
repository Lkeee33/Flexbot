package com.amazon.rabbit.android.securedelivery.utils;

import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimationHelper.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u001a\u0012\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u001f\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\n\"\u00020\u0003¢\u0006\u0002\u0010\u000b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"ROTATION_DURATION", "", "animateRotatingView", "Landroid/animation/ObjectAnimator;", "Landroid/view/View;", "isClockwise", "", "stopAnimator", "", "animator", "", "([Landroid/animation/ObjectAnimator;)V", "RabbitAndroidSecureDelivery_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AnimationHelperKt {
    private static final long ROTATION_DURATION = 6000;

    public static final ObjectAnimator animateRotatingView(View view, boolean z2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ROTATION, z2 ? 0.0f : 360.0f, z2 ? 360.0f : 0.0f);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setDuration(6000L);
        objectAnimatorOfFloat.start();
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    public static final void stopAnimator(ObjectAnimator... animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        for (ObjectAnimator objectAnimator : animator) {
            objectAnimator.cancel();
        }
    }
}
