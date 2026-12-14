package com.amazon.rabbit.android.securedelivery.data;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TRsSecureDeliveryFulfillmentFlow.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000bJ*\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0005\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/data/TRsSecureDeliveryFulfillmentFlow;", "", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", "", "isSecureDeliveryFulfillmentFlow", "", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;)V", "getTrIds", "()Ljava/util/List;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/util/List;Ljava/lang/Boolean;)Lcom/amazon/rabbit/android/securedelivery/data/TRsSecureDeliveryFulfillmentFlow;", "equals", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TRsSecureDeliveryFulfillmentFlow {
    private final Boolean isSecureDeliveryFulfillmentFlow;
    private final List<String> trIds;

    public TRsSecureDeliveryFulfillmentFlow(List<String> trIds, Boolean bool) {
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        this.trIds = trIds;
        this.isSecureDeliveryFulfillmentFlow = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TRsSecureDeliveryFulfillmentFlow copy$default(TRsSecureDeliveryFulfillmentFlow tRsSecureDeliveryFulfillmentFlow, List list, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = tRsSecureDeliveryFulfillmentFlow.trIds;
        }
        if ((i2 & 2) != 0) {
            bool = tRsSecureDeliveryFulfillmentFlow.isSecureDeliveryFulfillmentFlow;
        }
        return tRsSecureDeliveryFulfillmentFlow.copy(list, bool);
    }

    public final List<String> component1() {
        return this.trIds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsSecureDeliveryFulfillmentFlow() {
        return this.isSecureDeliveryFulfillmentFlow;
    }

    public final TRsSecureDeliveryFulfillmentFlow copy(List<String> trIds, Boolean isSecureDeliveryFulfillmentFlow) {
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        return new TRsSecureDeliveryFulfillmentFlow(trIds, isSecureDeliveryFulfillmentFlow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TRsSecureDeliveryFulfillmentFlow)) {
            return false;
        }
        TRsSecureDeliveryFulfillmentFlow tRsSecureDeliveryFulfillmentFlow = (TRsSecureDeliveryFulfillmentFlow) other;
        return Intrinsics.areEqual(this.trIds, tRsSecureDeliveryFulfillmentFlow.trIds) && Intrinsics.areEqual(this.isSecureDeliveryFulfillmentFlow, tRsSecureDeliveryFulfillmentFlow.isSecureDeliveryFulfillmentFlow);
    }

    public final List<String> getTrIds() {
        return this.trIds;
    }

    public int hashCode() {
        int iHashCode = this.trIds.hashCode() * 31;
        Boolean bool = this.isSecureDeliveryFulfillmentFlow;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final Boolean isSecureDeliveryFulfillmentFlow() {
        return this.isSecureDeliveryFulfillmentFlow;
    }

    public String toString() {
        return "TRsSecureDeliveryFulfillmentFlow(trIds=" + this.trIds + ", isSecureDeliveryFulfillmentFlow=" + this.isSecureDeliveryFulfillmentFlow + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
