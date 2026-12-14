package com.amazon.rabbit.android.payments.sdk.presentation.pendingcash;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payments.sdk.intrinsics.PendingCashRecordSetFormatter;
import com.amazon.rabbit.android.payments.sdk.model.PendingCash;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PendingCashInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashEvent;", "", "<init>", "()V", "ShowInitialLiability", "RequestBreakdown", "ErrorLoadingBreakdown", "BreakdownLoading", "DataRefreshed", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashEvent$BreakdownLoading;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashEvent$DataRefreshed;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashEvent$ErrorLoadingBreakdown;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashEvent$RequestBreakdown;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashEvent$ShowInitialLiability;", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PendingCashEvent {

    /* JADX INFO: compiled from: PendingCashInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashEvent$BreakdownLoading;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BreakdownLoading extends PendingCashEvent {
        public static final BreakdownLoading INSTANCE = new BreakdownLoading();

        private BreakdownLoading() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof BreakdownLoading);
        }

        public int hashCode() {
            return 1129692544;
        }

        public String toString() {
            return "BreakdownLoading";
        }
    }

    /* JADX INFO: compiled from: PendingCashInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashEvent$DataRefreshed;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashEvent;", PendingCashRecordSetFormatter.DATA_FIELD, "Lcom/amazon/rabbit/android/payments/sdk/model/PendingCash;", "<init>", "(Lcom/amazon/rabbit/android/payments/sdk/model/PendingCash;)V", "getPendingCash", "()Lcom/amazon/rabbit/android/payments/sdk/model/PendingCash;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DataRefreshed extends PendingCashEvent {
        private final PendingCash pendingCash;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DataRefreshed(PendingCash pendingCash) {
            super(null);
            Intrinsics.checkNotNullParameter(pendingCash, "pendingCash");
            this.pendingCash = pendingCash;
        }

        public static /* synthetic */ DataRefreshed copy$default(DataRefreshed dataRefreshed, PendingCash pendingCash, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                pendingCash = dataRefreshed.pendingCash;
            }
            return dataRefreshed.copy(pendingCash);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PendingCash getPendingCash() {
            return this.pendingCash;
        }

        public final DataRefreshed copy(PendingCash pendingCash) {
            Intrinsics.checkNotNullParameter(pendingCash, "pendingCash");
            return new DataRefreshed(pendingCash);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DataRefreshed) && Intrinsics.areEqual(this.pendingCash, ((DataRefreshed) other).pendingCash);
        }

        public final PendingCash getPendingCash() {
            return this.pendingCash;
        }

        public int hashCode() {
            return this.pendingCash.hashCode();
        }

        public String toString() {
            return "DataRefreshed(pendingCash=" + this.pendingCash + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PendingCashInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashEvent$ErrorLoadingBreakdown;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ErrorLoadingBreakdown extends PendingCashEvent {
        public static final ErrorLoadingBreakdown INSTANCE = new ErrorLoadingBreakdown();

        private ErrorLoadingBreakdown() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ErrorLoadingBreakdown);
        }

        public int hashCode() {
            return -1377768472;
        }

        public String toString() {
            return "ErrorLoadingBreakdown";
        }
    }

    /* JADX INFO: compiled from: PendingCashInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashEvent$RequestBreakdown;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RequestBreakdown extends PendingCashEvent {
        public static final RequestBreakdown INSTANCE = new RequestBreakdown();

        private RequestBreakdown() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof RequestBreakdown);
        }

        public int hashCode() {
            return 1444652535;
        }

        public String toString() {
            return "RequestBreakdown";
        }
    }

    /* JADX INFO: compiled from: PendingCashInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashEvent$ShowInitialLiability;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashEvent;", PendingCashRecordSetFormatter.DATA_FIELD, "Lcom/amazon/rabbit/android/payments/sdk/model/PendingCash;", "<init>", "(Lcom/amazon/rabbit/android/payments/sdk/model/PendingCash;)V", "getPendingCash", "()Lcom/amazon/rabbit/android/payments/sdk/model/PendingCash;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowInitialLiability extends PendingCashEvent {
        private final PendingCash pendingCash;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowInitialLiability(PendingCash pendingCash) {
            super(null);
            Intrinsics.checkNotNullParameter(pendingCash, "pendingCash");
            this.pendingCash = pendingCash;
        }

        public static /* synthetic */ ShowInitialLiability copy$default(ShowInitialLiability showInitialLiability, PendingCash pendingCash, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                pendingCash = showInitialLiability.pendingCash;
            }
            return showInitialLiability.copy(pendingCash);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PendingCash getPendingCash() {
            return this.pendingCash;
        }

        public final ShowInitialLiability copy(PendingCash pendingCash) {
            Intrinsics.checkNotNullParameter(pendingCash, "pendingCash");
            return new ShowInitialLiability(pendingCash);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowInitialLiability) && Intrinsics.areEqual(this.pendingCash, ((ShowInitialLiability) other).pendingCash);
        }

        public final PendingCash getPendingCash() {
            return this.pendingCash;
        }

        public int hashCode() {
            return this.pendingCash.hashCode();
        }

        public String toString() {
            return "ShowInitialLiability(pendingCash=" + this.pendingCash + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private PendingCashEvent() {
    }

    public /* synthetic */ PendingCashEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
