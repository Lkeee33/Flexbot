package com.scandit.datacapture.barcode.internal.module.spark.ui.minipreview;

import com.scandit.datacapture.barcode.internal.module.spark.ui.EnumC3044a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class s extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f5423a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar) {
        super(1);
        this.f5423a = tVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EnumC3044a gesture = (EnumC3044a) obj;
        Intrinsics.checkNotNullParameter(gesture, "gesture");
        int iOrdinal = gesture.ordinal();
        t tVar = this.f5423a;
        if (iOrdinal == 1 || iOrdinal == 6 || iOrdinal == 7) {
            tVar.getClass();
        }
        return Unit.INSTANCE;
    }
}
