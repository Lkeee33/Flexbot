package com.scandit.datacapture.barcode.internal.module.find.ui;

import android.content.Context;
import com.scandit.datacapture.core.internal.sdk.utils.PixelExtensionsKt;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.find.ui.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3033g extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3033g f5012a = new C3033g();

    public C3033g() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Lazy lazy = m.f5015f;
        return Integer.valueOf(PixelExtensionsKt.pxFromDp$default(28, (Context) null, 1, (Object) null) + C3035i.a());
    }
}
