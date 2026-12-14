package com.amazon.rabbit.returns.business.returnsprovider;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RafikiReturnablesFilteringStrategy.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnsprovider/FilterTrsOnlyStrategy;", "Lcom/amazon/rabbit/returns/business/returnsprovider/RafikiReturnablesFilteringStrategy;", "<init>", "()V", "getFilteredPackages", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "source", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FilterTrsOnlyStrategy implements RafikiReturnablesFilteringStrategy {
    public static final FilterTrsOnlyStrategy INSTANCE = new FilterTrsOnlyStrategy();

    private FilterTrsOnlyStrategy() {
    }

    @Override // com.amazon.rabbit.returns.business.returnsprovider.RafikiReturnablesFilteringStrategy
    public List<ReturnablesListItem> getFilteredPackages(List<ReturnablesListItem> source) {
        Intrinsics.checkNotNullParameter(source, "source");
        ArrayList arrayList = new ArrayList();
        for (Object obj : source) {
            String transportRequestId = ((ReturnablesListItem) obj).getTransportRequestId();
            if (transportRequestId != null && transportRequestId.length() != 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
