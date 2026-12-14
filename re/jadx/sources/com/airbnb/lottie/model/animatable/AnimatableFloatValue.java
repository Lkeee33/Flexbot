package com.airbnb.lottie.model.animatable;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import java.util.List;
import org.objectweb.asm.FieldVisitor;

/* JADX INFO: loaded from: classes22.dex */
public class AnimatableFloatValue extends FieldVisitor {
    public AnimatableFloatValue() {
        super(Float.valueOf(0.0f));
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public final BaseKeyframeAnimation<Float, Float> createAnimation() {
        return new FloatKeyframeAnimation((List) this.fv);
    }
}
