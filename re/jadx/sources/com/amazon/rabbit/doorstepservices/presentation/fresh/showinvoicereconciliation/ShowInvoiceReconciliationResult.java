package com.amazon.rabbit.doorstepservices.presentation.fresh.showinvoicereconciliation;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShowInvoiceReconciliationContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\r\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000eJ\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005HÀ\u0003¢\u0006\u0002\b\u0010J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0006HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/fresh/showinvoicereconciliation/ShowInvoiceReconciliationResult;", "", "totalNumberOfItems", "", "itemIdToReasonCodePositionMap", "", "", "<init>", "(ILjava/util/Map;)V", "getTotalNumberOfItems$RabbitAndroidDoorStepServices_release", "()I", "getItemIdToReasonCodePositionMap$RabbitAndroidDoorStepServices_release", "()Ljava/util/Map;", "component1", "component1$RabbitAndroidDoorStepServices_release", "component2", "component2$RabbitAndroidDoorStepServices_release", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ShowInvoiceReconciliationResult {
    private final Map<String, Integer> itemIdToReasonCodePositionMap;
    private final int totalNumberOfItems;

    public ShowInvoiceReconciliationResult(int i2, Map<String, Integer> itemIdToReasonCodePositionMap) {
        Intrinsics.checkNotNullParameter(itemIdToReasonCodePositionMap, "itemIdToReasonCodePositionMap");
        this.totalNumberOfItems = i2;
        this.itemIdToReasonCodePositionMap = itemIdToReasonCodePositionMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShowInvoiceReconciliationResult copy$default(ShowInvoiceReconciliationResult showInvoiceReconciliationResult, int i2, Map map, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = showInvoiceReconciliationResult.totalNumberOfItems;
        }
        if ((i3 & 2) != 0) {
            map = showInvoiceReconciliationResult.itemIdToReasonCodePositionMap;
        }
        return showInvoiceReconciliationResult.copy(i2, map);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final int getTotalNumberOfItems() {
        return this.totalNumberOfItems;
    }

    public final Map<String, Integer> component2$RabbitAndroidDoorStepServices_release() {
        return this.itemIdToReasonCodePositionMap;
    }

    public final ShowInvoiceReconciliationResult copy(int totalNumberOfItems, Map<String, Integer> itemIdToReasonCodePositionMap) {
        Intrinsics.checkNotNullParameter(itemIdToReasonCodePositionMap, "itemIdToReasonCodePositionMap");
        return new ShowInvoiceReconciliationResult(totalNumberOfItems, itemIdToReasonCodePositionMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowInvoiceReconciliationResult)) {
            return false;
        }
        ShowInvoiceReconciliationResult showInvoiceReconciliationResult = (ShowInvoiceReconciliationResult) other;
        return this.totalNumberOfItems == showInvoiceReconciliationResult.totalNumberOfItems && Intrinsics.areEqual(this.itemIdToReasonCodePositionMap, showInvoiceReconciliationResult.itemIdToReasonCodePositionMap);
    }

    public final Map<String, Integer> getItemIdToReasonCodePositionMap$RabbitAndroidDoorStepServices_release() {
        return this.itemIdToReasonCodePositionMap;
    }

    public final int getTotalNumberOfItems$RabbitAndroidDoorStepServices_release() {
        return this.totalNumberOfItems;
    }

    public int hashCode() {
        return this.itemIdToReasonCodePositionMap.hashCode() + (Integer.hashCode(this.totalNumberOfItems) * 31);
    }

    public String toString() {
        return "ShowInvoiceReconciliationResult(totalNumberOfItems=" + this.totalNumberOfItems + ", itemIdToReasonCodePositionMap=" + this.itemIdToReasonCodePositionMap + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
