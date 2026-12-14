package com.amazon.rabbit.returns.business.returnsprovider;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RafikiReturnablesFilteringStrategy.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a/\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"filter", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "strategies", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/RafikiReturnablesFilteringStrategy;", "(Ljava/util/List;[Lcom/amazon/rabbit/returns/business/returnsprovider/RafikiReturnablesFilteringStrategy;)Ljava/util/List;", "RabbitReturns-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RafikiReturnablesFilteringStrategyKt {
    public static final List<ReturnablesListItem> filter(List<ReturnablesListItem> list, RafikiReturnablesFilteringStrategy... strategies) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(strategies, "strategies");
        for (RafikiReturnablesFilteringStrategy rafikiReturnablesFilteringStrategy : strategies) {
            list = rafikiReturnablesFilteringStrategy.getFilteredPackages(list);
        }
        return list;
    }
}
