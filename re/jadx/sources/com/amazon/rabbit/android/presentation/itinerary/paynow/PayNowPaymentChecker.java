package com.amazon.rabbit.android.presentation.itinerary.paynow;

import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: PayNowPaymentChecker.kt */
/* JADX INFO: loaded from: classes9.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\bH\u0002¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/paynow/PayNowPaymentChecker;", "", "<init>", "()V", "isFullyPaidViaPayNow", "", "transportRequests", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "isPaidViaPayNow", "tr", "Companion", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PayNowPaymentChecker {
    private static final String PAYNOW_STATUS_SUCCESS = "SUCCESS";

    @Inject
    public PayNowPaymentChecker() {
    }

    private final boolean isPaidViaPayNow(TransportRequest tr) {
        return StringsKt__StringsJVMKt.equals("SUCCESS", tr.getPayNowPaymentStatus(), true);
    }

    public final boolean isFullyPaidViaPayNow(List<TransportRequest> transportRequests) {
        List<TransportRequest> list = transportRequests;
        if (list == null || list.isEmpty()) {
            return false;
        }
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(transportRequests);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            if (((TransportRequest) obj).isCODTR()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!isPaidViaPayNow((TransportRequest) it.next())) {
                    return false;
                }
            }
        }
        return true;
    }
}
