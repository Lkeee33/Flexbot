package com.amazon.deposits.model;

import com.amazon.rabbit.android.presentation.pickup.fsm.FSMConstants;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: DepositRefundOrder.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u00101\u001a\u000202J\u0016\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208J\u000e\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\rJ\u0016\u00109\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208J\u000e\u00109\u001a\u0002042\u0006\u00105\u001a\u000206R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\u0013R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\n\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\n\"\u0004\b\"\u0010\u0013R\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R\u001a\u0010,\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010.\"\u0004\b/\u00100¨\u0006:"}, d2 = {"Lcom/amazon/deposits/model/DepositRefundOrder;", "", "<init>", "()V", "backingReturnedDepositItemDetails", "", "Lcom/amazon/deposits/model/ReturnedDepositItem;", "id", "", "getId", "()Ljava/lang/String;", "returnedDepositItemDetails", "", "Lcom/amazon/deposits/model/IReturnedDepositItem;", "getReturnedDepositItemDetails", "()Ljava/util/List;", "customerId", "getCustomerId", "setCustomerId", "(Ljava/lang/String;)V", "packageId", "getPackageId", "setPackageId", FSMConstants.ORDER_ID, "getOrderId", "setOrderId", "status", "Lcom/amazon/deposits/model/DepositRefundOrderStatus;", "getStatus", "()Lcom/amazon/deposits/model/DepositRefundOrderStatus;", "setStatus", "(Lcom/amazon/deposits/model/DepositRefundOrderStatus;)V", "customerSignImageId", "getCustomerSignImageId", "setCustomerSignImageId", "creationTime", "Lorg/joda/time/DateTime;", "getCreationTime", "()Lorg/joda/time/DateTime;", "setCreationTime", "(Lorg/joda/time/DateTime;)V", "lastUpdateTime", "getLastUpdateTime", "setLastUpdateTime", "isSynced", "", "()Z", "setSynced", "(Z)V", "getTotalRefundAmount", "Lcom/amazon/deposits/model/MonetaryAmount;", "addDepositItem", "", "item", "Lcom/amazon/deposits/model/IDepositItem;", "quantity", "", "removeDepositItem", "DepositsRefundSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DepositRefundOrder {
    private DateTime creationTime;
    private String customerId;
    private String customerSignImageId;
    private boolean isSynced;
    private DateTime lastUpdateTime;
    private String orderId;
    private String packageId;
    private List<ReturnedDepositItem> backingReturnedDepositItemDetails = new ArrayList();
    private final String id = AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m("toString(...)");
    private DepositRefundOrderStatus status = DepositRefundOrderStatus.PENDING_PLACEMENT;

    public DepositRefundOrder() {
        DateTime dateTimeNow = DateTime.now();
        Intrinsics.checkNotNullExpressionValue(dateTimeNow, "now(...)");
        this.creationTime = dateTimeNow;
        this.lastUpdateTime = dateTimeNow;
    }

    public final void addDepositItem(IDepositItem item, int quantity) {
        Intrinsics.checkNotNullParameter(item, "item");
        Preconditions.checkArgument(quantity > 0, "Quantity of Deposit item to be returned must be > 0", new Object[0]);
        for (ReturnedDepositItem returnedDepositItem : this.backingReturnedDepositItemDetails) {
            if (returnedDepositItem.getDepositItem().getId().equals(item.getId())) {
                returnedDepositItem.setDepositItem(item);
                returnedDepositItem.setQuantity(quantity);
                return;
            }
        }
        this.backingReturnedDepositItemDetails.add(new ReturnedDepositItem(item, quantity));
    }

    public final void addDepositItem(IReturnedDepositItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        addDepositItem(item.getDepositItem(), item.getQuantity());
    }

    public final DateTime getCreationTime() {
        return this.creationTime;
    }

    public final String getCustomerId() {
        return this.customerId;
    }

    public final String getCustomerSignImageId() {
        return this.customerSignImageId;
    }

    public final String getId() {
        return this.id;
    }

    public final DateTime getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getPackageId() {
        return this.packageId;
    }

    public final List<IReturnedDepositItem> getReturnedDepositItemDetails() {
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) this.backingReturnedDepositItemDetails);
        Intrinsics.checkNotNullExpressionValue(immutableListCopyOf, "copyOf(...)");
        return immutableListCopyOf;
    }

    public final DepositRefundOrderStatus getStatus() {
        return this.status;
    }

    public final MonetaryAmount getTotalRefundAmount() {
        MonetaryAmount zero = MonetaryAmount.INSTANCE.getZERO();
        if (this.backingReturnedDepositItemDetails.isEmpty()) {
            return zero;
        }
        List<ReturnedDepositItem> list = this.backingReturnedDepositItemDetails;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ReturnedDepositItem) it.next()).getTotalRefundAmount());
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it2.next();
        while (it2.hasNext()) {
            next = ((MonetaryAmount) next).plus((MonetaryAmount) it2.next());
        }
        return (MonetaryAmount) next;
    }

    /* JADX INFO: renamed from: isSynced, reason: from getter */
    public final boolean getIsSynced() {
        return this.isSynced;
    }

    public final void removeDepositItem(IDepositItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        removeDepositItem(item, Integer.MAX_VALUE);
    }

    public final void removeDepositItem(IDepositItem item, int quantity) {
        Object next;
        Intrinsics.checkNotNullParameter(item, "item");
        Preconditions.checkArgument(quantity > 0, "Quantity of Returned Item to be removed must be > 0", new Object[0]);
        Iterator<T> it = this.backingReturnedDepositItemDetails.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((ReturnedDepositItem) next).getDepositItem().getId().equals(item.getId()));
        ReturnedDepositItem returnedDepositItem = (ReturnedDepositItem) next;
        if (returnedDepositItem != null) {
            if (returnedDepositItem.getQuantity() <= quantity) {
                this.backingReturnedDepositItemDetails.remove(returnedDepositItem);
            } else {
                returnedDepositItem.setDepositItem(item);
                returnedDepositItem.setQuantity(returnedDepositItem.getQuantity() - quantity);
            }
        }
    }

    public final void setCreationTime(DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "<set-?>");
        this.creationTime = dateTime;
    }

    public final void setCustomerId(String str) {
        this.customerId = str;
    }

    public final void setCustomerSignImageId(String str) {
        this.customerSignImageId = str;
    }

    public final void setLastUpdateTime(DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "<set-?>");
        this.lastUpdateTime = dateTime;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final void setPackageId(String str) {
        this.packageId = str;
    }

    public final void setStatus(DepositRefundOrderStatus depositRefundOrderStatus) {
        Intrinsics.checkNotNullParameter(depositRefundOrderStatus, "<set-?>");
        this.status = depositRefundOrderStatus;
    }

    public final void setSynced(boolean z2) {
        this.isSynced = z2;
    }
}
