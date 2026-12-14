package com.amazon.rabbit.lasthundredyards.models;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline0;
import androidx.compose.runtime.CompositionImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J9\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ExchangeNotes;", "", "customerSupportNotes", "", "", "orderInstructions", "additionalAddressInfo", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getCustomerSupportNotes", "()Ljava/util/List;", "getOrderInstructions", "getAdditionalAddressInfo", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExchangeNotes {
    private final List<String> additionalAddressInfo;
    private final List<String> customerSupportNotes;
    private final List<String> orderInstructions;

    public ExchangeNotes(List<String> customerSupportNotes, List<String> orderInstructions, List<String> additionalAddressInfo) {
        Intrinsics.checkNotNullParameter(customerSupportNotes, "customerSupportNotes");
        Intrinsics.checkNotNullParameter(orderInstructions, "orderInstructions");
        Intrinsics.checkNotNullParameter(additionalAddressInfo, "additionalAddressInfo");
        this.customerSupportNotes = customerSupportNotes;
        this.orderInstructions = orderInstructions;
        this.additionalAddressInfo = additionalAddressInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExchangeNotes copy$default(ExchangeNotes exchangeNotes, List list, List list2, List list3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = exchangeNotes.customerSupportNotes;
        }
        if ((i2 & 2) != 0) {
            list2 = exchangeNotes.orderInstructions;
        }
        if ((i2 & 4) != 0) {
            list3 = exchangeNotes.additionalAddressInfo;
        }
        return exchangeNotes.copy(list, list2, list3);
    }

    public final List<String> component1() {
        return this.customerSupportNotes;
    }

    public final List<String> component2() {
        return this.orderInstructions;
    }

    public final List<String> component3() {
        return this.additionalAddressInfo;
    }

    public final ExchangeNotes copy(List<String> customerSupportNotes, List<String> orderInstructions, List<String> additionalAddressInfo) {
        Intrinsics.checkNotNullParameter(customerSupportNotes, "customerSupportNotes");
        Intrinsics.checkNotNullParameter(orderInstructions, "orderInstructions");
        Intrinsics.checkNotNullParameter(additionalAddressInfo, "additionalAddressInfo");
        return new ExchangeNotes(customerSupportNotes, orderInstructions, additionalAddressInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExchangeNotes)) {
            return false;
        }
        ExchangeNotes exchangeNotes = (ExchangeNotes) other;
        return Intrinsics.areEqual(this.customerSupportNotes, exchangeNotes.customerSupportNotes) && Intrinsics.areEqual(this.orderInstructions, exchangeNotes.orderInstructions) && Intrinsics.areEqual(this.additionalAddressInfo, exchangeNotes.additionalAddressInfo);
    }

    public final List<String> getAdditionalAddressInfo() {
        return this.additionalAddressInfo;
    }

    public final List<String> getCustomerSupportNotes() {
        return this.customerSupportNotes;
    }

    public final List<String> getOrderInstructions() {
        return this.orderInstructions;
    }

    public int hashCode() {
        return this.additionalAddressInfo.hashCode() + B$$ExternalSyntheticOutline0.m(this.customerSupportNotes.hashCode() * 31, 31, this.orderInstructions);
    }

    public String toString() {
        List<String> list = this.customerSupportNotes;
        List<String> list2 = this.orderInstructions;
        return D$$ExternalSyntheticOutline0.m(CompositionImpl$$ExternalSyntheticOutline0.m("ExchangeNotes(customerSupportNotes=", ", orderInstructions=", ", additionalAddressInfo=", list, list2), this.additionalAddressInfo, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
