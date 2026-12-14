package com.scandit.datacapture.core.internal.module.source.dynamicresolution;

import android.content.Context;
import android.widget.Toast;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class k extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f6680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6681b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, String str) {
        super(0);
        this.f6680a = context;
        this.f6681b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Toast.makeText(this.f6680a, "Dynamic resolution - " + this.f6681b, 0).show();
        return Unit.INSTANCE;
    }
}
