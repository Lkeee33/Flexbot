package com.amazon.rabbit.lmp.earnings.gateway.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BelizeProviderEarnings.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/gateway/models/ServiceProvidedEarnings;", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/ProviderEarnings;", "<init>", "()V", "earningDuration", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/DurationObject;", "getEarningDuration", "()Lcom/amazon/rabbit/lmp/earnings/gateway/models/DurationObject;", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/BlockEarningDetails;", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/PendingServiceProvidedEarnings;", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/RouteEarningDetails;", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/RouteServiceProvidedEarnings;", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/SettledServiceProvidedEarnings;", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/TipServiceProvidedEarnings;", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ServiceProvidedEarnings extends ProviderEarnings {
    private ServiceProvidedEarnings() {
        super(null);
    }

    public /* synthetic */ ServiceProvidedEarnings(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract DurationObject getEarningDuration();
}
