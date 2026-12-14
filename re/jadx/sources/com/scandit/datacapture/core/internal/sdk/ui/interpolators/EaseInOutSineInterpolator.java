package com.scandit.datacapture.core.internal.sdk.ui.interpolators;

import android.view.animation.Interpolator;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/core/internal/sdk/ui/interpolators/EaseInOutSineInterpolator;", "Landroid/view/animation/Interpolator;", "<init>", "()V", "scandit-capture-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EaseInOutSineInterpolator implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f2) {
        return (float) ((-(Math.cos(((double) f2) * 3.141592653589793d) - ((double) 1))) / ((double) 2));
    }
}
