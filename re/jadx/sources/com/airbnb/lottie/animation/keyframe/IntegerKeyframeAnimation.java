package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;

/* JADX INFO: loaded from: classes22.dex */
public final class IntegerKeyframeAnimation extends KeyframeAnimation<Integer> {
    public final int getIntValue(Keyframe<Integer> keyframe, float f2) {
        Integer num = keyframe.startValue;
        Integer num2 = keyframe.startValue;
        if (num == null || keyframe.endValue == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        LottieValueCallback<A> lottieValueCallback = this.valueCallback;
        if (lottieValueCallback != 0) {
            keyframe.endFrame.getClass();
            Integer num3 = keyframe.endValue;
            getLinearCurrentKeyframeProgress();
            Integer num4 = (Integer) lottieValueCallback.getValueInternal(num2, num3);
            if (num4 != null) {
                return num4.intValue();
            }
        }
        if (keyframe.startValueInt == 784923401) {
            keyframe.startValueInt = num2.intValue();
        }
        int i2 = keyframe.startValueInt;
        if (keyframe.endValueInt == 784923401) {
            keyframe.endValueInt = keyframe.endValue.intValue();
        }
        return MiscUtils.lerp(i2, keyframe.endValueInt, f2);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final Object getValue(Keyframe keyframe, float f2) {
        return Integer.valueOf(getIntValue(keyframe, f2));
    }
}
