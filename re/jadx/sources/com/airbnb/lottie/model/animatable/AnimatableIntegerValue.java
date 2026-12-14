package com.airbnb.lottie.model.animatable;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.IntegerKeyframeAnimation;
import java.util.List;
import org.objectweb.asm.FieldVisitor;

/* JADX INFO: loaded from: classes22.dex */
public class AnimatableIntegerValue extends FieldVisitor {
    public AnimatableIntegerValue() {
        super((Object) 100);
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public final BaseKeyframeAnimation<Integer, Integer> createAnimation() {
        return new IntegerKeyframeAnimation((List) this.fv);
    }
}
