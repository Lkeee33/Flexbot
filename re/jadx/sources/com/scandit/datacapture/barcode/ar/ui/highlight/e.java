package com.scandit.datacapture.barcode.ar.ui.highlight;

import com.scandit.datacapture.barcode.internal.module.ui.animation.PulsingView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class e extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f3680a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(boolean z2) {
        super(1);
        this.f3680a = z2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PulsingView it = (PulsingView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (this.f3680a) {
            it.start();
        } else {
            it.stop();
        }
        return Unit.INSTANCE;
    }
}
