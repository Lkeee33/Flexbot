package com.scandit.datacapture.barcode.internal.module.ui.popover;

import android.content.Context;
import com.scandit.datacapture.core.internal.sdk.utils.PixelExtensionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.ui.popover.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3067c extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3067c f5565a = new C3067c();

    public C3067c() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Integer.valueOf(PixelExtensionsKt.pxFromDp$default(6, (Context) null, 1, (Object) null));
    }
}
