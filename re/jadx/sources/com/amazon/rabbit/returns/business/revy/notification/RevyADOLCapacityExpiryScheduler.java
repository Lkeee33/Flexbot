package com.amazon.rabbit.returns.business.revy.notification;

import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: RevyADOLCapacityExpiryScheduler.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J7\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&¢\u0006\u0002\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/notification/RevyADOLCapacityExpiryScheduler;", "", "schedule", "", "expiryEpochMillis", "", "returnByEpochMillis", "locationName", "", "returnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;)V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RevyADOLCapacityExpiryScheduler {
    void schedule(Long expiryEpochMillis, Long returnByEpochMillis, String locationName, List<ReturnablesListItem> returnableItems);
}
