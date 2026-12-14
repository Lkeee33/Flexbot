package com.amazon.rabbit.android.onroad.presentation.reviewsummary.exchangereviewsummary;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeDeliverySummaryTreeAdapterDelegate.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0015J)\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/reviewsummary/exchangereviewsummary/ExchangeSubstopHeaderRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "substopId", "", "addressLine", "recipientName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSubstopId$RabbitAndroidOnRoad_release", "()Ljava/lang/String;", "getAddressLine$RabbitAndroidOnRoad_release", "getRecipientName$RabbitAndroidOnRoad_release", "isSameItemAs", "", "other", "", "component1", "component1$RabbitAndroidOnRoad_release", "component2", "component2$RabbitAndroidOnRoad_release", "component3", "component3$RabbitAndroidOnRoad_release", "copy", "equals", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExchangeSubstopHeaderRow implements TreeNodeValue {
    private final String addressLine;
    private final String recipientName;
    private final String substopId;

    public ExchangeSubstopHeaderRow(String substopId, String addressLine, String str) {
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        Intrinsics.checkNotNullParameter(addressLine, "addressLine");
        this.substopId = substopId;
        this.addressLine = addressLine;
        this.recipientName = str;
    }

    public static /* synthetic */ ExchangeSubstopHeaderRow copy$default(ExchangeSubstopHeaderRow exchangeSubstopHeaderRow, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = exchangeSubstopHeaderRow.substopId;
        }
        if ((i2 & 2) != 0) {
            str2 = exchangeSubstopHeaderRow.addressLine;
        }
        if ((i2 & 4) != 0) {
            str3 = exchangeSubstopHeaderRow.recipientName;
        }
        return exchangeSubstopHeaderRow.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getSubstopId() {
        return this.substopId;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getAddressLine() {
        return this.addressLine;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getRecipientName() {
        return this.recipientName;
    }

    public final ExchangeSubstopHeaderRow copy(String substopId, String addressLine, String recipientName) {
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        Intrinsics.checkNotNullParameter(addressLine, "addressLine");
        return new ExchangeSubstopHeaderRow(substopId, addressLine, recipientName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExchangeSubstopHeaderRow)) {
            return false;
        }
        ExchangeSubstopHeaderRow exchangeSubstopHeaderRow = (ExchangeSubstopHeaderRow) other;
        return Intrinsics.areEqual(this.substopId, exchangeSubstopHeaderRow.substopId) && Intrinsics.areEqual(this.addressLine, exchangeSubstopHeaderRow.addressLine) && Intrinsics.areEqual(this.recipientName, exchangeSubstopHeaderRow.recipientName);
    }

    public final String getAddressLine$RabbitAndroidOnRoad_release() {
        return this.addressLine;
    }

    public final String getRecipientName$RabbitAndroidOnRoad_release() {
        return this.recipientName;
    }

    public final String getSubstopId$RabbitAndroidOnRoad_release() {
        return this.substopId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.substopId.hashCode() * 31, 31, this.addressLine);
        String str = this.recipientName;
        return iM + (str == null ? 0 : str.hashCode());
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof ExchangeSubstopHeaderRow) && Intrinsics.areEqual(this.substopId, ((ExchangeSubstopHeaderRow) other).substopId);
    }

    public String toString() {
        String str = this.substopId;
        String str2 = this.addressLine;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("ExchangeSubstopHeaderRow(substopId=", str, ", addressLine=", str2, ", recipientName="), this.recipientName, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
