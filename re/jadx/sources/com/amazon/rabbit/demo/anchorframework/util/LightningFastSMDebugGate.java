package com.amazon.rabbit.demo.anchorframework.util;

import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: compiled from: LightningFastSMDebugGate.kt */
/* JADX INFO: loaded from: classes26.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/demo/anchorframework/util/LightningFastSMDebugGate;", "", "<init>", "()V", "isLightningFastSMDebugEnabled", "", "()Z", "RabbitAnchorDemosFramework-Android_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LightningFastSMDebugGate {
    private final boolean isLightningFastSMDebugEnabled;

    @Inject
    public LightningFastSMDebugGate() {
    }

    /* JADX INFO: renamed from: isLightningFastSMDebugEnabled, reason: from getter */
    public final boolean getIsLightningFastSMDebugEnabled() {
        return this.isLightningFastSMDebugEnabled;
    }
}
