package com.amazon.nebulasdk.gate;

import com.amazon.nebulasdk.weblab.NebulaWeblabs;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NebulaKgsYatagarasuGate.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/nebulasdk/gate/NebulaKgsYatagarasuGate;", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "isKgsYatagarasuEnabled", "", "isKgsYatagarasuEnabled$NebulaSDK_release", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NebulaKgsYatagarasuGate {
    private final WeblabManager weblabManager;

    @Inject
    public NebulaKgsYatagarasuGate(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    public final boolean isKgsYatagarasuEnabled$NebulaSDK_release() {
        return this.weblabManager.isTreatment(NebulaWeblabs.AMAZON_ACCESS_KGS_YATAGARASU, new String[0]);
    }
}
