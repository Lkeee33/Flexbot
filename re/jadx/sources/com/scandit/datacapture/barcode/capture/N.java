package com.scandit.datacapture.barcode.capture;

import com.scandit.datacapture.core.internal.sdk.CoreNativeTypeFactory;
import com.scandit.datacapture.core.internal.sdk.data.NativeFrameData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class N extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NativeFrameData f3794a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(NativeFrameData nativeFrameData) {
        super(0);
        this.f3794a = nativeFrameData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CoreNativeTypeFactory.INSTANCE.getClass();
        return CoreNativeTypeFactory.convert(this.f3794a);
    }
}
