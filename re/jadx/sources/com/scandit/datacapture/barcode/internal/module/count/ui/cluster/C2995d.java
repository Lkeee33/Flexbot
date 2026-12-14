package com.scandit.datacapture.barcode.internal.module.count.ui.cluster;

import android.content.Context;
import com.scandit.datacapture.core.internal.sdk.utils.PixelExtensionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.count.ui.cluster.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C2995d extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2995d f4438a = new C2995d();

    public C2995d() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Float.valueOf(PixelExtensionsKt.pxFromDp$default(1.0f, (Context) null, 1, (Object) null));
    }
}
