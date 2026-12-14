package com.amazon.rabbit.android.accessinformation.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.eis.LifecycleStateHandler$$ExternalSyntheticLambda4;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopSecureAccessUnlockClickStoreImpl.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/repository/StopSecureAccessUnlockClickStoreImpl;", "Lcom/amazon/rabbit/android/accessinformation/repository/StopSecureAccessUnlockClickStore;", "<init>", "()V", "unlockClickedAccessPointIdsPerStopId", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "getButtonWasClicked", "", "stopId", "getButtonWasClickedOnAccessPoint", "acuId", "setButtonWasClicked", "", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StopSecureAccessUnlockClickStoreImpl implements StopSecureAccessUnlockClickStore {
    public static final int $stable = 8;
    private final ConcurrentHashMap<String, Set<String>> unlockClickedAccessPointIdsPerStopId = new ConcurrentHashMap<>();

    @Inject
    public StopSecureAccessUnlockClickStoreImpl() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set setButtonWasClicked$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ConcurrentHashMap.newKeySet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set setButtonWasClicked$lambda$1(Function1 function1, Object obj) {
        return (Set) function1.invoke(obj);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        this.unlockClickedAccessPointIdsPerStopId.clear();
    }

    @Override // com.amazon.rabbit.android.accessinformation.repository.StopSecureAccessUnlockClickStore
    public boolean getButtonWasClicked(String stopId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        return this.unlockClickedAccessPointIdsPerStopId.containsKey(stopId);
    }

    @Override // com.amazon.rabbit.android.accessinformation.repository.StopSecureAccessUnlockClickStore
    public boolean getButtonWasClickedOnAccessPoint(String stopId, String acuId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(acuId, "acuId");
        Set<String> set = this.unlockClickedAccessPointIdsPerStopId.get(stopId);
        if (set != null) {
            return set.contains(acuId);
        }
        return false;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.ON_DUTY_SESSION;
    }

    @Override // com.amazon.rabbit.android.accessinformation.repository.StopSecureAccessUnlockClickStore
    public void setButtonWasClicked(String stopId, String acuId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(acuId, "acuId");
        ConcurrentHashMap<String, Set<String>> concurrentHashMap = this.unlockClickedAccessPointIdsPerStopId;
        final LifecycleStateHandler$$ExternalSyntheticLambda4 lifecycleStateHandler$$ExternalSyntheticLambda4 = new LifecycleStateHandler$$ExternalSyntheticLambda4(3);
        concurrentHashMap.computeIfAbsent(stopId, new Function() { // from class: com.amazon.rabbit.android.accessinformation.repository.StopSecureAccessUnlockClickStoreImpl$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return StopSecureAccessUnlockClickStoreImpl.setButtonWasClicked$lambda$1(lifecycleStateHandler$$ExternalSyntheticLambda4, obj);
            }
        }).add(acuId);
    }
}
