package com.amazon.rabbit.lmp.earnings.presentation.common.model.viewholder;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.ItemizedEarningsDetailInternal;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.ProviderEarningsBillerInternal;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.ProviderEarningsInternal;
import com.amazon.rabbit.lmp.earnings.utils.DataHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WidgetFeedViewHolderData.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\r\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\f\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsViewHolderData;", "enumType", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$Type;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$Type;)V", "Type", "AggregatedWidgetData", "EarningsDetailWidgetData", "DepositDetailWidgetData", "BlockDetailWidgetData", "PaymentHistoryWidgetData", "ReportProblemWidgetData", "IncludedInPaymentWidgetData", "RouteDetailWidgetData", "QCOfferSummaryWidgetData", "QCEarningsDetailWidgetData", "QCAggregatedWidgetData", "QCBlockDetailWidgetData", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$AggregatedWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$BlockDetailWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$DepositDetailWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$EarningsDetailWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$IncludedInPaymentWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$PaymentHistoryWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$QCAggregatedWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$QCBlockDetailWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$QCEarningsDetailWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$QCOfferSummaryWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$ReportProblemWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$RouteDetailWidgetData;", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WidgetFeedViewHolderData extends EarningsViewHolderData {

    /* JADX INFO: compiled from: WidgetFeedViewHolderData.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$AggregatedWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData;", "providerEarningsInternal", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;)V", "getProviderEarningsInternal", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AggregatedWidgetData extends WidgetFeedViewHolderData {
        private final ProviderEarningsInternal providerEarningsInternal;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AggregatedWidgetData(ProviderEarningsInternal providerEarningsInternal) {
            super(Type.AGGREGATED_DETAIL_WIDGET, null);
            Intrinsics.checkNotNullParameter(providerEarningsInternal, "providerEarningsInternal");
            this.providerEarningsInternal = providerEarningsInternal;
        }

        public static /* synthetic */ AggregatedWidgetData copy$default(AggregatedWidgetData aggregatedWidgetData, ProviderEarningsInternal providerEarningsInternal, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                providerEarningsInternal = aggregatedWidgetData.providerEarningsInternal;
            }
            return aggregatedWidgetData.copy(providerEarningsInternal);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProviderEarningsInternal getProviderEarningsInternal() {
            return this.providerEarningsInternal;
        }

        public final AggregatedWidgetData copy(ProviderEarningsInternal providerEarningsInternal) {
            Intrinsics.checkNotNullParameter(providerEarningsInternal, "providerEarningsInternal");
            return new AggregatedWidgetData(providerEarningsInternal);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AggregatedWidgetData) && Intrinsics.areEqual(this.providerEarningsInternal, ((AggregatedWidgetData) other).providerEarningsInternal);
        }

        public final ProviderEarningsInternal getProviderEarningsInternal() {
            return this.providerEarningsInternal;
        }

        public int hashCode() {
            return this.providerEarningsInternal.hashCode();
        }

        public String toString() {
            return "AggregatedWidgetData(providerEarningsInternal=" + this.providerEarningsInternal + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WidgetFeedViewHolderData.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$BlockDetailWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData;", "providerEarningsInternal", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;)V", "getProviderEarningsInternal", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BlockDetailWidgetData extends WidgetFeedViewHolderData {
        private final ProviderEarningsInternal providerEarningsInternal;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BlockDetailWidgetData(ProviderEarningsInternal providerEarningsInternal) {
            super(Type.BLOCK_DETAIL_WIDGET, null);
            Intrinsics.checkNotNullParameter(providerEarningsInternal, "providerEarningsInternal");
            this.providerEarningsInternal = providerEarningsInternal;
        }

        public static /* synthetic */ BlockDetailWidgetData copy$default(BlockDetailWidgetData blockDetailWidgetData, ProviderEarningsInternal providerEarningsInternal, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                providerEarningsInternal = blockDetailWidgetData.providerEarningsInternal;
            }
            return blockDetailWidgetData.copy(providerEarningsInternal);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProviderEarningsInternal getProviderEarningsInternal() {
            return this.providerEarningsInternal;
        }

        public final BlockDetailWidgetData copy(ProviderEarningsInternal providerEarningsInternal) {
            Intrinsics.checkNotNullParameter(providerEarningsInternal, "providerEarningsInternal");
            return new BlockDetailWidgetData(providerEarningsInternal);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BlockDetailWidgetData) && Intrinsics.areEqual(this.providerEarningsInternal, ((BlockDetailWidgetData) other).providerEarningsInternal);
        }

        public final ProviderEarningsInternal getProviderEarningsInternal() {
            return this.providerEarningsInternal;
        }

        public int hashCode() {
            return this.providerEarningsInternal.hashCode();
        }

        public String toString() {
            return "BlockDetailWidgetData(providerEarningsInternal=" + this.providerEarningsInternal + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WidgetFeedViewHolderData.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$DepositDetailWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData;", "providerEarningsInternal", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "earningsBiller", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;)V", "getProviderEarningsInternal", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "getEarningsBiller", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DepositDetailWidgetData extends WidgetFeedViewHolderData {
        private final ProviderEarningsBillerInternal earningsBiller;
        private final ProviderEarningsInternal providerEarningsInternal;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DepositDetailWidgetData(ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal earningsBiller) {
            super(Type.DEPOSIT_DETAIL_WIDGET, null);
            Intrinsics.checkNotNullParameter(providerEarningsInternal, "providerEarningsInternal");
            Intrinsics.checkNotNullParameter(earningsBiller, "earningsBiller");
            this.providerEarningsInternal = providerEarningsInternal;
            this.earningsBiller = earningsBiller;
        }

        public static /* synthetic */ DepositDetailWidgetData copy$default(DepositDetailWidgetData depositDetailWidgetData, ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal providerEarningsBillerInternal, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                providerEarningsInternal = depositDetailWidgetData.providerEarningsInternal;
            }
            if ((i2 & 2) != 0) {
                providerEarningsBillerInternal = depositDetailWidgetData.earningsBiller;
            }
            return depositDetailWidgetData.copy(providerEarningsInternal, providerEarningsBillerInternal);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProviderEarningsInternal getProviderEarningsInternal() {
            return this.providerEarningsInternal;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ProviderEarningsBillerInternal getEarningsBiller() {
            return this.earningsBiller;
        }

        public final DepositDetailWidgetData copy(ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal earningsBiller) {
            Intrinsics.checkNotNullParameter(providerEarningsInternal, "providerEarningsInternal");
            Intrinsics.checkNotNullParameter(earningsBiller, "earningsBiller");
            return new DepositDetailWidgetData(providerEarningsInternal, earningsBiller);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DepositDetailWidgetData)) {
                return false;
            }
            DepositDetailWidgetData depositDetailWidgetData = (DepositDetailWidgetData) other;
            return Intrinsics.areEqual(this.providerEarningsInternal, depositDetailWidgetData.providerEarningsInternal) && Intrinsics.areEqual(this.earningsBiller, depositDetailWidgetData.earningsBiller);
        }

        public final ProviderEarningsBillerInternal getEarningsBiller() {
            return this.earningsBiller;
        }

        public final ProviderEarningsInternal getProviderEarningsInternal() {
            return this.providerEarningsInternal;
        }

        public int hashCode() {
            return this.earningsBiller.hashCode() + (this.providerEarningsInternal.hashCode() * 31);
        }

        public String toString() {
            return "DepositDetailWidgetData(providerEarningsInternal=" + this.providerEarningsInternal + ", earningsBiller=" + this.earningsBiller + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WidgetFeedViewHolderData.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$EarningsDetailWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData;", "providerEarningsInternal", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "earningsBiller", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;)V", "getProviderEarningsInternal", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "getEarningsBiller", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class EarningsDetailWidgetData extends WidgetFeedViewHolderData {
        private final ProviderEarningsBillerInternal earningsBiller;
        private final ProviderEarningsInternal providerEarningsInternal;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EarningsDetailWidgetData(ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal providerEarningsBillerInternal) {
            super(Type.EARNINGS_DETAIL_WIDGET, null);
            Intrinsics.checkNotNullParameter(providerEarningsInternal, "providerEarningsInternal");
            this.providerEarningsInternal = providerEarningsInternal;
            this.earningsBiller = providerEarningsBillerInternal;
        }

        public /* synthetic */ EarningsDetailWidgetData(ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal providerEarningsBillerInternal, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(providerEarningsInternal, (i2 & 2) != 0 ? null : providerEarningsBillerInternal);
        }

        public static /* synthetic */ EarningsDetailWidgetData copy$default(EarningsDetailWidgetData earningsDetailWidgetData, ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal providerEarningsBillerInternal, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                providerEarningsInternal = earningsDetailWidgetData.providerEarningsInternal;
            }
            if ((i2 & 2) != 0) {
                providerEarningsBillerInternal = earningsDetailWidgetData.earningsBiller;
            }
            return earningsDetailWidgetData.copy(providerEarningsInternal, providerEarningsBillerInternal);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProviderEarningsInternal getProviderEarningsInternal() {
            return this.providerEarningsInternal;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ProviderEarningsBillerInternal getEarningsBiller() {
            return this.earningsBiller;
        }

        public final EarningsDetailWidgetData copy(ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal earningsBiller) {
            Intrinsics.checkNotNullParameter(providerEarningsInternal, "providerEarningsInternal");
            return new EarningsDetailWidgetData(providerEarningsInternal, earningsBiller);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EarningsDetailWidgetData)) {
                return false;
            }
            EarningsDetailWidgetData earningsDetailWidgetData = (EarningsDetailWidgetData) other;
            return Intrinsics.areEqual(this.providerEarningsInternal, earningsDetailWidgetData.providerEarningsInternal) && Intrinsics.areEqual(this.earningsBiller, earningsDetailWidgetData.earningsBiller);
        }

        public final ProviderEarningsBillerInternal getEarningsBiller() {
            return this.earningsBiller;
        }

        public final ProviderEarningsInternal getProviderEarningsInternal() {
            return this.providerEarningsInternal;
        }

        public int hashCode() {
            int iHashCode = this.providerEarningsInternal.hashCode() * 31;
            ProviderEarningsBillerInternal providerEarningsBillerInternal = this.earningsBiller;
            return iHashCode + (providerEarningsBillerInternal == null ? 0 : providerEarningsBillerInternal.hashCode());
        }

        public String toString() {
            return "EarningsDetailWidgetData(providerEarningsInternal=" + this.providerEarningsInternal + ", earningsBiller=" + this.earningsBiller + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WidgetFeedViewHolderData.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$IncludedInPaymentWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData;", "providerEarningsInternal", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "itemizedEarningsDetail", "Lcom/amazon/rabbit/lmp/earnings/utils/DataHolder;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ItemizedEarningsDetailInternal;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;Lcom/amazon/rabbit/lmp/earnings/utils/DataHolder;)V", "getProviderEarningsInternal", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "getItemizedEarningsDetail", "()Lcom/amazon/rabbit/lmp/earnings/utils/DataHolder;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class IncludedInPaymentWidgetData extends WidgetFeedViewHolderData {
        private final DataHolder<ItemizedEarningsDetailInternal> itemizedEarningsDetail;
        private final ProviderEarningsInternal providerEarningsInternal;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IncludedInPaymentWidgetData(ProviderEarningsInternal providerEarningsInternal, DataHolder<ItemizedEarningsDetailInternal> dataHolder) {
            super(Type.INCLUDED_IN_PAYMENT_WIDGET, null);
            Intrinsics.checkNotNullParameter(providerEarningsInternal, "providerEarningsInternal");
            this.providerEarningsInternal = providerEarningsInternal;
            this.itemizedEarningsDetail = dataHolder;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ IncludedInPaymentWidgetData copy$default(IncludedInPaymentWidgetData includedInPaymentWidgetData, ProviderEarningsInternal providerEarningsInternal, DataHolder dataHolder, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                providerEarningsInternal = includedInPaymentWidgetData.providerEarningsInternal;
            }
            if ((i2 & 2) != 0) {
                dataHolder = includedInPaymentWidgetData.itemizedEarningsDetail;
            }
            return includedInPaymentWidgetData.copy(providerEarningsInternal, dataHolder);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProviderEarningsInternal getProviderEarningsInternal() {
            return this.providerEarningsInternal;
        }

        public final DataHolder<ItemizedEarningsDetailInternal> component2() {
            return this.itemizedEarningsDetail;
        }

        public final IncludedInPaymentWidgetData copy(ProviderEarningsInternal providerEarningsInternal, DataHolder<ItemizedEarningsDetailInternal> itemizedEarningsDetail) {
            Intrinsics.checkNotNullParameter(providerEarningsInternal, "providerEarningsInternal");
            return new IncludedInPaymentWidgetData(providerEarningsInternal, itemizedEarningsDetail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IncludedInPaymentWidgetData)) {
                return false;
            }
            IncludedInPaymentWidgetData includedInPaymentWidgetData = (IncludedInPaymentWidgetData) other;
            return Intrinsics.areEqual(this.providerEarningsInternal, includedInPaymentWidgetData.providerEarningsInternal) && Intrinsics.areEqual(this.itemizedEarningsDetail, includedInPaymentWidgetData.itemizedEarningsDetail);
        }

        public final DataHolder<ItemizedEarningsDetailInternal> getItemizedEarningsDetail() {
            return this.itemizedEarningsDetail;
        }

        public final ProviderEarningsInternal getProviderEarningsInternal() {
            return this.providerEarningsInternal;
        }

        public int hashCode() {
            int iHashCode = this.providerEarningsInternal.hashCode() * 31;
            DataHolder<ItemizedEarningsDetailInternal> dataHolder = this.itemizedEarningsDetail;
            return iHashCode + (dataHolder == null ? 0 : dataHolder.hashCode());
        }

        public String toString() {
            return "IncludedInPaymentWidgetData(providerEarningsInternal=" + this.providerEarningsInternal + ", itemizedEarningsDetail=" + this.itemizedEarningsDetail + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WidgetFeedViewHolderData.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$PaymentHistoryWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData;", "providerEarningsInternal", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;)V", "getProviderEarningsInternal", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PaymentHistoryWidgetData extends WidgetFeedViewHolderData {
        private final ProviderEarningsInternal providerEarningsInternal;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PaymentHistoryWidgetData(ProviderEarningsInternal providerEarningsInternal) {
            super(Type.PAYMENT_HISTORY_WIDGET, null);
            Intrinsics.checkNotNullParameter(providerEarningsInternal, "providerEarningsInternal");
            this.providerEarningsInternal = providerEarningsInternal;
        }

        public static /* synthetic */ PaymentHistoryWidgetData copy$default(PaymentHistoryWidgetData paymentHistoryWidgetData, ProviderEarningsInternal providerEarningsInternal, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                providerEarningsInternal = paymentHistoryWidgetData.providerEarningsInternal;
            }
            return paymentHistoryWidgetData.copy(providerEarningsInternal);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProviderEarningsInternal getProviderEarningsInternal() {
            return this.providerEarningsInternal;
        }

        public final PaymentHistoryWidgetData copy(ProviderEarningsInternal providerEarningsInternal) {
            Intrinsics.checkNotNullParameter(providerEarningsInternal, "providerEarningsInternal");
            return new PaymentHistoryWidgetData(providerEarningsInternal);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PaymentHistoryWidgetData) && Intrinsics.areEqual(this.providerEarningsInternal, ((PaymentHistoryWidgetData) other).providerEarningsInternal);
        }

        public final ProviderEarningsInternal getProviderEarningsInternal() {
            return this.providerEarningsInternal;
        }

        public int hashCode() {
            return this.providerEarningsInternal.hashCode();
        }

        public String toString() {
            return "PaymentHistoryWidgetData(providerEarningsInternal=" + this.providerEarningsInternal + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WidgetFeedViewHolderData.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$QCAggregatedWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData;", "providerEarningsInternal", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;)V", "getProviderEarningsInternal", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class QCAggregatedWidgetData extends WidgetFeedViewHolderData {
        private final ProviderEarningsInternal providerEarningsInternal;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QCAggregatedWidgetData(ProviderEarningsInternal providerEarningsInternal) {
            super(Type.QC_AGGREGATED_DETAIL_WIDGET, null);
            Intrinsics.checkNotNullParameter(providerEarningsInternal, "providerEarningsInternal");
            this.providerEarningsInternal = providerEarningsInternal;
        }

        public static /* synthetic */ QCAggregatedWidgetData copy$default(QCAggregatedWidgetData qCAggregatedWidgetData, ProviderEarningsInternal providerEarningsInternal, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                providerEarningsInternal = qCAggregatedWidgetData.providerEarningsInternal;
            }
            return qCAggregatedWidgetData.copy(providerEarningsInternal);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProviderEarningsInternal getProviderEarningsInternal() {
            return this.providerEarningsInternal;
        }

        public final QCAggregatedWidgetData copy(ProviderEarningsInternal providerEarningsInternal) {
            Intrinsics.checkNotNullParameter(providerEarningsInternal, "providerEarningsInternal");
            return new QCAggregatedWidgetData(providerEarningsInternal);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof QCAggregatedWidgetData) && Intrinsics.areEqual(this.providerEarningsInternal, ((QCAggregatedWidgetData) other).providerEarningsInternal);
        }

        public final ProviderEarningsInternal getProviderEarningsInternal() {
            return this.providerEarningsInternal;
        }

        public int hashCode() {
            return this.providerEarningsInternal.hashCode();
        }

        public String toString() {
            return "QCAggregatedWidgetData(providerEarningsInternal=" + this.providerEarningsInternal + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WidgetFeedViewHolderData.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$QCBlockDetailWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData;", "providerEarningsInternal", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;)V", "getProviderEarningsInternal", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class QCBlockDetailWidgetData extends WidgetFeedViewHolderData {
        private final ProviderEarningsInternal providerEarningsInternal;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QCBlockDetailWidgetData(ProviderEarningsInternal providerEarningsInternal) {
            super(Type.QC_BLOCK_DETAIL_WIDGET, null);
            Intrinsics.checkNotNullParameter(providerEarningsInternal, "providerEarningsInternal");
            this.providerEarningsInternal = providerEarningsInternal;
        }

        public static /* synthetic */ QCBlockDetailWidgetData copy$default(QCBlockDetailWidgetData qCBlockDetailWidgetData, ProviderEarningsInternal providerEarningsInternal, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                providerEarningsInternal = qCBlockDetailWidgetData.providerEarningsInternal;
            }
            return qCBlockDetailWidgetData.copy(providerEarningsInternal);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProviderEarningsInternal getProviderEarningsInternal() {
            return this.providerEarningsInternal;
        }

        public final QCBlockDetailWidgetData copy(ProviderEarningsInternal providerEarningsInternal) {
            Intrinsics.checkNotNullParameter(providerEarningsInternal, "providerEarningsInternal");
            return new QCBlockDetailWidgetData(providerEarningsInternal);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof QCBlockDetailWidgetData) && Intrinsics.areEqual(this.providerEarningsInternal, ((QCBlockDetailWidgetData) other).providerEarningsInternal);
        }

        public final ProviderEarningsInternal getProviderEarningsInternal() {
            return this.providerEarningsInternal;
        }

        public int hashCode() {
            return this.providerEarningsInternal.hashCode();
        }

        public String toString() {
            return "QCBlockDetailWidgetData(providerEarningsInternal=" + this.providerEarningsInternal + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WidgetFeedViewHolderData.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$QCEarningsDetailWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData;", "providerEarningsInternal", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "earningsBiller", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;)V", "getProviderEarningsInternal", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "getEarningsBiller", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class QCEarningsDetailWidgetData extends WidgetFeedViewHolderData {
        private final ProviderEarningsBillerInternal earningsBiller;
        private final ProviderEarningsInternal providerEarningsInternal;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QCEarningsDetailWidgetData(ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal earningsBiller) {
            super(Type.QC_EARNINGS_DETAIL_WIDGET, null);
            Intrinsics.checkNotNullParameter(providerEarningsInternal, "providerEarningsInternal");
            Intrinsics.checkNotNullParameter(earningsBiller, "earningsBiller");
            this.providerEarningsInternal = providerEarningsInternal;
            this.earningsBiller = earningsBiller;
        }

        public static /* synthetic */ QCEarningsDetailWidgetData copy$default(QCEarningsDetailWidgetData qCEarningsDetailWidgetData, ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal providerEarningsBillerInternal, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                providerEarningsInternal = qCEarningsDetailWidgetData.providerEarningsInternal;
            }
            if ((i2 & 2) != 0) {
                providerEarningsBillerInternal = qCEarningsDetailWidgetData.earningsBiller;
            }
            return qCEarningsDetailWidgetData.copy(providerEarningsInternal, providerEarningsBillerInternal);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProviderEarningsInternal getProviderEarningsInternal() {
            return this.providerEarningsInternal;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ProviderEarningsBillerInternal getEarningsBiller() {
            return this.earningsBiller;
        }

        public final QCEarningsDetailWidgetData copy(ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal earningsBiller) {
            Intrinsics.checkNotNullParameter(providerEarningsInternal, "providerEarningsInternal");
            Intrinsics.checkNotNullParameter(earningsBiller, "earningsBiller");
            return new QCEarningsDetailWidgetData(providerEarningsInternal, earningsBiller);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QCEarningsDetailWidgetData)) {
                return false;
            }
            QCEarningsDetailWidgetData qCEarningsDetailWidgetData = (QCEarningsDetailWidgetData) other;
            return Intrinsics.areEqual(this.providerEarningsInternal, qCEarningsDetailWidgetData.providerEarningsInternal) && Intrinsics.areEqual(this.earningsBiller, qCEarningsDetailWidgetData.earningsBiller);
        }

        public final ProviderEarningsBillerInternal getEarningsBiller() {
            return this.earningsBiller;
        }

        public final ProviderEarningsInternal getProviderEarningsInternal() {
            return this.providerEarningsInternal;
        }

        public int hashCode() {
            return this.earningsBiller.hashCode() + (this.providerEarningsInternal.hashCode() * 31);
        }

        public String toString() {
            return "QCEarningsDetailWidgetData(providerEarningsInternal=" + this.providerEarningsInternal + ", earningsBiller=" + this.earningsBiller + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WidgetFeedViewHolderData.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$QCOfferSummaryWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData;", "providerEarningsInternal", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "earningsBiller", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;)V", "getProviderEarningsInternal", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "getEarningsBiller", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class QCOfferSummaryWidgetData extends WidgetFeedViewHolderData {
        private final ProviderEarningsBillerInternal earningsBiller;
        private final ProviderEarningsInternal providerEarningsInternal;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QCOfferSummaryWidgetData(ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal earningsBiller) {
            super(Type.QC_OFFER_SUMMARY_WIDGET, null);
            Intrinsics.checkNotNullParameter(providerEarningsInternal, "providerEarningsInternal");
            Intrinsics.checkNotNullParameter(earningsBiller, "earningsBiller");
            this.providerEarningsInternal = providerEarningsInternal;
            this.earningsBiller = earningsBiller;
        }

        public static /* synthetic */ QCOfferSummaryWidgetData copy$default(QCOfferSummaryWidgetData qCOfferSummaryWidgetData, ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal providerEarningsBillerInternal, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                providerEarningsInternal = qCOfferSummaryWidgetData.providerEarningsInternal;
            }
            if ((i2 & 2) != 0) {
                providerEarningsBillerInternal = qCOfferSummaryWidgetData.earningsBiller;
            }
            return qCOfferSummaryWidgetData.copy(providerEarningsInternal, providerEarningsBillerInternal);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProviderEarningsInternal getProviderEarningsInternal() {
            return this.providerEarningsInternal;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ProviderEarningsBillerInternal getEarningsBiller() {
            return this.earningsBiller;
        }

        public final QCOfferSummaryWidgetData copy(ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal earningsBiller) {
            Intrinsics.checkNotNullParameter(providerEarningsInternal, "providerEarningsInternal");
            Intrinsics.checkNotNullParameter(earningsBiller, "earningsBiller");
            return new QCOfferSummaryWidgetData(providerEarningsInternal, earningsBiller);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QCOfferSummaryWidgetData)) {
                return false;
            }
            QCOfferSummaryWidgetData qCOfferSummaryWidgetData = (QCOfferSummaryWidgetData) other;
            return Intrinsics.areEqual(this.providerEarningsInternal, qCOfferSummaryWidgetData.providerEarningsInternal) && Intrinsics.areEqual(this.earningsBiller, qCOfferSummaryWidgetData.earningsBiller);
        }

        public final ProviderEarningsBillerInternal getEarningsBiller() {
            return this.earningsBiller;
        }

        public final ProviderEarningsInternal getProviderEarningsInternal() {
            return this.providerEarningsInternal;
        }

        public int hashCode() {
            return this.earningsBiller.hashCode() + (this.providerEarningsInternal.hashCode() * 31);
        }

        public String toString() {
            return "QCOfferSummaryWidgetData(providerEarningsInternal=" + this.providerEarningsInternal + ", earningsBiller=" + this.earningsBiller + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WidgetFeedViewHolderData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$ReportProblemWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData;", "<init>", "()V", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReportProblemWidgetData extends WidgetFeedViewHolderData {
        public static final ReportProblemWidgetData INSTANCE = new ReportProblemWidgetData();

        private ReportProblemWidgetData() {
            super(Type.REPORT_PROBLEM_WIDGET, null);
        }
    }

    /* JADX INFO: compiled from: WidgetFeedViewHolderData.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$RouteDetailWidgetData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData;", "routes", "", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "earningsBiller", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;)V", "getRoutes", "()Ljava/util/List;", "getEarningsBiller", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RouteDetailWidgetData extends WidgetFeedViewHolderData {
        private final ProviderEarningsBillerInternal earningsBiller;
        private final List<ProviderEarningsInternal> routes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RouteDetailWidgetData(List<? extends ProviderEarningsInternal> routes, ProviderEarningsBillerInternal earningsBiller) {
            super(Type.ROUTE_DETAIL_WIDGET, null);
            Intrinsics.checkNotNullParameter(routes, "routes");
            Intrinsics.checkNotNullParameter(earningsBiller, "earningsBiller");
            this.routes = routes;
            this.earningsBiller = earningsBiller;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RouteDetailWidgetData copy$default(RouteDetailWidgetData routeDetailWidgetData, List list, ProviderEarningsBillerInternal providerEarningsBillerInternal, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = routeDetailWidgetData.routes;
            }
            if ((i2 & 2) != 0) {
                providerEarningsBillerInternal = routeDetailWidgetData.earningsBiller;
            }
            return routeDetailWidgetData.copy(list, providerEarningsBillerInternal);
        }

        public final List<ProviderEarningsInternal> component1() {
            return this.routes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ProviderEarningsBillerInternal getEarningsBiller() {
            return this.earningsBiller;
        }

        public final RouteDetailWidgetData copy(List<? extends ProviderEarningsInternal> routes, ProviderEarningsBillerInternal earningsBiller) {
            Intrinsics.checkNotNullParameter(routes, "routes");
            Intrinsics.checkNotNullParameter(earningsBiller, "earningsBiller");
            return new RouteDetailWidgetData(routes, earningsBiller);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteDetailWidgetData)) {
                return false;
            }
            RouteDetailWidgetData routeDetailWidgetData = (RouteDetailWidgetData) other;
            return Intrinsics.areEqual(this.routes, routeDetailWidgetData.routes) && Intrinsics.areEqual(this.earningsBiller, routeDetailWidgetData.earningsBiller);
        }

        public final ProviderEarningsBillerInternal getEarningsBiller() {
            return this.earningsBiller;
        }

        public final List<ProviderEarningsInternal> getRoutes() {
            return this.routes;
        }

        public int hashCode() {
            return this.earningsBiller.hashCode() + (this.routes.hashCode() * 31);
        }

        public String toString() {
            return "RouteDetailWidgetData(routes=" + this.routes + ", earningsBiller=" + this.earningsBiller + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WidgetFeedViewHolderData.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$Type;", "", "widgetName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWidgetName", "()Ljava/lang/String;", "AGGREGATED_DETAIL_WIDGET", "QC_BLOCK_DETAIL_WIDGET", "EARNINGS_DETAIL_WIDGET", "QC_OFFER_SUMMARY_WIDGET", "QC_AGGREGATED_DETAIL_WIDGET", "DEPOSIT_DETAIL_WIDGET", "BLOCK_DETAIL_WIDGET", "PAYMENT_HISTORY_WIDGET", "REPORT_PROBLEM_WIDGET", "INCLUDED_IN_PAYMENT_WIDGET", "ROUTE_DETAIL_WIDGET", "QC_EARNINGS_DETAIL_WIDGET", "Companion", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        AGGREGATED_DETAIL_WIDGET("AggregatedDetailWidget"),
        QC_BLOCK_DETAIL_WIDGET("QCBlockDetailWidget"),
        EARNINGS_DETAIL_WIDGET("EarningsDetailWidget"),
        QC_OFFER_SUMMARY_WIDGET("QCOfferSummaryWidget"),
        QC_AGGREGATED_DETAIL_WIDGET("QCAggregatedDetailWidget"),
        DEPOSIT_DETAIL_WIDGET("DepositDetailWidget"),
        BLOCK_DETAIL_WIDGET("BlockDetailWidget"),
        PAYMENT_HISTORY_WIDGET("PaymentHistoryWidget"),
        REPORT_PROBLEM_WIDGET("ReportProblemWidget"),
        INCLUDED_IN_PAYMENT_WIDGET("IncludedInPaymentWidget"),
        ROUTE_DETAIL_WIDGET("RouteDetailWidget"),
        QC_EARNINGS_DETAIL_WIDGET("QCEarningsDetailWidget");

        private final String widgetName;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Type[] allValues = values();

        /* JADX INFO: compiled from: WidgetFeedViewHolderData.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nR\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$Type$Companion;", "", "<init>", "()V", "allValues", "", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$Type;", "[Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/WidgetFeedViewHolderData$Type;", "fromViewTypeInt", "viewType", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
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

    private WidgetFeedViewHolderData(Type type) {
        super(type.ordinal());
    }

    public /* synthetic */ WidgetFeedViewHolderData(Type type, DefaultConstructorMarker defaultConstructorMarker) {
        this(type);
    }
}
