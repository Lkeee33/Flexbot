package com.scandit.datacapture.barcode.internal.module.batch.ui.overlay;

import android.view.View;
import com.scandit.datacapture.core.internal.sdk.ui.overlay.Augmentation;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class b extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f4219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Augmentation f4220b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar, Augmentation augmentation) {
        super(1);
        this.f4219a = fVar;
        this.f4220b = augmentation;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        f.a(this.f4219a, this.f4220b);
        view.setVisibility(0);
        return Unit.INSTANCE;
    }
}
