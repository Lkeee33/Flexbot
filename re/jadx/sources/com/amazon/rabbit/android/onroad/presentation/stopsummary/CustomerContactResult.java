package com.amazon.rabbit.android.onroad.presentation.stopsummary;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomerContactResult.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/CustomerContactResult;", "", "autoMarkedCompleted", "", "customerContactTimestamp", "", "<init>", "(ZLjava/lang/Long;)V", "getAutoMarkedCompleted", "()Z", "getCustomerContactTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(ZLjava/lang/Long;)Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/CustomerContactResult;", "equals", "other", "hashCode", "", "toString", "", "Companion", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CustomerContactResult {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CustomerContactResult FAILED = new CustomerContactResult(false, null);
    private final boolean autoMarkedCompleted;
    private final Long customerContactTimestamp;

    /* JADX INFO: compiled from: CustomerContactResult.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/CustomerContactResult$Companion;", "", "<init>", "()V", "FAILED", "Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/CustomerContactResult;", "getFAILED", "()Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/CustomerContactResult;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CustomerContactResult getFAILED() {
            return CustomerContactResult.FAILED;
        }
    }

    public CustomerContactResult(boolean z2, Long l2) {
        this.autoMarkedCompleted = z2;
        this.customerContactTimestamp = l2;
    }

    public static /* synthetic */ CustomerContactResult copy$default(CustomerContactResult customerContactResult, boolean z2, Long l2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = customerContactResult.autoMarkedCompleted;
        }
        if ((i2 & 2) != 0) {
            l2 = customerContactResult.customerContactTimestamp;
        }
        return customerContactResult.copy(z2, l2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAutoMarkedCompleted() {
        return this.autoMarkedCompleted;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getCustomerContactTimestamp() {
        return this.customerContactTimestamp;
    }

    public final CustomerContactResult copy(boolean autoMarkedCompleted, Long customerContactTimestamp) {
        return new CustomerContactResult(autoMarkedCompleted, customerContactTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerContactResult)) {
            return false;
        }
        CustomerContactResult customerContactResult = (CustomerContactResult) other;
        return this.autoMarkedCompleted == customerContactResult.autoMarkedCompleted && Intrinsics.areEqual(this.customerContactTimestamp, customerContactResult.customerContactTimestamp);
    }

    public final boolean getAutoMarkedCompleted() {
        return this.autoMarkedCompleted;
    }

    public final Long getCustomerContactTimestamp() {
        return this.customerContactTimestamp;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.autoMarkedCompleted) * 31;
        Long l2 = this.customerContactTimestamp;
        return iHashCode + (l2 == null ? 0 : l2.hashCode());
    }

    public String toString() {
        return "CustomerContactResult(autoMarkedCompleted=" + this.autoMarkedCompleted + ", customerContactTimestamp=" + this.customerContactTimestamp + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
