package com.amazon.rabbit.android.payments.model;

import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EntityPaymentStatus.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001#B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012J\u0014\u0010\u0013\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012J\u0014\u0010\u0014\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012J\u0014\u0010\u0015\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012J\u001e\u0010\u0016\u001a\u00020\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u0018\u001a\u00020\u0004H\u0002J(\u0010\u0019\u001a\u00020\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u0010H\u0002J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0015\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001f\u0010\u001e\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u001f\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0004HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\n8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/payments/model/EntityPaymentStatus;", "", "paymentStatusByScannableId", "", "", "<init>", "(Ljava/util/Map;)V", "getPaymentStatusByScannableId", "()Ljava/util/Map;", "successfulScannableIds", "Ljava/util/ArrayList;", "getSuccessfulScannableIds", "()Ljava/util/ArrayList;", "failedScannableIds", "getFailedScannableIds", "allSuccess", "", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "", "partialSuccess", "hasFailedTransactions", "hasPendingTransactions", "allMatch", "keys", "status", "anyMatch", "nullable", "getNumSuccessful", "", "component1", "copy", "equals", "other", "hashCode", "toString", "Companion", "PaymentSDKModule_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EntityPaymentStatus {
    private final Map<String, String> paymentStatusByScannableId;
    public static final String TRANSACTION_INITIATED = "TRANSACTION_INITIATED";
    public static final String TRANSACTION_DECLINED = "TRANSACTION_DECLINED";
    public static final String TRANSACTION_COMPLETE = "TRANSACTION_COMPLETE";
    public static final String PAYURL_NOTIFIED = "PAYURL_NOTIFIED";
    public static final String SUCCESS = "TRANSACTION_COMPLETE";

    public EntityPaymentStatus(Map<String, String> paymentStatusByScannableId) {
        Intrinsics.checkNotNullParameter(paymentStatusByScannableId, "paymentStatusByScannableId");
        this.paymentStatusByScannableId = paymentStatusByScannableId;
    }

    private final boolean allMatch(List<String> keys, String status) {
        Iterator<String> it = keys.iterator();
        while (it.hasNext()) {
            if (!Intrinsics.areEqual(this.paymentStatusByScannableId.get(it.next()), status)) {
                return false;
            }
        }
        return true;
    }

    private final boolean anyMatch(List<String> keys, String status, boolean nullable) {
        Iterator<String> it = keys.iterator();
        while (it.hasNext()) {
            String str = this.paymentStatusByScannableId.get(it.next());
            if (Intrinsics.areEqual(status, str)) {
                return true;
            }
            if (nullable && str == null) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean anyMatch$default(EntityPaymentStatus entityPaymentStatus, List list, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        return entityPaymentStatus.anyMatch(list, str, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EntityPaymentStatus copy$default(EntityPaymentStatus entityPaymentStatus, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = entityPaymentStatus.paymentStatusByScannableId;
        }
        return entityPaymentStatus.copy(map);
    }

    public final boolean allSuccess(List<String> scannableIds) {
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        return allMatch(scannableIds, TRANSACTION_COMPLETE);
    }

    public final Map<String, String> component1() {
        return this.paymentStatusByScannableId;
    }

    public final EntityPaymentStatus copy(Map<String, String> paymentStatusByScannableId) {
        Intrinsics.checkNotNullParameter(paymentStatusByScannableId, "paymentStatusByScannableId");
        return new EntityPaymentStatus(paymentStatusByScannableId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof EntityPaymentStatus) && Intrinsics.areEqual(this.paymentStatusByScannableId, ((EntityPaymentStatus) other).paymentStatusByScannableId);
    }

    public final ArrayList<String> getFailedScannableIds() {
        ArrayList<String> arrayList = new ArrayList<>();
        Map<String, String> map = this.paymentStatusByScannableId;
        Intrinsics.checkNotNull(map);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (!Intrinsics.areEqual(TRANSACTION_COMPLETE, entry.getValue())) {
                arrayList.add(key);
            }
        }
        return arrayList;
    }

    public final int getNumSuccessful() {
        Iterator<Map.Entry<String, String>> it = this.paymentStatusByScannableId.entrySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(TRANSACTION_COMPLETE, it.next().getValue())) {
                i2++;
            }
        }
        return i2;
    }

    public final Map<String, String> getPaymentStatusByScannableId() {
        return this.paymentStatusByScannableId;
    }

    public final ArrayList<String> getSuccessfulScannableIds() {
        ArrayList<String> arrayList = new ArrayList<>();
        Map<String, String> map = this.paymentStatusByScannableId;
        Intrinsics.checkNotNull(map);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (Intrinsics.areEqual(TRANSACTION_COMPLETE, entry.getValue())) {
                arrayList.add(key);
            }
        }
        return arrayList;
    }

    public final boolean hasFailedTransactions(List<String> scannableIds) {
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        return anyMatch$default(this, scannableIds, TRANSACTION_DECLINED, false, 4, null);
    }

    public final boolean hasPendingTransactions(List<String> scannableIds) {
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        return anyMatch(scannableIds, TRANSACTION_INITIATED, true);
    }

    public int hashCode() {
        return this.paymentStatusByScannableId.hashCode();
    }

    public final boolean partialSuccess(List<String> scannableIds) {
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        return anyMatch$default(this, scannableIds, TRANSACTION_COMPLETE, false, 4, null);
    }

    public String toString() {
        return DoubleList$$ExternalSyntheticOutline1.m("EntityPaymentStatus(paymentStatusByScannableId=", CrashDetailKeys.CLOSED_PARENTHESIS, this.paymentStatusByScannableId);
    }
}
