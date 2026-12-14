package com.scandit.datacapture.core.internal.sdk.ui.animation;

import com.google.android.play.core.splitinstall.internal.zzw;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zzw f7075a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(zzw zzwVar) {
        super(1);
        this.f7075a = zzwVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        zzw zzwVar = this.f7075a;
        AnimationSpec animationSpec = (AnimationSpec) zzwVar.zza;
        float f2 = 1.0f - fFloatValue;
        Intrinsics.checkNotNullParameter(animationSpec, "<this>");
        float f3 = animationSpec.f7071a * f2;
        float f4 = animationSpec.f7072b * f2;
        float f5 = animationSpec.f7073c * f2;
        float f6 = animationSpec.f7074d * f2;
        AnimationSpec animationSpec2 = new AnimationSpec(f3, f4, f5, f6);
        AnimationSpec animationSpec3 = (AnimationSpec) zzwVar.zzb;
        Intrinsics.checkNotNullParameter(animationSpec3, "<this>");
        float f7 = animationSpec3.f7071a * fFloatValue;
        float f8 = animationSpec3.f7072b * fFloatValue;
        float f9 = animationSpec3.f7073c * fFloatValue;
        float f10 = animationSpec3.f7074d * fFloatValue;
        AnimationSpec other = new AnimationSpec(f7, f8, f9, f10);
        Intrinsics.checkNotNullParameter(animationSpec2, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return new AnimationSpec(f7 + f3, f8 + f4, f9 + f5, f10 + f6);
    }
}
