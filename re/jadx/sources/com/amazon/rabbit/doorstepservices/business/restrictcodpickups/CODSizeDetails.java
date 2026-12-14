package com.amazon.rabbit.doorstepservices.business.restrictcodpickups;

import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CODSizeDetails.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/restrictcodpickups/CODSizeDetails;", "", "totalValue", "Lcom/amazon/rabbit/android/data/currency/Money;", "totalVolume", "", "<init>", "(Lcom/amazon/rabbit/android/data/currency/Money;I)V", "getTotalValue", "()Lcom/amazon/rabbit/android/data/currency/Money;", "getTotalVolume", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CODSizeDetails {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CODSizeDetails ZERO;
    private final Money totalValue;
    private final int totalVolume;

    /* JADX INFO: compiled from: CODSizeDetails.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/restrictcodpickups/CODSizeDetails$Companion;", "", "<init>", "()V", "ZERO", "Lcom/amazon/rabbit/doorstepservices/business/restrictcodpickups/CODSizeDetails;", "getZERO", "()Lcom/amazon/rabbit/doorstepservices/business/restrictcodpickups/CODSizeDetails;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CODSizeDetails getZERO() {
            return CODSizeDetails.ZERO;
        }
    }

    static {
        Money ZERO2 = Money.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO2, "ZERO");
        ZERO = new CODSizeDetails(ZERO2, 0);
    }

    public CODSizeDetails(Money totalValue, int i2) {
        Intrinsics.checkNotNullParameter(totalValue, "totalValue");
        this.totalValue = totalValue;
        this.totalVolume = i2;
    }

    public static /* synthetic */ CODSizeDetails copy$default(CODSizeDetails cODSizeDetails, Money money, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            money = cODSizeDetails.totalValue;
        }
        if ((i3 & 2) != 0) {
            i2 = cODSizeDetails.totalVolume;
        }
        return cODSizeDetails.copy(money, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Money getTotalValue() {
        return this.totalValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotalVolume() {
        return this.totalVolume;
    }

    public final CODSizeDetails copy(Money totalValue, int totalVolume) {
        Intrinsics.checkNotNullParameter(totalValue, "totalValue");
        return new CODSizeDetails(totalValue, totalVolume);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CODSizeDetails)) {
            return false;
        }
        CODSizeDetails cODSizeDetails = (CODSizeDetails) other;
        return Intrinsics.areEqual(this.totalValue, cODSizeDetails.totalValue) && this.totalVolume == cODSizeDetails.totalVolume;
    }

    public final Money getTotalValue() {
        return this.totalValue;
    }

    public final int getTotalVolume() {
        return this.totalVolume;
    }

    public int hashCode() {
        return Integer.hashCode(this.totalVolume) + (this.totalValue.hashCode() * 31);
    }

    public String toString() {
        return "CODSizeDetails(totalValue=" + this.totalValue + ", totalVolume=" + this.totalVolume + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
