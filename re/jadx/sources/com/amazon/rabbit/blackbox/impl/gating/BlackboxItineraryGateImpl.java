package com.amazon.rabbit.blackbox.impl.gating;

import com.amazon.rabbit.blackbox.BlackboxItineraryGate;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: compiled from: BlackboxItineraryGateImpl.kt */
/* JADX INFO: loaded from: classes14.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/blackbox/impl/gating/BlackboxItineraryGateImpl;", "Lcom/amazon/rabbit/blackbox/BlackboxItineraryGate;", "<init>", "()V", "isBlackboxTestingEnabled", "", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BlackboxItineraryGateImpl implements BlackboxItineraryGate {
    @Inject
    public BlackboxItineraryGateImpl() {
    }

    @Override // com.amazon.rabbit.blackbox.BlackboxItineraryGate
    public boolean isBlackboxTestingEnabled() {
        return false;
    }
}
