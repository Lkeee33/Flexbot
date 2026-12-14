package com.scandit.datacapture.core.internal.sdk.ui.animation;

import android.view.View;
import com.google.android.play.core.splitinstall.internal.zzw;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class AnimationSpecKt {
    public static final void applySpec(View view, AnimationSpec spec) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(spec, "spec");
        view.setAlpha(spec.f7071a);
        view.setElevation(spec.f7072b);
        float f2 = spec.f7073c;
        view.setScaleX(f2);
        view.setScaleY(f2);
        view.setTranslationY(spec.f7074d);
    }

    public static final Function1<Float, Unit> interpolateWith(View view, AnimationSpec spec) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(spec, "spec");
        AnimationSpec.Companion.getClass();
        return new b(view, interpolateWith(AnimationSpec.Companion.fromView$scandit_capture_core(view), spec));
    }

    public static final Function1<Float, AnimationSpec> interpolateWith(AnimationSpec animationSpec, AnimationSpec spec) {
        Intrinsics.checkNotNullParameter(animationSpec, "<this>");
        Intrinsics.checkNotNullParameter(spec, "spec");
        return new a(new zzw(animationSpec, spec));
    }
}
