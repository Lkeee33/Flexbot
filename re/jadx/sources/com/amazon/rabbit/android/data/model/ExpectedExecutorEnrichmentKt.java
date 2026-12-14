package com.amazon.rabbit.android.data.model;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ExpectedExecutorEnrichment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\"\u001d\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0004¨\u0006\u0005"}, d2 = {"isRobotDelivery", "", "", "Lcom/amazon/rabbit/android/data/model/ExpectedExecutor;", "(Ljava/util/List;)Z", "public_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ExpectedExecutorEnrichmentKt {
    public static final boolean isRobotDelivery(List<ExpectedExecutor> list) {
        if (list != null) {
            List<ExpectedExecutor> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (((ExpectedExecutor) it.next()).getExecutorType() == ExecutorType.ADR) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
