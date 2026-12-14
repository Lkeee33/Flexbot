package com.amazon.safeguard.enforcementprovider.api;

import com.amazon.safeguard.enforcement.Enforcement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnforcementProvider.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\nJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/enforcementprovider/api/EnforcementProvider;", "", "listen", "", "observer", "Lcom/amazon/safeguard/enforcementprovider/api/EnforcementObserver;", "receivedEnforcements", "enforcements", "", "Lcom/amazon/safeguard/enforcement/Enforcement;", "DefaultEnforcementProvider", "enforcement-provider-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EnforcementProvider {

    /* JADX INFO: compiled from: EnforcementProvider.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u0016\u0010\n\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/safeguard/enforcementprovider/api/EnforcementProvider$DefaultEnforcementProvider;", "Lcom/amazon/safeguard/enforcementprovider/api/EnforcementProvider;", "<init>", "()V", "observers", "", "Lcom/amazon/safeguard/enforcementprovider/api/EnforcementObserver;", "listen", "", "observer", "receivedEnforcements", "enforcements", "", "Lcom/amazon/safeguard/enforcement/Enforcement;", "enforcement-provider-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultEnforcementProvider implements EnforcementProvider {
        private List<EnforcementObserver> observers = new ArrayList();

        @Override // com.amazon.safeguard.enforcementprovider.api.EnforcementProvider
        public void listen(EnforcementObserver observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            this.observers.add(observer);
        }

        @Override // com.amazon.safeguard.enforcementprovider.api.EnforcementProvider
        public void receivedEnforcements(List<Enforcement> enforcements) {
            Intrinsics.checkNotNullParameter(enforcements, "enforcements");
            Iterator<EnforcementObserver> it = this.observers.iterator();
            while (it.hasNext()) {
                it.next().enforcementsObserved(enforcements);
            }
        }
    }

    void listen(EnforcementObserver observer);

    void receivedEnforcements(List<Enforcement> enforcements);
}
