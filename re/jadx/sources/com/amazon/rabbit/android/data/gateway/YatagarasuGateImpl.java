package com.amazon.rabbit.android.data.gateway;

import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: YatagarasuGateImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\bH\u0016¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/data/gateway/YatagarasuGateImpl;", "Lcom/amazon/rabbit/android/data/gateway/YatagarasuGate;", "<init>", "()V", "isTreatment", "", "treatments", "", "", "([Ljava/lang/String;)Z", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class YatagarasuGateImpl implements YatagarasuGate {
    @Inject
    public YatagarasuGateImpl() {
    }

    @Override // com.amazon.rabbit.android.data.gateway.YatagarasuGate
    public boolean isTreatment(String... treatments) {
        Intrinsics.checkNotNullParameter(treatments, "treatments");
        return ArraysKt___ArraysKt.contains(treatments, "T1");
    }
}
