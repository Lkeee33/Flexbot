package com.amazon.flex.scheduling.offers.common.data.mapper;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.offers.cards.presentation.model.FormattedStylizedOfferPrice;
import com.amazon.flex.scheduling.offers.common.model.PillContentModel;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferCardContentMapper.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0001\u0018J\b\u0010\u0006\u001a\u00020\u0007H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\b\u0010\u000b\u001a\u00020\u0007H&J\n\u0010\f\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\r\u001a\u00020\u0007H&J\n\u0010\u000e\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\u000f\u001a\u00020\u0010H&J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\tH&J\b\u0010\u0013\u001a\u00020\u0007H&J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0007H&J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0007H\u0016R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper;", "", "hasPrice", "", "getHasPrice", "()Z", "getOfferStationInfo", "", "getListOfBadgeTypes", "", "Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper$Badge;", "getOfferTimeRange", "getExpirationTime", "getOfferPrice", "getOfferTips", "getOfferPriceForStylizedCard", "Lcom/amazon/flex/scheduling/offers/cards/presentation/model/FormattedStylizedOfferPrice;", "getOfferTipsForStylizedCard", "Lcom/amazon/flex/scheduling/offers/common/model/PillContentModel;", "getDeliverUntilOrDuration", "getChanceIndicator", "getOfferDeliveryAreaInfo", "mapStylizedContent", "getDisplayExpirationTime", "Badge", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OfferCardContentMapper {

    /* JADX INFO: compiled from: OfferCardContentMapper.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper$Badge;", "", "<init>", "()V", "AcceptByBadge", "RewardsBadge", "RequestedBadge", "ScheduledBadge", "ScheduledAssignmentBadge", "ChanceIndicatorBadge", "Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper$Badge$AcceptByBadge;", "Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper$Badge$ChanceIndicatorBadge;", "Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper$Badge$RequestedBadge;", "Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper$Badge$RewardsBadge;", "Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper$Badge$ScheduledAssignmentBadge;", "Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper$Badge$ScheduledBadge;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Badge {
        public static final int $stable = 0;

        /* JADX INFO: compiled from: OfferCardContentMapper.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper$Badge$AcceptByBadge;", "Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper$Badge;", "label", "", "<init>", "(Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class AcceptByBadge extends Badge {
            public static final int $stable = 0;
            private final String label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AcceptByBadge(String label) {
                super(null);
                Intrinsics.checkNotNullParameter(label, "label");
                this.label = label;
            }

            public static /* synthetic */ AcceptByBadge copy$default(AcceptByBadge acceptByBadge, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = acceptByBadge.label;
                }
                return acceptByBadge.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            public final AcceptByBadge copy(String label) {
                Intrinsics.checkNotNullParameter(label, "label");
                return new AcceptByBadge(label);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AcceptByBadge) && Intrinsics.areEqual(this.label, ((AcceptByBadge) other).label);
            }

            public final String getLabel() {
                return this.label;
            }

            public int hashCode() {
                return this.label.hashCode();
            }

            public String toString() {
                return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("AcceptByBadge(label=", this.label, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        /* JADX INFO: compiled from: OfferCardContentMapper.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper$Badge$ChanceIndicatorBadge;", "Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper$Badge;", "label", "", "<init>", "(Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class ChanceIndicatorBadge extends Badge {
            public static final int $stable = 0;
            private final String label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ChanceIndicatorBadge(String label) {
                super(null);
                Intrinsics.checkNotNullParameter(label, "label");
                this.label = label;
            }

            public static /* synthetic */ ChanceIndicatorBadge copy$default(ChanceIndicatorBadge chanceIndicatorBadge, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = chanceIndicatorBadge.label;
                }
                return chanceIndicatorBadge.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            public final ChanceIndicatorBadge copy(String label) {
                Intrinsics.checkNotNullParameter(label, "label");
                return new ChanceIndicatorBadge(label);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ChanceIndicatorBadge) && Intrinsics.areEqual(this.label, ((ChanceIndicatorBadge) other).label);
            }

            public final String getLabel() {
                return this.label;
            }

            public int hashCode() {
                return this.label.hashCode();
            }

            public String toString() {
                return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ChanceIndicatorBadge(label=", this.label, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        /* JADX INFO: compiled from: OfferCardContentMapper.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper$Badge$RequestedBadge;", "Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper$Badge;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class RequestedBadge extends Badge {
            public static final int $stable = 0;
            public static final RequestedBadge INSTANCE = new RequestedBadge();

            private RequestedBadge() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof RequestedBadge);
            }

            public int hashCode() {
                return -1113999671;
            }

            public String toString() {
                return "RequestedBadge";
            }
        }

        /* JADX INFO: compiled from: OfferCardContentMapper.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper$Badge$RewardsBadge;", "Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper$Badge;", "label", "", "<init>", "(Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class RewardsBadge extends Badge {
            public static final int $stable = 0;
            private final String label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RewardsBadge(String label) {
                super(null);
                Intrinsics.checkNotNullParameter(label, "label");
                this.label = label;
            }

            public static /* synthetic */ RewardsBadge copy$default(RewardsBadge rewardsBadge, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = rewardsBadge.label;
                }
                return rewardsBadge.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            public final RewardsBadge copy(String label) {
                Intrinsics.checkNotNullParameter(label, "label");
                return new RewardsBadge(label);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RewardsBadge) && Intrinsics.areEqual(this.label, ((RewardsBadge) other).label);
            }

            public final String getLabel() {
                return this.label;
            }

            public int hashCode() {
                return this.label.hashCode();
            }

            public String toString() {
                return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("RewardsBadge(label=", this.label, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        /* JADX INFO: compiled from: OfferCardContentMapper.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper$Badge$ScheduledAssignmentBadge;", "Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper$Badge;", "label", "", "<init>", "(Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class ScheduledAssignmentBadge extends Badge {
            public static final int $stable = 0;
            private final String label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScheduledAssignmentBadge(String label) {
                super(null);
                Intrinsics.checkNotNullParameter(label, "label");
                this.label = label;
            }

            public static /* synthetic */ ScheduledAssignmentBadge copy$default(ScheduledAssignmentBadge scheduledAssignmentBadge, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = scheduledAssignmentBadge.label;
                }
                return scheduledAssignmentBadge.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            public final ScheduledAssignmentBadge copy(String label) {
                Intrinsics.checkNotNullParameter(label, "label");
                return new ScheduledAssignmentBadge(label);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ScheduledAssignmentBadge) && Intrinsics.areEqual(this.label, ((ScheduledAssignmentBadge) other).label);
            }

            public final String getLabel() {
                return this.label;
            }

            public int hashCode() {
                return this.label.hashCode();
            }

            public String toString() {
                return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ScheduledAssignmentBadge(label=", this.label, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        /* JADX INFO: compiled from: OfferCardContentMapper.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper$Badge$ScheduledBadge;", "Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper$Badge;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class ScheduledBadge extends Badge {
            public static final int $stable = 0;
            public static final ScheduledBadge INSTANCE = new ScheduledBadge();

            private ScheduledBadge() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ScheduledBadge);
            }

            public int hashCode() {
                return 605912298;
            }

            public String toString() {
                return "ScheduledBadge";
            }
        }

        private Badge() {
        }

        public /* synthetic */ Badge(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: OfferCardContentMapper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String getDisplayExpirationTime(OfferCardContentMapper offerCardContentMapper) {
            return OfferCardContentMapper.super.getDisplayExpirationTime();
        }

        @Deprecated
        public static boolean getHasPrice(OfferCardContentMapper offerCardContentMapper) {
            return OfferCardContentMapper.super.getHasPrice();
        }

        @Deprecated
        public static boolean mapStylizedContent(OfferCardContentMapper offerCardContentMapper) {
            return OfferCardContentMapper.super.mapStylizedContent();
        }
    }

    String getChanceIndicator();

    String getDeliverUntilOrDuration();

    default String getDisplayExpirationTime() {
        return null;
    }

    String getExpirationTime();

    default boolean getHasPrice() {
        return true;
    }

    List<Badge> getListOfBadgeTypes();

    String getOfferDeliveryAreaInfo();

    String getOfferPrice();

    FormattedStylizedOfferPrice getOfferPriceForStylizedCard();

    String getOfferStationInfo();

    String getOfferTimeRange();

    String getOfferTips();

    List<PillContentModel> getOfferTipsForStylizedCard();

    default boolean mapStylizedContent() {
        return false;
    }
}
