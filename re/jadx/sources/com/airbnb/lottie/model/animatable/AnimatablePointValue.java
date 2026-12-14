package com.airbnb.lottie.model.animatable;

import android.graphics.PointF;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.PointKeyframeAnimation;
import java.util.List;
import org.objectweb.asm.FieldVisitor;

/* JADX INFO: loaded from: classes22.dex */
public final class AnimatablePointValue extends FieldVisitor {
    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public final BaseKeyframeAnimation<PointF, PointF> createAnimation() {
        return new PointKeyframeAnimation((List) this.fv);
    }
}
