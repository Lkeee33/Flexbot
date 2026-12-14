package com.amazon.flex.scheduling.data.instantoffers.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.R;
import com.amazon.rabbit.lmp.earnings.data.constants.EarningsConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapOverlay.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/amazon/flex/scheduling/data/instantoffers/model/InstantOfferPopularityInfo;", "", "instantOfferEnabled", "", "instantOfferPopularityLabel", "Lcom/amazon/flex/scheduling/data/instantoffers/model/InstantOfferPopularityInfo$InstantOfferPopularityLabel;", "<init>", "(ZLcom/amazon/flex/scheduling/data/instantoffers/model/InstantOfferPopularityInfo$InstantOfferPopularityLabel;)V", "getInstantOfferEnabled", "()Z", "getInstantOfferPopularityLabel", "()Lcom/amazon/flex/scheduling/data/instantoffers/model/InstantOfferPopularityInfo$InstantOfferPopularityLabel;", "InstantOfferPopularityLabel", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InstantOfferPopularityInfo {
    public static final int $stable = 0;
    private final boolean instantOfferEnabled;
    private final InstantOfferPopularityLabel instantOfferPopularityLabel;

    /* JADX INFO: compiled from: MapOverlay.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000ej\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/data/instantoffers/model/InstantOfferPopularityInfo$InstantOfferPopularityLabel;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", EarningsConstants.PRIORITY_HIGH, "MEDIUM", "LOW", "ZERO", "UNKNOWN", "textResource", "", "getTextResource", "()Ljava/lang/Integer;", "backgroundResource", "getBackgroundResource", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum InstantOfferPopularityLabel {
        HIGH(EarningsConstants.PRIORITY_HIGH),
        MEDIUM("MEDIUM"),
        LOW("LOW"),
        ZERO("ZERO"),
        UNKNOWN("UNKNOWN");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: compiled from: MapOverlay.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[InstantOfferPopularityLabel.values().length];
                try {
                    iArr[InstantOfferPopularityLabel.HIGH.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[InstantOfferPopularityLabel.MEDIUM.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[InstantOfferPopularityLabel.LOW.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[InstantOfferPopularityLabel.ZERO.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[InstantOfferPopularityLabel.UNKNOWN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        InstantOfferPopularityLabel(String str) {
        }

        public static EnumEntries<InstantOfferPopularityLabel> getEntries() {
            return $ENTRIES;
        }

        public final Integer getBackgroundResource() {
            int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i2 == 1) {
                return Integer.valueOf(R.drawable.rounded_borders_app_theme_text_view_background);
            }
            if (i2 == 2) {
                return null;
            }
            if (i2 == 3) {
                return Integer.valueOf(R.drawable.rounded_borders_grey_text_view_background);
            }
            if (i2 == 4 || i2 == 5) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }

        public final Integer getTextResource() {
            int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i2 == 1) {
                return Integer.valueOf(R.string.instant_offers_high_popularity_label);
            }
            if (i2 == 2) {
                return null;
            }
            if (i2 == 3) {
                return Integer.valueOf(R.string.instant_offers_low_popularity_label);
            }
            if (i2 == 4 || i2 == 5) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public InstantOfferPopularityInfo(boolean z2, InstantOfferPopularityLabel instantOfferPopularityLabel) {
        Intrinsics.checkNotNullParameter(instantOfferPopularityLabel, "instantOfferPopularityLabel");
        this.instantOfferEnabled = z2;
        this.instantOfferPopularityLabel = instantOfferPopularityLabel;
    }

    public final boolean getInstantOfferEnabled() {
        return this.instantOfferEnabled;
    }

    public final InstantOfferPopularityLabel getInstantOfferPopularityLabel() {
        return this.instantOfferPopularityLabel;
    }
}
