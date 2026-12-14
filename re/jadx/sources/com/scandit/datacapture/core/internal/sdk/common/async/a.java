package com.scandit.datacapture.core.internal.sdk.common.async;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f6993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NativeWrappedPromise f6994b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(NativeWrappedPromise nativeWrappedPromise, boolean z2) {
        super(0);
        this.f6993a = z2;
        this.f6994b = nativeWrappedPromise;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z2 = this.f6993a;
        NativeWrappedPromise nativeWrappedPromise = this.f6994b;
        if (z2) {
            nativeWrappedPromise.setDone();
        } else {
            nativeWrappedPromise.setError();
        }
        return Unit.INSTANCE;
    }
}
