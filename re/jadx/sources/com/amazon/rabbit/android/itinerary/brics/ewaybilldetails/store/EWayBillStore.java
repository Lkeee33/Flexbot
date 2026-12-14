package com.amazon.rabbit.android.itinerary.brics.ewaybilldetails.store;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: EWayBillStore.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u000b\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/store/EWayBillStore;", "", "billExists", "", "scannableId", "", "persistBill", "", "pdfBytes", "", "getReadableBillPath", "deleteStaleFiles", "currentScannableIds", "", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EWayBillStore {
    boolean billExists(String scannableId);

    void deleteStaleFiles(List<String> currentScannableIds);

    String getReadableBillPath(String scannableId);

    void persistBill(byte[] pdfBytes, String scannableId);
}
