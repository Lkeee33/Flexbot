package com.amazon.rabbit.lmp.earnings.presentation.common.model.viewholder;

import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.ProviderEarningsBillerInternal;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.ProviderEarningsInternal;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.YearMonth;

/* JADX INFO: compiled from: EarningsListViewHolderData.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsListViewHolderData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsViewHolderData;", "viewHolderType", "", "<init>", "(I)V", "Type", "CurrentBalanceData", "EarningsMonthData", "EarningsRowData", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsListViewHolderData$CurrentBalanceData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsListViewHolderData$EarningsMonthData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsListViewHolderData$EarningsRowData;", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EarningsListViewHolderData extends EarningsViewHolderData {

    /* JADX INFO: compiled from: EarningsListViewHolderData.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsListViewHolderData$CurrentBalanceData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsListViewHolderData;", "currentBalance", "Lcom/amazon/rabbit/android/data/currency/Money;", "latestProviderEarnings", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "earningsBiller", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "<init>", "(Lcom/amazon/rabbit/android/data/currency/Money;Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;)V", "getCurrentBalance", "()Lcom/amazon/rabbit/android/data/currency/Money;", "getLatestProviderEarnings", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "getEarningsBiller", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CurrentBalanceData extends EarningsListViewHolderData {
        private final Money currentBalance;
        private final ProviderEarningsBillerInternal earningsBiller;
        private final ProviderEarningsInternal latestProviderEarnings;

        public CurrentBalanceData(Money money, ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal providerEarningsBillerInternal) {
            super(Type.EARNINGS_CURRENT_BALANCE_VIEW.ordinal(), null);
            this.currentBalance = money;
            this.latestProviderEarnings = providerEarningsInternal;
            this.earningsBiller = providerEarningsBillerInternal;
        }

        public static /* synthetic */ CurrentBalanceData copy$default(CurrentBalanceData currentBalanceData, Money money, ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal providerEarningsBillerInternal, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                money = currentBalanceData.currentBalance;
            }
            if ((i2 & 2) != 0) {
                providerEarningsInternal = currentBalanceData.latestProviderEarnings;
            }
            if ((i2 & 4) != 0) {
                providerEarningsBillerInternal = currentBalanceData.earningsBiller;
            }
            return currentBalanceData.copy(money, providerEarningsInternal, providerEarningsBillerInternal);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Money getCurrentBalance() {
            return this.currentBalance;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ProviderEarningsInternal getLatestProviderEarnings() {
            return this.latestProviderEarnings;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ProviderEarningsBillerInternal getEarningsBiller() {
            return this.earningsBiller;
        }

        public final CurrentBalanceData copy(Money currentBalance, ProviderEarningsInternal latestProviderEarnings, ProviderEarningsBillerInternal earningsBiller) {
            return new CurrentBalanceData(currentBalance, latestProviderEarnings, earningsBiller);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CurrentBalanceData)) {
                return false;
            }
            CurrentBalanceData currentBalanceData = (CurrentBalanceData) other;
            return Intrinsics.areEqual(this.currentBalance, currentBalanceData.currentBalance) && Intrinsics.areEqual(this.latestProviderEarnings, currentBalanceData.latestProviderEarnings) && Intrinsics.areEqual(this.earningsBiller, currentBalanceData.earningsBiller);
        }

        public final Money getCurrentBalance() {
            return this.currentBalance;
        }

        public final ProviderEarningsBillerInternal getEarningsBiller() {
            return this.earningsBiller;
        }

        public final ProviderEarningsInternal getLatestProviderEarnings() {
            return this.latestProviderEarnings;
        }

        public int hashCode() {
            Money money = this.currentBalance;
            int iHashCode = (money == null ? 0 : money.hashCode()) * 31;
            ProviderEarningsInternal providerEarningsInternal = this.latestProviderEarnings;
            int iHashCode2 = (iHashCode + (providerEarningsInternal == null ? 0 : providerEarningsInternal.hashCode())) * 31;
            ProviderEarningsBillerInternal providerEarningsBillerInternal = this.earningsBiller;
            return iHashCode2 + (providerEarningsBillerInternal != null ? providerEarningsBillerInternal.hashCode() : 0);
        }

        public String toString() {
            return "CurrentBalanceData(currentBalance=" + this.currentBalance + ", latestProviderEarnings=" + this.latestProviderEarnings + ", earningsBiller=" + this.earningsBiller + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EarningsListViewHolderData.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsListViewHolderData$EarningsMonthData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsListViewHolderData;", "yearMonth", "Lorg/joda/time/YearMonth;", "<init>", "(Lorg/joda/time/YearMonth;)V", "getYearMonth", "()Lorg/joda/time/YearMonth;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class EarningsMonthData extends EarningsListViewHolderData {
        private final YearMonth yearMonth;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EarningsMonthData(YearMonth yearMonth) {
            super(Type.EARNINGS_MONTH_ROW_VIEW.ordinal(), null);
            Intrinsics.checkNotNullParameter(yearMonth, "yearMonth");
            this.yearMonth = yearMonth;
        }

        public static /* synthetic */ EarningsMonthData copy$default(EarningsMonthData earningsMonthData, YearMonth yearMonth, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                yearMonth = earningsMonthData.yearMonth;
            }
            return earningsMonthData.copy(yearMonth);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final YearMonth getYearMonth() {
            return this.yearMonth;
        }

        public final EarningsMonthData copy(YearMonth yearMonth) {
            Intrinsics.checkNotNullParameter(yearMonth, "yearMonth");
            return new EarningsMonthData(yearMonth);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EarningsMonthData) && Intrinsics.areEqual(this.yearMonth, ((EarningsMonthData) other).yearMonth);
        }

        public final YearMonth getYearMonth() {
            return this.yearMonth;
        }

        public int hashCode() {
            return this.yearMonth.hashCode();
        }

        public String toString() {
            return "EarningsMonthData(yearMonth=" + this.yearMonth + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EarningsListViewHolderData.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsListViewHolderData$EarningsRowData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsListViewHolderData;", "providerEarnings", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "showPaymentStatus", "", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;Z)V", "getProviderEarnings", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "getShowPaymentStatus", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class EarningsRowData extends EarningsListViewHolderData {
        private final ProviderEarningsInternal providerEarnings;
        private final boolean showPaymentStatus;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EarningsRowData(ProviderEarningsInternal providerEarnings, boolean z2) {
            super(Type.EARNINGS_ROW_VIEW.ordinal(), null);
            Intrinsics.checkNotNullParameter(providerEarnings, "providerEarnings");
            this.providerEarnings = providerEarnings;
            this.showPaymentStatus = z2;
        }

        public static /* synthetic */ EarningsRowData copy$default(EarningsRowData earningsRowData, ProviderEarningsInternal providerEarningsInternal, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                providerEarningsInternal = earningsRowData.providerEarnings;
            }
            if ((i2 & 2) != 0) {
                z2 = earningsRowData.showPaymentStatus;
            }
            return earningsRowData.copy(providerEarningsInternal, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProviderEarningsInternal getProviderEarnings() {
            return this.providerEarnings;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getShowPaymentStatus() {
            return this.showPaymentStatus;
        }

        public final EarningsRowData copy(ProviderEarningsInternal providerEarnings, boolean showPaymentStatus) {
            Intrinsics.checkNotNullParameter(providerEarnings, "providerEarnings");
            return new EarningsRowData(providerEarnings, showPaymentStatus);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EarningsRowData)) {
                return false;
            }
            EarningsRowData earningsRowData = (EarningsRowData) other;
            return Intrinsics.areEqual(this.providerEarnings, earningsRowData.providerEarnings) && this.showPaymentStatus == earningsRowData.showPaymentStatus;
        }

        public final ProviderEarningsInternal getProviderEarnings() {
            return this.providerEarnings;
        }

        public final boolean getShowPaymentStatus() {
            return this.showPaymentStatus;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showPaymentStatus) + (this.providerEarnings.hashCode() * 31);
        }

        public String toString() {
            return "EarningsRowData(providerEarnings=" + this.providerEarnings + ", showPaymentStatus=" + this.showPaymentStatus + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EarningsListViewHolderData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsListViewHolderData$Type;", "", "<init>", "(Ljava/lang/String;I)V", "EARNINGS_MONTH_ROW_VIEW", "EARNINGS_ROW_VIEW", "EARNINGS_CURRENT_BALANCE_VIEW", "Companion", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        EARNINGS_MONTH_ROW_VIEW,
        EARNINGS_ROW_VIEW,
        EARNINGS_CURRENT_BALANCE_VIEW;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Type[] allValues = values();

        /* JADX INFO: compiled from: EarningsListViewHolderData.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nR\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsListViewHolderData$Type$Companion;", "", "<init>", "()V", "allValues", "", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsListViewHolderData$Type;", "[Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsListViewHolderData$Type;", "fromViewTypeInt", "viewType", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Type fromViewTypeInt(int viewType) {
                return Type.allValues[viewType];
            }
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    private EarningsListViewHolderData(int i2) {
        super(i2);
    }

    public /* synthetic */ EarningsListViewHolderData(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
