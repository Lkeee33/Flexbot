package com.scandit.datacapture.barcode.internal.module.spark.ui;

import android.content.Context;
import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.core.internal.sdk.utils.PixelExtensionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.spark.ui.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3049j extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3049j f5350a = new C3049j();

    public C3049j() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Integer.valueOf(PixelExtensionsKt.pxFromDp$default(ErrorCode.TE_UPDATE_TRANSPORTATION_MODE, (Context) null, 1, (Object) null));
    }
}
