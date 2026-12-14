package com.amazon.rabbit.returns.business.returnsreminderservice;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RRSRemindersExtensions.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"findByLocation", "Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$Reminders;", "", "locationId", "", "RabbitReturns-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RRSRemindersExtensionsKt {
    public static final RTSGetRemindersResponse.Reminders findByLocation(List<RTSGetRemindersResponse.Reminders> list, String locationId) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((RTSGetRemindersResponse.Reminders) next).getReturnLocationId(), locationId)) {
                return (RTSGetRemindersResponse.Reminders) next;
            }
        }
        next = null;
        return (RTSGetRemindersResponse.Reminders) next;
    }
}
