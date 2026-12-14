package com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.domain;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivenessSessionMediator.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0080\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0005"}, d2 = {"onFalse", "", "", "block", "Lkotlin/Function0;", "RabbitSentinelAndroid_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LivenessSessionMediatorKt {
    public static final void onFalse(boolean z2, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (z2) {
            return;
        }
        block.invoke();
    }
}
