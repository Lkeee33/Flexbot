package com.airbnb.lottie.animation.keyframe;

import a.V$$ExternalSyntheticOutline0;
import android.graphics.PointF;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public final class PointKeyframeAnimation extends KeyframeAnimation<PointF> {
    public final PointF point;

    public PointKeyframeAnimation(List<Keyframe<PointF>> list) {
        super(list);
        this.point = new PointF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final Object getValue(Keyframe keyframe, float f2) {
        T t2;
        T t3 = keyframe.startValue;
        if (t3 == 0 || (t2 = keyframe.endValue) == 0) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF = (PointF) t3;
        PointF pointF2 = (PointF) t2;
        LottieValueCallback<A> lottieValueCallback = this.valueCallback;
        if (lottieValueCallback != 0) {
            keyframe.endFrame.getClass();
            getLinearCurrentKeyframeProgress();
            PointF pointF3 = (PointF) lottieValueCallback.getValueInternal(pointF, pointF2);
            if (pointF3 != null) {
                return pointF3;
            }
        }
        float f3 = pointF.x;
        float fM = V$$ExternalSyntheticOutline0.m(pointF2.x, f3, f2, f3);
        float f4 = pointF.y;
        float fM2 = V$$ExternalSyntheticOutline0.m(pointF2.y, f4, f2, f4);
        PointF pointF4 = this.point;
        pointF4.set(fM, fM2);
        return pointF4;
    }
}
