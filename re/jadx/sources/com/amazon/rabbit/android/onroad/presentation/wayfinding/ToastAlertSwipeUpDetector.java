package com.amazon.rabbit.android.onroad.presentation.wayfinding;

import android.view.GestureDetector;
import android.view.MotionEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ToastAlertSwipeUpDetector.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u001f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/wayfinding/ToastAlertSwipeUpDetector;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "distanceThreshold", "", "onSwipedUpCallback", "Lkotlin/Function0;", "", "<init>", "(ILkotlin/jvm/functions/Function0;)V", "onFling", "", "downEvent", "Landroid/view/MotionEvent;", "upEvent", "velocityX", "", "velocityY", "Companion", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ToastAlertSwipeUpDetector extends GestureDetector.SimpleOnGestureListener {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int SWIPE_DISTANCE_THRESHOLD = 50;

    @Deprecated
    public static final int SWIPE_VELOCITY_THRESHOLD = 100;
    private final int distanceThreshold;
    private final Function0<Unit> onSwipedUpCallback;

    /* JADX INFO: compiled from: ToastAlertSwipeUpDetector.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/wayfinding/ToastAlertSwipeUpDetector$Companion;", "", "<init>", "()V", "SWIPE_DISTANCE_THRESHOLD", "", "SWIPE_VELOCITY_THRESHOLD", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ToastAlertSwipeUpDetector(int i2, Function0<Unit> onSwipedUpCallback) {
        Intrinsics.checkNotNullParameter(onSwipedUpCallback, "onSwipedUpCallback");
        this.distanceThreshold = i2;
        this.onSwipedUpCallback = onSwipedUpCallback;
    }

    public /* synthetic */ ToastAlertSwipeUpDetector(int i2, Function0 function0, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 50 : i2, function0);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent downEvent, MotionEvent upEvent, float velocityX, float velocityY) {
        Intrinsics.checkNotNullParameter(upEvent, "upEvent");
        boolean z2 = downEvent != null && Math.abs(upEvent.getY() - downEvent.getY()) > Math.abs(upEvent.getX() - downEvent.getX()) && velocityY < 0.0f && Math.abs(upEvent.getY() - downEvent.getY()) > ((float) this.distanceThreshold) && Math.abs(velocityY) > 100.0f;
        if (z2) {
            this.onSwipedUpCallback.invoke();
        }
        return z2;
    }
}
