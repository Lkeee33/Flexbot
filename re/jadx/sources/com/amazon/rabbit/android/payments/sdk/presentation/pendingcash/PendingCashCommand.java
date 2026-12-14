package com.amazon.rabbit.android.payments.sdk.presentation.pendingcash;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PendingCashInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashCommand;", "", "<init>", "()V", "LoadBreakdown", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashCommand$LoadBreakdown;", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PendingCashCommand {

    /* JADX INFO: compiled from: PendingCashInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashCommand$LoadBreakdown;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LoadBreakdown extends PendingCashCommand {
        public static final LoadBreakdown INSTANCE = new LoadBreakdown();

        private LoadBreakdown() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof LoadBreakdown);
        }

        public int hashCode() {
            return -349139065;
        }

        public String toString() {
            return "LoadBreakdown";
        }
    }

    private PendingCashCommand() {
    }

    public /* synthetic */ PendingCashCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
