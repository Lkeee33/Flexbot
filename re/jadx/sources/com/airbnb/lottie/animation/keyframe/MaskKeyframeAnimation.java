package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.model.content.Mask;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public final class MaskKeyframeAnimation {
    public final ArrayList maskAnimations;
    public final List<Mask> masks;
    public final ArrayList opacityAnimations;

    public MaskKeyframeAnimation(List<Mask> list) {
        this.masks = list;
        this.maskAnimations = new ArrayList(list.size());
        this.opacityAnimations = new ArrayList(list.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.maskAnimations.add(list.get(i2).maskPath.createAnimation());
            this.opacityAnimations.add(list.get(i2).opacity.createAnimation());
        }
    }
}
