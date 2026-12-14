package com.amazon.rabbit.android.remoteconfig;

import com.amazon.rabbit.remoteconfig.api.RemoteConfigGate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteConfigGateExt.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"isSelectiveSubscriptionEnabled", "", "Lcom/amazon/rabbit/remoteconfig/api/RemoteConfigGate;", "app_StandaloneDefaultPermProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RemoteConfigGateExtKt {
    public static final boolean isSelectiveSubscriptionEnabled(RemoteConfigGate remoteConfigGate) {
        Intrinsics.checkNotNullParameter(remoteConfigGate, "<this>");
        String treatment = remoteConfigGate.getTreatment();
        return Intrinsics.areEqual(treatment, "T1") || Intrinsics.areEqual(treatment, "T2");
    }
}
