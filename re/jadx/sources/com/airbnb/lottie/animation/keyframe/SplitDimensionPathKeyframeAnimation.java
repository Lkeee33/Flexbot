package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import com.airbnb.lottie.value.Keyframe;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes22.dex */
public final class SplitDimensionPathKeyframeAnimation extends BaseKeyframeAnimation<PointF, PointF> {
    public final PointF point;
    public final FloatKeyframeAnimation xAnimation;
    public final FloatKeyframeAnimation yAnimation;

    public SplitDimensionPathKeyframeAnimation(FloatKeyframeAnimation floatKeyframeAnimation, FloatKeyframeAnimation floatKeyframeAnimation2) {
        super(Collections.EMPTY_LIST);
        this.point = new PointF();
        this.xAnimation = floatKeyframeAnimation;
        this.yAnimation = floatKeyframeAnimation2;
        setProgress(this.progress);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final PointF getValue() {
        return this.point;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final PointF getValue(Keyframe<PointF> keyframe, float f2) {
        return this.point;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final void setProgress(float f2) {
        FloatKeyframeAnimation floatKeyframeAnimation = this.xAnimation;
        floatKeyframeAnimation.setProgress(f2);
        FloatKeyframeAnimation floatKeyframeAnimation2 = this.yAnimation;
        floatKeyframeAnimation2.setProgress(f2);
        this.point.set(floatKeyframeAnimation.getValue().floatValue(), floatKeyframeAnimation2.getValue().floatValue());
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.listeners;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((BaseKeyframeAnimation.AnimationListener) arrayList.get(i2)).onValueChanged();
            i2++;
        }
    }
}
