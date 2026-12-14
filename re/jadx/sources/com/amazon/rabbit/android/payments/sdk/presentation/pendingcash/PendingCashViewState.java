package com.amazon.rabbit.android.payments.sdk.presentation.pendingcash;

import a.B$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payments.sdk.model.PendingCashBreakdown;
import com.amazon.rabbit.android.payments.sdk.model.PendingCashLiability;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PendingCashInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState;", "", "<init>", "()V", "Empty", "WithPendingCash", "WithZeroPendingCash", "ErrorForPendingCash", "ErrorForPendingCashBreakdown", "BreakdownLoading", "WithBreakdown", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState$BreakdownLoading;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState$Empty;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState$ErrorForPendingCash;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState$ErrorForPendingCashBreakdown;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState$WithBreakdown;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState$WithPendingCash;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState$WithZeroPendingCash;", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PendingCashViewState {

    /* JADX INFO: compiled from: PendingCashInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState$BreakdownLoading;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BreakdownLoading extends PendingCashViewState {
        public static final BreakdownLoading INSTANCE = new BreakdownLoading();

        private BreakdownLoading() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof BreakdownLoading);
        }

        public int hashCode() {
            return -623172370;
        }

        public String toString() {
            return "BreakdownLoading";
        }
    }

    /* JADX INFO: compiled from: PendingCashInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState$Empty;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Empty extends PendingCashViewState {
        public static final Empty INSTANCE = new Empty();

        private Empty() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Empty);
        }

        public int hashCode() {
            return 1283254810;
        }

        public String toString() {
            return "Empty";
        }
    }

    /* JADX INFO: compiled from: PendingCashInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState$ErrorForPendingCash;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ErrorForPendingCash extends PendingCashViewState {
        public static final ErrorForPendingCash INSTANCE = new ErrorForPendingCash();

        private ErrorForPendingCash() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ErrorForPendingCash);
        }

        public int hashCode() {
            return 1317417750;
        }

        public String toString() {
            return "ErrorForPendingCash";
        }
    }

    /* JADX INFO: compiled from: PendingCashInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState$ErrorForPendingCashBreakdown;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ErrorForPendingCashBreakdown extends PendingCashViewState {
        public static final ErrorForPendingCashBreakdown INSTANCE = new ErrorForPendingCashBreakdown();

        private ErrorForPendingCashBreakdown() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ErrorForPendingCashBreakdown);
        }

        public int hashCode() {
            return 1315695531;
        }

        public String toString() {
            return "ErrorForPendingCashBreakdown";
        }
    }

    /* JADX INFO: compiled from: PendingCashInteractor.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState$WithBreakdown;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState;", "liability", "Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashLiability;", "breakdownList", "", "Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashBreakdown;", "trailingBalance", "Lcom/amazon/rabbit/android/data/currency/Money;", "<init>", "(Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashLiability;Ljava/util/List;Lcom/amazon/rabbit/android/data/currency/Money;)V", "getLiability", "()Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashLiability;", "getBreakdownList", "()Ljava/util/List;", "getTrailingBalance", "()Lcom/amazon/rabbit/android/data/currency/Money;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class WithBreakdown extends PendingCashViewState {
        private final List<PendingCashBreakdown> breakdownList;
        private final PendingCashLiability liability;
        private final Money trailingBalance;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WithBreakdown(PendingCashLiability liability, List<PendingCashBreakdown> breakdownList, Money trailingBalance) {
            super(null);
            Intrinsics.checkNotNullParameter(liability, "liability");
            Intrinsics.checkNotNullParameter(breakdownList, "breakdownList");
            Intrinsics.checkNotNullParameter(trailingBalance, "trailingBalance");
            this.liability = liability;
            this.breakdownList = breakdownList;
            this.trailingBalance = trailingBalance;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ WithBreakdown copy$default(WithBreakdown withBreakdown, PendingCashLiability pendingCashLiability, List list, Money money, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                pendingCashLiability = withBreakdown.liability;
            }
            if ((i2 & 2) != 0) {
                list = withBreakdown.breakdownList;
            }
            if ((i2 & 4) != 0) {
                money = withBreakdown.trailingBalance;
            }
            return withBreakdown.copy(pendingCashLiability, list, money);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PendingCashLiability getLiability() {
            return this.liability;
        }

        public final List<PendingCashBreakdown> component2() {
            return this.breakdownList;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Money getTrailingBalance() {
            return this.trailingBalance;
        }

        public final WithBreakdown copy(PendingCashLiability liability, List<PendingCashBreakdown> breakdownList, Money trailingBalance) {
            Intrinsics.checkNotNullParameter(liability, "liability");
            Intrinsics.checkNotNullParameter(breakdownList, "breakdownList");
            Intrinsics.checkNotNullParameter(trailingBalance, "trailingBalance");
            return new WithBreakdown(liability, breakdownList, trailingBalance);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WithBreakdown)) {
                return false;
            }
            WithBreakdown withBreakdown = (WithBreakdown) other;
            return Intrinsics.areEqual(this.liability, withBreakdown.liability) && Intrinsics.areEqual(this.breakdownList, withBreakdown.breakdownList) && Intrinsics.areEqual(this.trailingBalance, withBreakdown.trailingBalance);
        }

        public final List<PendingCashBreakdown> getBreakdownList() {
            return this.breakdownList;
        }

        public final PendingCashLiability getLiability() {
            return this.liability;
        }

        public final Money getTrailingBalance() {
            return this.trailingBalance;
        }

        public int hashCode() {
            return this.trailingBalance.hashCode() + B$$ExternalSyntheticOutline0.m(this.liability.hashCode() * 31, 31, this.breakdownList);
        }

        public String toString() {
            return "WithBreakdown(liability=" + this.liability + ", breakdownList=" + this.breakdownList + ", trailingBalance=" + this.trailingBalance + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PendingCashInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState$WithPendingCash;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState;", "liability", "Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashLiability;", "showBreakdownSection", "", "<init>", "(Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashLiability;Z)V", "getLiability", "()Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashLiability;", "getShowBreakdownSection", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class WithPendingCash extends PendingCashViewState {
        private final PendingCashLiability liability;
        private final boolean showBreakdownSection;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WithPendingCash(PendingCashLiability liability, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(liability, "liability");
            this.liability = liability;
            this.showBreakdownSection = z2;
        }

        public static /* synthetic */ WithPendingCash copy$default(WithPendingCash withPendingCash, PendingCashLiability pendingCashLiability, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                pendingCashLiability = withPendingCash.liability;
            }
            if ((i2 & 2) != 0) {
                z2 = withPendingCash.showBreakdownSection;
            }
            return withPendingCash.copy(pendingCashLiability, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PendingCashLiability getLiability() {
            return this.liability;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getShowBreakdownSection() {
            return this.showBreakdownSection;
        }

        public final WithPendingCash copy(PendingCashLiability liability, boolean showBreakdownSection) {
            Intrinsics.checkNotNullParameter(liability, "liability");
            return new WithPendingCash(liability, showBreakdownSection);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WithPendingCash)) {
                return false;
            }
            WithPendingCash withPendingCash = (WithPendingCash) other;
            return Intrinsics.areEqual(this.liability, withPendingCash.liability) && this.showBreakdownSection == withPendingCash.showBreakdownSection;
        }

        public final PendingCashLiability getLiability() {
            return this.liability;
        }

        public final boolean getShowBreakdownSection() {
            return this.showBreakdownSection;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showBreakdownSection) + (this.liability.hashCode() * 31);
        }

        public String toString() {
            return "WithPendingCash(liability=" + this.liability + ", showBreakdownSection=" + this.showBreakdownSection + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PendingCashInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState$WithZeroPendingCash;", "Lcom/amazon/rabbit/android/payments/sdk/presentation/pendingcash/PendingCashViewState;", "liability", "Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashLiability;", "<init>", "(Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashLiability;)V", "getLiability", "()Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashLiability;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class WithZeroPendingCash extends PendingCashViewState {
        private final PendingCashLiability liability;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WithZeroPendingCash(PendingCashLiability liability) {
            super(null);
            Intrinsics.checkNotNullParameter(liability, "liability");
            this.liability = liability;
        }

        public static /* synthetic */ WithZeroPendingCash copy$default(WithZeroPendingCash withZeroPendingCash, PendingCashLiability pendingCashLiability, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                pendingCashLiability = withZeroPendingCash.liability;
            }
            return withZeroPendingCash.copy(pendingCashLiability);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PendingCashLiability getLiability() {
            return this.liability;
        }

        public final WithZeroPendingCash copy(PendingCashLiability liability) {
            Intrinsics.checkNotNullParameter(liability, "liability");
            return new WithZeroPendingCash(liability);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WithZeroPendingCash) && Intrinsics.areEqual(this.liability, ((WithZeroPendingCash) other).liability);
        }

        public final PendingCashLiability getLiability() {
            return this.liability;
        }

        public int hashCode() {
            return this.liability.hashCode();
        }

        public String toString() {
            return "WithZeroPendingCash(liability=" + this.liability + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private PendingCashViewState() {
    }

    public /* synthetic */ PendingCashViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
