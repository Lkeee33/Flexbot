package com.amazon.rabbit.android.returns.revy;

import kotlin.Metadata;

/* JADX INFO: compiled from: RevyADOLCapacityExpiryObserverRegistry.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/returns/revy/RevyADOLCapacityExpiryObserverRegistry;", "", "register", "", "observer", "Lcom/amazon/rabbit/android/returns/revy/RevyADOLCapacityExpiryObserver;", "unregister", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RevyADOLCapacityExpiryObserverRegistry {
    void register(RevyADOLCapacityExpiryObserver observer);

    void unregister(RevyADOLCapacityExpiryObserver observer);
}
