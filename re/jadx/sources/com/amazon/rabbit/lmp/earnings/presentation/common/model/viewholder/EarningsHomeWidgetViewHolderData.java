package com.amazon.rabbit.lmp.earnings.presentation.common.model.viewholder;

import androidx.annotation.StringRes;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lmp.earnings.data.constants.EarningsConstants;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.BannersDataInternal;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.BillerPaymentPreferenceInternal;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.ProviderEarningsBillerInternal;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.ProviderEarningsInternal;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.YearMonth;

/* JADX INFO: compiled from: EarningsListViewHolderData.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsViewHolderData;", "enumType", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData$Type;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData$Type;)V", "Type", "CurrentBalanceData", "InstantPayBannerData", "EarningsMonthData", "EarningsRowData", "EarningsStatusData", "NotificationBannerData", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData$CurrentBalanceData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData$EarningsMonthData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData$EarningsRowData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData$EarningsStatusData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData$InstantPayBannerData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData$NotificationBannerData;", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EarningsHomeWidgetViewHolderData extends EarningsViewHolderData {

    /* JADX INFO: compiled from: EarningsListViewHolderData.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData$CurrentBalanceData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData;", "currentBalance", "Lcom/amazon/rabbit/android/data/currency/Money;", "latestProviderEarnings", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "earningsBiller", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "isCashoutDisabled", "", "<init>", "(Lcom/amazon/rabbit/android/data/currency/Money;Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;Z)V", "getCurrentBalance", "()Lcom/amazon/rabbit/android/data/currency/Money;", "getLatestProviderEarnings", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "getEarningsBiller", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CurrentBalanceData extends EarningsHomeWidgetViewHolderData {
        private final Money currentBalance;
        private final ProviderEarningsBillerInternal earningsBiller;
        private final boolean isCashoutDisabled;
        private final ProviderEarningsInternal latestProviderEarnings;

        public CurrentBalanceData(Money money, ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal providerEarningsBillerInternal, boolean z2) {
            super(Type.EARNINGS_CURRENT_BALANCE_VIEW, null);
            this.currentBalance = money;
            this.latestProviderEarnings = providerEarningsInternal;
            this.earningsBiller = providerEarningsBillerInternal;
            this.isCashoutDisabled = z2;
        }

        public static /* synthetic */ CurrentBalanceData copy$default(CurrentBalanceData currentBalanceData, Money money, ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal providerEarningsBillerInternal, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                money = currentBalanceData.currentBalance;
            }
            if ((i2 & 2) != 0) {
                providerEarningsInternal = currentBalanceData.latestProviderEarnings;
            }
            if ((i2 & 4) != 0) {
                providerEarningsBillerInternal = currentBalanceData.earningsBiller;
            }
            if ((i2 & 8) != 0) {
                z2 = currentBalanceData.isCashoutDisabled;
            }
            return currentBalanceData.copy(money, providerEarningsInternal, providerEarningsBillerInternal, z2);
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

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsCashoutDisabled() {
            return this.isCashoutDisabled;
        }

        public final CurrentBalanceData copy(Money currentBalance, ProviderEarningsInternal latestProviderEarnings, ProviderEarningsBillerInternal earningsBiller, boolean isCashoutDisabled) {
            return new CurrentBalanceData(currentBalance, latestProviderEarnings, earningsBiller, isCashoutDisabled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CurrentBalanceData)) {
                return false;
            }
            CurrentBalanceData currentBalanceData = (CurrentBalanceData) other;
            return Intrinsics.areEqual(this.currentBalance, currentBalanceData.currentBalance) && Intrinsics.areEqual(this.latestProviderEarnings, currentBalanceData.latestProviderEarnings) && Intrinsics.areEqual(this.earningsBiller, currentBalanceData.earningsBiller) && this.isCashoutDisabled == currentBalanceData.isCashoutDisabled;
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
            return Boolean.hashCode(this.isCashoutDisabled) + ((iHashCode2 + (providerEarningsBillerInternal != null ? providerEarningsBillerInternal.hashCode() : 0)) * 31);
        }

        public final boolean isCashoutDisabled() {
            return this.isCashoutDisabled;
        }

        public String toString() {
            return "CurrentBalanceData(currentBalance=" + this.currentBalance + ", latestProviderEarnings=" + this.latestProviderEarnings + ", earningsBiller=" + this.earningsBiller + ", isCashoutDisabled=" + this.isCashoutDisabled + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EarningsListViewHolderData.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData$EarningsMonthData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData;", "yearMonth", "Lorg/joda/time/YearMonth;", "<init>", "(Lorg/joda/time/YearMonth;)V", "getYearMonth", "()Lorg/joda/time/YearMonth;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class EarningsMonthData extends EarningsHomeWidgetViewHolderData {
        private final YearMonth yearMonth;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EarningsMonthData(YearMonth yearMonth) {
            super(Type.EARNINGS_MONTH_ROW_VIEW, null);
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
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData$EarningsRowData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData;", "providerEarnings", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "showPaymentStatus", "", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;Z)V", "getProviderEarnings", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "getShowPaymentStatus", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class EarningsRowData extends EarningsHomeWidgetViewHolderData {
        private final ProviderEarningsInternal providerEarnings;
        private final boolean showPaymentStatus;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EarningsRowData(ProviderEarningsInternal providerEarnings, boolean z2) {
            super(Type.EARNINGS_ROW_VIEW, null);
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
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData$EarningsStatusData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData;", "statusStringId", "", "statusInfoStringId", "<init>", "(ILjava/lang/Integer;)V", "getStatusStringId", "()I", "getStatusInfoStringId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(ILjava/lang/Integer;)Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData$EarningsStatusData;", "equals", "", "other", "", "hashCode", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class EarningsStatusData extends EarningsHomeWidgetViewHolderData {
        private final Integer statusInfoStringId;
        private final int statusStringId;

        public EarningsStatusData(@StringRes int i2, @StringRes Integer num) {
            super(Type.EARNINGS_STATUS_VIEW, null);
            this.statusStringId = i2;
            this.statusInfoStringId = num;
        }

        public /* synthetic */ EarningsStatusData(int i2, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2, (i3 & 2) != 0 ? null : num);
        }

        public static /* synthetic */ EarningsStatusData copy$default(EarningsStatusData earningsStatusData, int i2, Integer num, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = earningsStatusData.statusStringId;
            }
            if ((i3 & 2) != 0) {
                num = earningsStatusData.statusInfoStringId;
            }
            return earningsStatusData.copy(i2, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStatusStringId() {
            return this.statusStringId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getStatusInfoStringId() {
            return this.statusInfoStringId;
        }

        public final EarningsStatusData copy(@StringRes int statusStringId, @StringRes Integer statusInfoStringId) {
            return new EarningsStatusData(statusStringId, statusInfoStringId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EarningsStatusData)) {
                return false;
            }
            EarningsStatusData earningsStatusData = (EarningsStatusData) other;
            return this.statusStringId == earningsStatusData.statusStringId && Intrinsics.areEqual(this.statusInfoStringId, earningsStatusData.statusInfoStringId);
        }

        public final Integer getStatusInfoStringId() {
            return this.statusInfoStringId;
        }

        public final int getStatusStringId() {
            return this.statusStringId;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.statusStringId) * 31;
            Integer num = this.statusInfoStringId;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        public String toString() {
            return "EarningsStatusData(statusStringId=" + this.statusStringId + ", statusInfoStringId=" + this.statusInfoStringId + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EarningsListViewHolderData.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData$InstantPayBannerData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData;", "earningsBiller", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "earningsPaymentPreference", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/BillerPaymentPreferenceInternal;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/BillerPaymentPreferenceInternal;)V", "getEarningsBiller", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "getEarningsPaymentPreference", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/BillerPaymentPreferenceInternal;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InstantPayBannerData extends EarningsHomeWidgetViewHolderData {
        private final ProviderEarningsBillerInternal earningsBiller;
        private final BillerPaymentPreferenceInternal earningsPaymentPreference;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InstantPayBannerData(ProviderEarningsBillerInternal providerEarningsBillerInternal, BillerPaymentPreferenceInternal earningsPaymentPreference) {
            super(Type.INSTANT_PAY_BANNER_VIEW, null);
            Intrinsics.checkNotNullParameter(earningsPaymentPreference, "earningsPaymentPreference");
            this.earningsBiller = providerEarningsBillerInternal;
            this.earningsPaymentPreference = earningsPaymentPreference;
        }

        public static /* synthetic */ InstantPayBannerData copy$default(InstantPayBannerData instantPayBannerData, ProviderEarningsBillerInternal providerEarningsBillerInternal, BillerPaymentPreferenceInternal billerPaymentPreferenceInternal, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                providerEarningsBillerInternal = instantPayBannerData.earningsBiller;
            }
            if ((i2 & 2) != 0) {
                billerPaymentPreferenceInternal = instantPayBannerData.earningsPaymentPreference;
            }
            return instantPayBannerData.copy(providerEarningsBillerInternal, billerPaymentPreferenceInternal);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProviderEarningsBillerInternal getEarningsBiller() {
            return this.earningsBiller;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final BillerPaymentPreferenceInternal getEarningsPaymentPreference() {
            return this.earningsPaymentPreference;
        }

        public final InstantPayBannerData copy(ProviderEarningsBillerInternal earningsBiller, BillerPaymentPreferenceInternal earningsPaymentPreference) {
            Intrinsics.checkNotNullParameter(earningsPaymentPreference, "earningsPaymentPreference");
            return new InstantPayBannerData(earningsBiller, earningsPaymentPreference);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InstantPayBannerData)) {
                return false;
            }
            InstantPayBannerData instantPayBannerData = (InstantPayBannerData) other;
            return Intrinsics.areEqual(this.earningsBiller, instantPayBannerData.earningsBiller) && Intrinsics.areEqual(this.earningsPaymentPreference, instantPayBannerData.earningsPaymentPreference);
        }

        public final ProviderEarningsBillerInternal getEarningsBiller() {
            return this.earningsBiller;
        }

        public final BillerPaymentPreferenceInternal getEarningsPaymentPreference() {
            return this.earningsPaymentPreference;
        }

        public int hashCode() {
            ProviderEarningsBillerInternal providerEarningsBillerInternal = this.earningsBiller;
            return this.earningsPaymentPreference.hashCode() + ((providerEarningsBillerInternal == null ? 0 : providerEarningsBillerInternal.hashCode()) * 31);
        }

        public String toString() {
            return "InstantPayBannerData(earningsBiller=" + this.earningsBiller + ", earningsPaymentPreference=" + this.earningsPaymentPreference + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EarningsListViewHolderData.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData$NotificationBannerData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData;", "bannersList", "", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/BannersDataInternal;", MetricsConfigurationConstants.SIZE_KEY, "", "<init>", "(Ljava/util/List;I)V", "getBannersList", "()Ljava/util/List;", "getSize", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NotificationBannerData extends EarningsHomeWidgetViewHolderData {
        private final List<BannersDataInternal> bannersList;
        private final int size;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotificationBannerData(List<BannersDataInternal> bannersList, int i2) {
            super(Type.NOTIFICATION_BANNER_VIEW, null);
            Intrinsics.checkNotNullParameter(bannersList, "bannersList");
            this.bannersList = bannersList;
            this.size = i2;
        }

        public /* synthetic */ NotificationBannerData(List list, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i3 & 2) != 0 ? 0 : i2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NotificationBannerData copy$default(NotificationBannerData notificationBannerData, List list, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                list = notificationBannerData.bannersList;
            }
            if ((i3 & 2) != 0) {
                i2 = notificationBannerData.size;
            }
            return notificationBannerData.copy(list, i2);
        }

        public final List<BannersDataInternal> component1() {
            return this.bannersList;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSize() {
            return this.size;
        }

        public final NotificationBannerData copy(List<BannersDataInternal> bannersList, int size) {
            Intrinsics.checkNotNullParameter(bannersList, "bannersList");
            return new NotificationBannerData(bannersList, size);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotificationBannerData)) {
                return false;
            }
            NotificationBannerData notificationBannerData = (NotificationBannerData) other;
            return Intrinsics.areEqual(this.bannersList, notificationBannerData.bannersList) && this.size == notificationBannerData.size;
        }

        public final List<BannersDataInternal> getBannersList() {
            return this.bannersList;
        }

        public final int getSize() {
            return this.size;
        }

        public int hashCode() {
            return Integer.hashCode(this.size) + (this.bannersList.hashCode() * 31);
        }

        public String toString() {
            return "NotificationBannerData(bannersList=" + this.bannersList + ", size=" + this.size + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EarningsListViewHolderData.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData$Type;", "", "widgetName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWidgetName", "()Ljava/lang/String;", "EARNINGS_MONTH_ROW_VIEW", "EARNINGS_ROW_VIEW", "EARNINGS_STATUS_VIEW", "EARNINGS_CURRENT_BALANCE_VIEW", "EARNINGS_ACTIVITY_VIEW", "INSTANT_PAY_BANNER_VIEW", "NOTIFICATION_BANNER_VIEW", "Companion", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        EARNINGS_MONTH_ROW_VIEW("EarningsMonthRowViewWidget"),
        EARNINGS_ROW_VIEW("EarningsRowViewWidget"),
        EARNINGS_STATUS_VIEW("EarningsStatusViewWidget"),
        EARNINGS_CURRENT_BALANCE_VIEW("CurrentBalanceWidget"),
        EARNINGS_ACTIVITY_VIEW("EarningsActivityViewWidget"),
        INSTANT_PAY_BANNER_VIEW("InstantPayBanner"),
        NOTIFICATION_BANNER_VIEW(EarningsConstants.NOTIFICATION_BANNERS_WIDGET);

        private final String widgetName;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Type[] allValues = values();

        /* JADX INFO: compiled from: EarningsListViewHolderData.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nR\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData$Type$Companion;", "", "<init>", "()V", "allValues", "", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData$Type;", "[Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData$Type;", "fromViewTypeInt", "viewType", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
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

        Type(String str) {
            this.widgetName = str;
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public final String getWidgetName() {
            return this.widgetName;
        }
    }

    private EarningsHomeWidgetViewHolderData(Type type) {
        super(type.ordinal());
    }

    public /* synthetic */ EarningsHomeWidgetViewHolderData(Type type, DefaultConstructorMarker defaultConstructorMarker) {
        this(type);
    }
}
