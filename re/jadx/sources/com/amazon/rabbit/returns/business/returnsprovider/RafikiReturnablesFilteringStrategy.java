package com.amazon.rabbit.returns.business.returnsprovider;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: RafikiReturnablesFilteringStrategy.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnsprovider/RafikiReturnablesFilteringStrategy;", "", "getFilteredPackages", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "source", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RafikiReturnablesFilteringStrategy {
    List<ReturnablesListItem> getFilteredPackages(List<ReturnablesListItem> source);
}
