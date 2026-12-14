package com.amazon.rabbit.android.business.weblabs;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WeblabIdLookup.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"federatedWeblabId", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "Lcom/amazon/rabbit/android/business/weblabs/RabbitWeblabClient;", "key", "", "app_StandaloneDefaultPermProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WeblabIdLookupKt {
    public static final WeblabId federatedWeblabId(RabbitWeblabClient rabbitWeblabClient, String key) {
        Object next;
        Intrinsics.checkNotNullParameter(rabbitWeblabClient, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator<T> it = rabbitWeblabClient.listWeblabs().iterator();
        while (it.hasNext()) {
            next = it.next();
            WeblabId weblabId = (WeblabId) next;
            if (Intrinsics.areEqual(weblabId.getTag(), key) || Intrinsics.areEqual(weblabId.getName(), key)) {
                return (WeblabId) next;
            }
        }
        next = null;
        return (WeblabId) next;
    }
}
