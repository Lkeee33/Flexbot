package com.amazon.apollo.flex.scheduling.graphql.models.type;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeliveryRequestOption.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/type/DeliveryRequestOption;", "", "orderCount", "", "deliveryRequestCount", "", "<init>", "(ID)V", "getOrderCount", "()I", "getDeliveryRequestCount", "()D", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeliveryRequestOption {
    private final double deliveryRequestCount;
    private final int orderCount;

    public DeliveryRequestOption(int i2, double d2) {
        this.orderCount = i2;
        this.deliveryRequestCount = d2;
    }

    public static /* synthetic */ DeliveryRequestOption copy$default(DeliveryRequestOption deliveryRequestOption, int i2, double d2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = deliveryRequestOption.orderCount;
        }
        if ((i3 & 2) != 0) {
            d2 = deliveryRequestOption.deliveryRequestCount;
        }
        return deliveryRequestOption.copy(i2, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getOrderCount() {
        return this.orderCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getDeliveryRequestCount() {
        return this.deliveryRequestCount;
    }

    public final DeliveryRequestOption copy(int orderCount, double deliveryRequestCount) {
        return new DeliveryRequestOption(orderCount, deliveryRequestCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryRequestOption)) {
            return false;
        }
        DeliveryRequestOption deliveryRequestOption = (DeliveryRequestOption) other;
        return this.orderCount == deliveryRequestOption.orderCount && Double.compare(this.deliveryRequestCount, deliveryRequestOption.deliveryRequestCount) == 0;
    }

    public final double getDeliveryRequestCount() {
        return this.deliveryRequestCount;
    }

    public final int getOrderCount() {
        return this.orderCount;
    }

    public int hashCode() {
        return Double.hashCode(this.deliveryRequestCount) + (Integer.hashCode(this.orderCount) * 31);
    }

    public String toString() {
        return "DeliveryRequestOption(orderCount=" + this.orderCount + ", deliveryRequestCount=" + this.deliveryRequestCount + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
