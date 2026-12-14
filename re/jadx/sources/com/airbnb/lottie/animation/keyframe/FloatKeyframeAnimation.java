package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;

/* JADX INFO: loaded from: classes22.dex */
public final class FloatKeyframeAnimation extends KeyframeAnimation<Float> {
    public FloatKeyframeAnimation() {
        throw null;
    }

    public final float getFloatValue() {
        return getFloatValue(getCurrentKeyframe(), getInterpolatedCurrentKeyframeProgress());
    }

    public final float getFloatValue(Keyframe<Float> keyframe, float f2) {
        Float f3 = keyframe.startValue;
        Float f4 = keyframe.startValue;
        if (f3 == null || keyframe.endValue == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        LottieValueCallback<A> lottieValueCallback = this.valueCallback;
        if (lottieValueCallback != 0) {
            keyframe.endFrame.getClass();
            Float f5 = keyframe.endValue;
            getLinearCurrentKeyframeProgress();
            Float f6 = (Float) lottieValueCallback.getValueInternal(f4, f5);
            if (f6 != null) {
                return f6.floatValue();
            }
        }
        if (keyframe.startValueFloat == -3987645.8f) {
            keyframe.startValueFloat = f4.floatValue();
        }
        float f7 = keyframe.startValueFloat;
        if (keyframe.endValueFloat == -3987645.8f) {
            keyframe.endValueFloat = keyframe.endValue.floatValue();
        }
        return MiscUtils.lerp(f7, keyframe.endValueFloat, f2);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final Object getValue(Keyframe keyframe, float f2) {
        return Float.valueOf(getFloatValue(keyframe, f2));
    }
}
