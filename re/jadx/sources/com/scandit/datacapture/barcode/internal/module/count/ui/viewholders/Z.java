package com.scandit.datacapture.barcode.internal.module.count.ui.viewholders;

import android.content.Context;
import com.amazon.meridian.expander.MeridianExpander$$ExternalSyntheticLambda12;
import com.scandit.datacapture.barcode.R$drawable;
import com.scandit.datacapture.barcode.internal.sdk.count.ui.BarcodeCountViewDefaults;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class Z extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3002e0 f4817a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(C3002e0 c3002e0) {
        super(1);
        this.f4817a = c3002e0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        com.scandit.datacapture.barcode.internal.module.ui.b bVar = new com.scandit.datacapture.barcode.internal.module.ui.b(it);
        C3002e0 c3002e0 = this.f4817a;
        bVar.setLayoutParams(c3002e0.c());
        bVar.f5498b.setImageResource(R$drawable.sc_ic_right);
        bVar.setVisibility(4);
        bVar.setOnClickListener(new MeridianExpander$$ExternalSyntheticLambda12(c3002e0, 3));
        bVar.a(c3002e0.f4852e);
        BarcodeCountViewDefaults.INSTANCE.getClass();
        bVar.setContentDescription(BarcodeCountViewDefaults.getExitButtonContentDescription());
        c3002e0.f4851d = bVar;
        return bVar;
    }
}
