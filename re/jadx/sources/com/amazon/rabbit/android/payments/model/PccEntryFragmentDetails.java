package com.amazon.rabbit.android.payments.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payments.presentation.PccEntryActivity;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PccEntryFragmentDetails.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0004HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/payments/model/PccEntryFragmentDetails;", "Ljava/io/Serializable;", PccEntryActivity.SHIPMENT_TO_PCC_MAP, "", "", "amountValue", "Ljava/math/BigDecimal;", "amountCurrency", "Ljava/util/Currency;", "<init>", "(Ljava/util/Map;Ljava/math/BigDecimal;Ljava/util/Currency;)V", "getShipmentToPccMap", "()Ljava/util/Map;", "getAmountValue", "()Ljava/math/BigDecimal;", "getAmountCurrency", "()Ljava/util/Currency;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "PaymentSDKModule_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PccEntryFragmentDetails implements Serializable {
    private final Currency amountCurrency;
    private final BigDecimal amountValue;
    private final Map<String, String> shipmentToPccMap;

    public PccEntryFragmentDetails(Map<String, String> shipmentToPccMap, BigDecimal amountValue, Currency amountCurrency) {
        Intrinsics.checkNotNullParameter(shipmentToPccMap, "shipmentToPccMap");
        Intrinsics.checkNotNullParameter(amountValue, "amountValue");
        Intrinsics.checkNotNullParameter(amountCurrency, "amountCurrency");
        this.shipmentToPccMap = shipmentToPccMap;
        this.amountValue = amountValue;
        this.amountCurrency = amountCurrency;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PccEntryFragmentDetails copy$default(PccEntryFragmentDetails pccEntryFragmentDetails, Map map, BigDecimal bigDecimal, Currency currency, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = pccEntryFragmentDetails.shipmentToPccMap;
        }
        if ((i2 & 2) != 0) {
            bigDecimal = pccEntryFragmentDetails.amountValue;
        }
        if ((i2 & 4) != 0) {
            currency = pccEntryFragmentDetails.amountCurrency;
        }
        return pccEntryFragmentDetails.copy(map, bigDecimal, currency);
    }

    public final Map<String, String> component1() {
        return this.shipmentToPccMap;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BigDecimal getAmountValue() {
        return this.amountValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Currency getAmountCurrency() {
        return this.amountCurrency;
    }

    public final PccEntryFragmentDetails copy(Map<String, String> shipmentToPccMap, BigDecimal amountValue, Currency amountCurrency) {
        Intrinsics.checkNotNullParameter(shipmentToPccMap, "shipmentToPccMap");
        Intrinsics.checkNotNullParameter(amountValue, "amountValue");
        Intrinsics.checkNotNullParameter(amountCurrency, "amountCurrency");
        return new PccEntryFragmentDetails(shipmentToPccMap, amountValue, amountCurrency);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PccEntryFragmentDetails)) {
            return false;
        }
        PccEntryFragmentDetails pccEntryFragmentDetails = (PccEntryFragmentDetails) other;
        return Intrinsics.areEqual(this.shipmentToPccMap, pccEntryFragmentDetails.shipmentToPccMap) && Intrinsics.areEqual(this.amountValue, pccEntryFragmentDetails.amountValue) && Intrinsics.areEqual(this.amountCurrency, pccEntryFragmentDetails.amountCurrency);
    }

    public final Currency getAmountCurrency() {
        return this.amountCurrency;
    }

    public final BigDecimal getAmountValue() {
        return this.amountValue;
    }

    public final Map<String, String> getShipmentToPccMap() {
        return this.shipmentToPccMap;
    }

    public int hashCode() {
        return this.amountCurrency.hashCode() + ((this.amountValue.hashCode() + (this.shipmentToPccMap.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "PccEntryFragmentDetails(shipmentToPccMap=" + this.shipmentToPccMap + ", amountValue=" + this.amountValue + ", amountCurrency=" + this.amountCurrency + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
