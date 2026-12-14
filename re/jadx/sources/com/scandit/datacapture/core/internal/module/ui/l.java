package com.scandit.datacapture.core.internal.module.ui;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class l extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f6914a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(View view, int i2) {
        super(0);
        this.$r8$classId = i2;
        this.f6914a = view;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Float.valueOf(((m) this.f6914a).getResources().getDisplayMetrics().scaledDensity * 8.0f);
            default:
                ((com.scandit.datacapture.barcode.internal.module.ar.ui.annotations.info.n) this.f6914a).a().f3509d.invoke(Boolean.FALSE);
                return Unit.INSTANCE;
        }
    }
}
