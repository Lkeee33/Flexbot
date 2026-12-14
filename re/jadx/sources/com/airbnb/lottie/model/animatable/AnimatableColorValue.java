package com.airbnb.lottie.model.animatable;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ColorKeyframeAnimation;
import java.util.List;
import org.objectweb.asm.FieldVisitor;

/* JADX INFO: loaded from: classes22.dex */
public final class AnimatableColorValue extends FieldVisitor {
    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public final BaseKeyframeAnimation<Integer, Integer> createAnimation() {
        return new ColorKeyframeAnimation((List) this.fv);
    }
}
