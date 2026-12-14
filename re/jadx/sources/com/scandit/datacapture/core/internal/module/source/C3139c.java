package com.scandit.datacapture.core.internal.module.source;

import com.scandit.datacapture.core.internal.sdk.common.async.NativeWrappedPromise;
import com.scandit.datacapture.core.internal.sdk.common.async.WrappedPromiseUtilsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.scandit.datacapture.core.internal.module.source.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3139c extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NativeWrappedPromise f6637a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3139c(NativeWrappedPromise nativeWrappedPromise) {
        super(1);
        this.f6637a = nativeWrappedPromise;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        WrappedPromiseUtilsKt.synchronizedSetValueIfNoValue(this.f6637a, ((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }
}
