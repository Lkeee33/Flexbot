package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.ScaleXY;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public final class ScaleKeyframeAnimation extends KeyframeAnimation<ScaleXY> {
    public final ScaleXY scaleXY;

    public ScaleKeyframeAnimation(List<Keyframe<ScaleXY>> list) {
        super(list);
        this.scaleXY = new ScaleXY();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final Object getValue(Keyframe keyframe, float f2) {
        T t2;
        T t3 = keyframe.startValue;
        if (t3 == 0 || (t2 = keyframe.endValue) == 0) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        ScaleXY scaleXY = (ScaleXY) t3;
        ScaleXY scaleXY2 = (ScaleXY) t2;
        LottieValueCallback<A> lottieValueCallback = this.valueCallback;
        if (lottieValueCallback != 0) {
            keyframe.endFrame.getClass();
            getLinearCurrentKeyframeProgress();
            ScaleXY scaleXY3 = (ScaleXY) lottieValueCallback.getValueInternal(scaleXY, scaleXY2);
            if (scaleXY3 != null) {
                return scaleXY3;
            }
        }
        float fLerp = MiscUtils.lerp(scaleXY.scaleX, scaleXY2.scaleX, f2);
        float fLerp2 = MiscUtils.lerp(scaleXY.scaleY, scaleXY2.scaleY, f2);
        ScaleXY scaleXY4 = this.scaleXY;
        scaleXY4.scaleX = fLerp;
        scaleXY4.scaleY = fLerp2;
        return scaleXY4;
    }
}
