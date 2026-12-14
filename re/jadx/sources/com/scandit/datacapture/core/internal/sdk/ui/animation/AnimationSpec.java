package com.scandit.datacapture.core.internal.sdk.ui.animation;

import android.view.View;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class AnimationSpec {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7074d;

    public static final class Companion {
        public static AnimationSpec fromView$scandit_capture_core(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            return new AnimationSpec(view.getAlpha(), view.getElevation(), view.getScaleX(), view.getTranslationY());
        }
    }

    public AnimationSpec(float f2, float f3, float f4, float f5) {
        this.f7071a = f2;
        this.f7072b = f3;
        this.f7073c = f4;
        this.f7074d = f5;
    }

    public static AnimationSpec copy$default(AnimationSpec animationSpec, float f2, float f3, float f4, float f5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = animationSpec.f7071a;
        }
        if ((i2 & 2) != 0) {
            f3 = animationSpec.f7072b;
        }
        if ((i2 & 4) != 0) {
            f4 = animationSpec.f7073c;
        }
        if ((i2 & 8) != 0) {
            f5 = animationSpec.f7074d;
        }
        animationSpec.getClass();
        return new AnimationSpec(f2, f3, f4, f5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimationSpec)) {
            return false;
        }
        AnimationSpec animationSpec = (AnimationSpec) obj;
        return Float.compare(this.f7071a, animationSpec.f7071a) == 0 && Float.compare(this.f7072b, animationSpec.f7072b) == 0 && Float.compare(this.f7073c, animationSpec.f7073c) == 0 && Float.compare(this.f7074d, animationSpec.f7074d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7074d) + MetricSchema$$ExternalSyntheticOutline1.m(this.f7073c, MetricSchema$$ExternalSyntheticOutline1.m(this.f7072b, Float.hashCode(this.f7071a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimationSpec(alpha=");
        sb.append(this.f7071a);
        sb.append(", elevation=");
        sb.append(this.f7072b);
        sb.append(", scale=");
        sb.append(this.f7073c);
        sb.append(", translationY=");
        return GraphLocation$$ExternalSyntheticOutline0.m(sb, this.f7074d, ')');
    }
}
