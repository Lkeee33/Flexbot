package com.amazon.rabbit.android.presentation.view;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.meridian.icon.MeridianIcon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SwipeButtonAttributes.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tJ\b\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0010H&R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/view/SwipeButtonAttributes;", "", "<init>", "()V", "value", "", "swipePercentThreshold", "getSwipePercentThreshold", "()F", "Lcom/amazon/meridian/icon/MeridianIcon;", "chevron", "getChevron", "()Lcom/amazon/meridian/icon/MeridianIcon;", "setSwipePercentThreshold", "setChevron", "onSwipeConfirm", "", "onSwipeCancel", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SwipeButtonAttributes {
    public static final int $stable = 8;
    private MeridianIcon chevron;
    private float swipePercentThreshold;

    public final MeridianIcon getChevron() {
        return this.chevron;
    }

    public final float getSwipePercentThreshold() {
        return this.swipePercentThreshold;
    }

    public abstract void onSwipeCancel();

    public abstract void onSwipeConfirm();

    public final SwipeButtonAttributes setChevron(MeridianIcon chevron) {
        Intrinsics.checkNotNullParameter(chevron, "chevron");
        this.chevron = chevron;
        return this;
    }

    public final SwipeButtonAttributes setSwipePercentThreshold(float swipePercentThreshold) {
        this.swipePercentThreshold = swipePercentThreshold;
        return this;
    }
}
