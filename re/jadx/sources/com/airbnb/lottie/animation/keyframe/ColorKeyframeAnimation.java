package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.GammaEvaluator;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;

/* JADX INFO: loaded from: classes22.dex */
public final class ColorKeyframeAnimation extends KeyframeAnimation<Integer> {
    public final int getIntValue(Keyframe<Integer> keyframe, float f2) {
        Integer num = keyframe.startValue;
        if (num == null || keyframe.endValue == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        Integer num2 = num;
        int iIntValue = num2.intValue();
        Integer num3 = keyframe.endValue;
        int iIntValue2 = num3.intValue();
        LottieValueCallback<A> lottieValueCallback = this.valueCallback;
        if (lottieValueCallback != 0) {
            keyframe.endFrame.getClass();
            getLinearCurrentKeyframeProgress();
            Integer num4 = (Integer) lottieValueCallback.getValueInternal(num2, num3);
            if (num4 != null) {
                return num4.intValue();
            }
        }
        return GammaEvaluator.evaluate(MiscUtils.clamp(f2, 0.0f, 1.0f), iIntValue, iIntValue2);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final Object getValue(Keyframe keyframe, float f2) {
        return Integer.valueOf(getIntValue(keyframe, f2));
    }
}
