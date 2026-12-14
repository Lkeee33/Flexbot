package com.amazon.deposits.gateway.model;

import com.amazon.rabbit.android.presentation.pickup.fsm.FSMConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositTransactionRequest.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/amazon/deposits/gateway/model/DepositTransactionRequest;", "", "<init>", "()V", FSMConstants.ORDER_ID, "", "getOrderId", "()Ljava/lang/String;", "setOrderId", "(Ljava/lang/String;)V", "accessToken", "getAccessToken", "setAccessToken", "scannableId", "getScannableId", "setScannableId", "transactionDate", "", "getTransactionDate", "()J", "setTransactionDate", "(J)V", "depositItems", "", "Lcom/amazon/deposits/gateway/model/DepositItems;", "getDepositItems", "()Ljava/util/List;", "setDepositItems", "(Ljava/util/List;)V", "DepositsRefundSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DepositTransactionRequest {
    private String orderId = "";
    private String accessToken = "";
    private String scannableId = "";
    private long transactionDate = System.currentTimeMillis();
    private List<DepositItems> depositItems = CollectionsKt__CollectionsKt.emptyList();

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final List<DepositItems> getDepositItems() {
        return this.depositItems;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getScannableId() {
        return this.scannableId;
    }

    public final long getTransactionDate() {
        return this.transactionDate;
    }

    public final void setAccessToken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessToken = str;
    }

    public final void setDepositItems(List<DepositItems> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.depositItems = list;
    }

    public final void setOrderId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.orderId = str;
    }

    public final void setScannableId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scannableId = str;
    }

    public final void setTransactionDate(long j2) {
        this.transactionDate = j2;
    }
}
