package com.amazon.rabbit.android.data.remoteconfig;

import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteConfigIdRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigIdRegistry;", "", "listRemoteConfigIds", "", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "findByName", "name", "", "RabbitAndroidRemoteConfig-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RemoteConfigIdRegistry {

    /* JADX INFO: compiled from: RemoteConfigIdRegistry.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static RemoteConfigId findByName(RemoteConfigIdRegistry remoteConfigIdRegistry, String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return RemoteConfigIdRegistry.super.findByName(name);
        }
    }

    default RemoteConfigId findByName(String name) {
        Object next;
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator<T> it = listRemoteConfigIds().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((RemoteConfigId) next).getConfigName(), name)) {
                return (RemoteConfigId) next;
            }
        }
        next = null;
        return (RemoteConfigId) next;
    }

    Set<RemoteConfigId> listRemoteConfigIds();
}
