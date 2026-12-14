package com.amazon.rabbit.activityhub.standingsV3.details.overview;

import a.F$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.standings.model.Banner;
import com.amazon.rabbit.activityhub.standings.model.ProviderStanding;
import com.amazon.rabbit.activityhub.standingsV3.performanceInsight.alert.PerformanceInsightWidgetViewState;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StandingOverviewWidgetViewStateV3.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0002/0B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jq\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0014\u0010)\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010+\u001a\u00020,HÖ\u0081\u0004J\n\u0010-\u001a\u00020.HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00061"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/details/overview/StandingOverviewWidgetViewStateV3;", "", "driversPreviousStanding", "Lcom/amazon/rabbit/activityhub/standingsV3/details/overview/StandingOverviewWidgetViewStateV3$DriverStanding;", "driversNewStanding", "isNewDriver", "", "isAtRisk", "showStandingSubtitleTextAnimation", "showStandingsChangeAnimation", "showProgressAnimation", "showFireworksAnimation", "performanceInsightWidgetViewState", "Lcom/amazon/rabbit/activityhub/standingsV3/performanceInsight/alert/PerformanceInsightWidgetViewState;", "banner", "Lcom/amazon/rabbit/activityhub/standings/model/Banner;", "<init>", "(Lcom/amazon/rabbit/activityhub/standingsV3/details/overview/StandingOverviewWidgetViewStateV3$DriverStanding;Lcom/amazon/rabbit/activityhub/standingsV3/details/overview/StandingOverviewWidgetViewStateV3$DriverStanding;ZZZZZZLcom/amazon/rabbit/activityhub/standingsV3/performanceInsight/alert/PerformanceInsightWidgetViewState;Lcom/amazon/rabbit/activityhub/standings/model/Banner;)V", "getDriversPreviousStanding", "()Lcom/amazon/rabbit/activityhub/standingsV3/details/overview/StandingOverviewWidgetViewStateV3$DriverStanding;", "getDriversNewStanding", "()Z", "getShowStandingSubtitleTextAnimation", "getShowStandingsChangeAnimation", "getShowProgressAnimation", "getShowFireworksAnimation", "getPerformanceInsightWidgetViewState", "()Lcom/amazon/rabbit/activityhub/standingsV3/performanceInsight/alert/PerformanceInsightWidgetViewState;", "getBanner", "()Lcom/amazon/rabbit/activityhub/standings/model/Banner;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "", "DriverStanding", "ProgressBarChange", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StandingOverviewWidgetViewStateV3 {
    public static final int $stable = 0;
    private final Banner banner;
    private final DriverStanding driversNewStanding;
    private final DriverStanding driversPreviousStanding;
    private final boolean isAtRisk;
    private final boolean isNewDriver;
    private final PerformanceInsightWidgetViewState performanceInsightWidgetViewState;
    private final boolean showFireworksAnimation;
    private final boolean showProgressAnimation;
    private final boolean showStandingSubtitleTextAnimation;
    private final boolean showStandingsChangeAnimation;

    /* JADX INFO: compiled from: StandingOverviewWidgetViewStateV3.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/details/overview/StandingOverviewWidgetViewStateV3$DriverStanding;", "", "standingLabelText", "", "progressValue", "", "driverStanding", "Lcom/amazon/rabbit/activityhub/standings/model/ProviderStanding$StandingBucket;", "standingSubtitleLabelText", "<init>", "(Ljava/lang/String;ILcom/amazon/rabbit/activityhub/standings/model/ProviderStanding$StandingBucket;Ljava/lang/String;)V", "getStandingLabelText", "()Ljava/lang/String;", "getProgressValue", "()I", "getDriverStanding", "()Lcom/amazon/rabbit/activityhub/standings/model/ProviderStanding$StandingBucket;", "getStandingSubtitleLabelText", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DriverStanding {
        public static final int $stable = 0;
        private final ProviderStanding.StandingBucket driverStanding;
        private final int progressValue;
        private final String standingLabelText;
        private final String standingSubtitleLabelText;

        public DriverStanding(String standingLabelText, int i2, ProviderStanding.StandingBucket driverStanding, String str) {
            Intrinsics.checkNotNullParameter(standingLabelText, "standingLabelText");
            Intrinsics.checkNotNullParameter(driverStanding, "driverStanding");
            this.standingLabelText = standingLabelText;
            this.progressValue = i2;
            this.driverStanding = driverStanding;
            this.standingSubtitleLabelText = str;
        }

        public static /* synthetic */ DriverStanding copy$default(DriverStanding driverStanding, String str, int i2, ProviderStanding.StandingBucket standingBucket, String str2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = driverStanding.standingLabelText;
            }
            if ((i3 & 2) != 0) {
                i2 = driverStanding.progressValue;
            }
            if ((i3 & 4) != 0) {
                standingBucket = driverStanding.driverStanding;
            }
            if ((i3 & 8) != 0) {
                str2 = driverStanding.standingSubtitleLabelText;
            }
            return driverStanding.copy(str, i2, standingBucket, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStandingLabelText() {
            return this.standingLabelText;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getProgressValue() {
            return this.progressValue;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ProviderStanding.StandingBucket getDriverStanding() {
            return this.driverStanding;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getStandingSubtitleLabelText() {
            return this.standingSubtitleLabelText;
        }

        public final DriverStanding copy(String standingLabelText, int progressValue, ProviderStanding.StandingBucket driverStanding, String standingSubtitleLabelText) {
            Intrinsics.checkNotNullParameter(standingLabelText, "standingLabelText");
            Intrinsics.checkNotNullParameter(driverStanding, "driverStanding");
            return new DriverStanding(standingLabelText, progressValue, driverStanding, standingSubtitleLabelText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DriverStanding)) {
                return false;
            }
            DriverStanding driverStanding = (DriverStanding) other;
            return Intrinsics.areEqual(this.standingLabelText, driverStanding.standingLabelText) && this.progressValue == driverStanding.progressValue && this.driverStanding == driverStanding.driverStanding && Intrinsics.areEqual(this.standingSubtitleLabelText, driverStanding.standingSubtitleLabelText);
        }

        public final ProviderStanding.StandingBucket getDriverStanding() {
            return this.driverStanding;
        }

        public final int getProgressValue() {
            return this.progressValue;
        }

        public final String getStandingLabelText() {
            return this.standingLabelText;
        }

        public final String getStandingSubtitleLabelText() {
            return this.standingSubtitleLabelText;
        }

        public int hashCode() {
            int iHashCode = (this.driverStanding.hashCode() + F$$ExternalSyntheticOutline0.m(this.progressValue, this.standingLabelText.hashCode() * 31, 31)) * 31;
            String str = this.standingSubtitleLabelText;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            String str = this.standingLabelText;
            int i2 = this.progressValue;
            ProviderStanding.StandingBucket standingBucket = this.driverStanding;
            String str2 = this.standingSubtitleLabelText;
            StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "DriverStanding(standingLabelText=", str, ", progressValue=", ", driverStanding=");
            sbM.append(standingBucket);
            sbM.append(", standingSubtitleLabelText=");
            sbM.append(str2);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: StandingOverviewWidgetViewStateV3.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/details/overview/StandingOverviewWidgetViewStateV3$ProgressBarChange;", "", "<init>", "(Ljava/lang/String;I)V", "INCREASE", "DECREASE", "NO_CHANGE", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ProgressBarChange {
        INCREASE,
        DECREASE,
        NO_CHANGE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ProgressBarChange> getEntries() {
            return $ENTRIES;
        }
    }

    public StandingOverviewWidgetViewStateV3(DriverStanding driversPreviousStanding, DriverStanding driversNewStanding, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, PerformanceInsightWidgetViewState performanceInsightWidgetViewState, Banner banner) {
        Intrinsics.checkNotNullParameter(driversPreviousStanding, "driversPreviousStanding");
        Intrinsics.checkNotNullParameter(driversNewStanding, "driversNewStanding");
        this.driversPreviousStanding = driversPreviousStanding;
        this.driversNewStanding = driversNewStanding;
        this.isNewDriver = z2;
        this.isAtRisk = z3;
        this.showStandingSubtitleTextAnimation = z4;
        this.showStandingsChangeAnimation = z5;
        this.showProgressAnimation = z6;
        this.showFireworksAnimation = z7;
        this.performanceInsightWidgetViewState = performanceInsightWidgetViewState;
        this.banner = banner;
    }

    public /* synthetic */ StandingOverviewWidgetViewStateV3(DriverStanding driverStanding, DriverStanding driverStanding2, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, PerformanceInsightWidgetViewState performanceInsightWidgetViewState, Banner banner, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(driverStanding, driverStanding2, z2, z3, z4, z5, z6, z7, performanceInsightWidgetViewState, (i2 & 512) != 0 ? null : banner);
    }

    public static /* synthetic */ StandingOverviewWidgetViewStateV3 copy$default(StandingOverviewWidgetViewStateV3 standingOverviewWidgetViewStateV3, DriverStanding driverStanding, DriverStanding driverStanding2, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, PerformanceInsightWidgetViewState performanceInsightWidgetViewState, Banner banner, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            driverStanding = standingOverviewWidgetViewStateV3.driversPreviousStanding;
        }
        if ((i2 & 2) != 0) {
            driverStanding2 = standingOverviewWidgetViewStateV3.driversNewStanding;
        }
        if ((i2 & 4) != 0) {
            z2 = standingOverviewWidgetViewStateV3.isNewDriver;
        }
        if ((i2 & 8) != 0) {
            z3 = standingOverviewWidgetViewStateV3.isAtRisk;
        }
        if ((i2 & 16) != 0) {
            z4 = standingOverviewWidgetViewStateV3.showStandingSubtitleTextAnimation;
        }
        if ((i2 & 32) != 0) {
            z5 = standingOverviewWidgetViewStateV3.showStandingsChangeAnimation;
        }
        if ((i2 & 64) != 0) {
            z6 = standingOverviewWidgetViewStateV3.showProgressAnimation;
        }
        if ((i2 & 128) != 0) {
            z7 = standingOverviewWidgetViewStateV3.showFireworksAnimation;
        }
        if ((i2 & 256) != 0) {
            performanceInsightWidgetViewState = standingOverviewWidgetViewStateV3.performanceInsightWidgetViewState;
        }
        if ((i2 & 512) != 0) {
            banner = standingOverviewWidgetViewStateV3.banner;
        }
        PerformanceInsightWidgetViewState performanceInsightWidgetViewState2 = performanceInsightWidgetViewState;
        Banner banner2 = banner;
        boolean z8 = z6;
        boolean z9 = z7;
        boolean z10 = z4;
        boolean z11 = z5;
        return standingOverviewWidgetViewStateV3.copy(driverStanding, driverStanding2, z2, z3, z10, z11, z8, z9, performanceInsightWidgetViewState2, banner2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DriverStanding getDriversPreviousStanding() {
        return this.driversPreviousStanding;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Banner getBanner() {
        return this.banner;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DriverStanding getDriversNewStanding() {
        return this.driversNewStanding;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsNewDriver() {
        return this.isNewDriver;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsAtRisk() {
        return this.isAtRisk;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShowStandingSubtitleTextAnimation() {
        return this.showStandingSubtitleTextAnimation;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getShowStandingsChangeAnimation() {
        return this.showStandingsChangeAnimation;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getShowProgressAnimation() {
        return this.showProgressAnimation;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getShowFireworksAnimation() {
        return this.showFireworksAnimation;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final PerformanceInsightWidgetViewState getPerformanceInsightWidgetViewState() {
        return this.performanceInsightWidgetViewState;
    }

    public final StandingOverviewWidgetViewStateV3 copy(DriverStanding driversPreviousStanding, DriverStanding driversNewStanding, boolean isNewDriver, boolean isAtRisk, boolean showStandingSubtitleTextAnimation, boolean showStandingsChangeAnimation, boolean showProgressAnimation, boolean showFireworksAnimation, PerformanceInsightWidgetViewState performanceInsightWidgetViewState, Banner banner) {
        Intrinsics.checkNotNullParameter(driversPreviousStanding, "driversPreviousStanding");
        Intrinsics.checkNotNullParameter(driversNewStanding, "driversNewStanding");
        return new StandingOverviewWidgetViewStateV3(driversPreviousStanding, driversNewStanding, isNewDriver, isAtRisk, showStandingSubtitleTextAnimation, showStandingsChangeAnimation, showProgressAnimation, showFireworksAnimation, performanceInsightWidgetViewState, banner);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandingOverviewWidgetViewStateV3)) {
            return false;
        }
        StandingOverviewWidgetViewStateV3 standingOverviewWidgetViewStateV3 = (StandingOverviewWidgetViewStateV3) other;
        return Intrinsics.areEqual(this.driversPreviousStanding, standingOverviewWidgetViewStateV3.driversPreviousStanding) && Intrinsics.areEqual(this.driversNewStanding, standingOverviewWidgetViewStateV3.driversNewStanding) && this.isNewDriver == standingOverviewWidgetViewStateV3.isNewDriver && this.isAtRisk == standingOverviewWidgetViewStateV3.isAtRisk && this.showStandingSubtitleTextAnimation == standingOverviewWidgetViewStateV3.showStandingSubtitleTextAnimation && this.showStandingsChangeAnimation == standingOverviewWidgetViewStateV3.showStandingsChangeAnimation && this.showProgressAnimation == standingOverviewWidgetViewStateV3.showProgressAnimation && this.showFireworksAnimation == standingOverviewWidgetViewStateV3.showFireworksAnimation && Intrinsics.areEqual(this.performanceInsightWidgetViewState, standingOverviewWidgetViewStateV3.performanceInsightWidgetViewState) && Intrinsics.areEqual(this.banner, standingOverviewWidgetViewStateV3.banner);
    }

    public final Banner getBanner() {
        return this.banner;
    }

    public final DriverStanding getDriversNewStanding() {
        return this.driversNewStanding;
    }

    public final DriverStanding getDriversPreviousStanding() {
        return this.driversPreviousStanding;
    }

    public final PerformanceInsightWidgetViewState getPerformanceInsightWidgetViewState() {
        return this.performanceInsightWidgetViewState;
    }

    public final boolean getShowFireworksAnimation() {
        return this.showFireworksAnimation;
    }

    public final boolean getShowProgressAnimation() {
        return this.showProgressAnimation;
    }

    public final boolean getShowStandingSubtitleTextAnimation() {
        return this.showStandingSubtitleTextAnimation;
    }

    public final boolean getShowStandingsChangeAnimation() {
        return this.showStandingsChangeAnimation;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m((this.driversNewStanding.hashCode() + (this.driversPreviousStanding.hashCode() * 31)) * 31, 31, this.isNewDriver), 31, this.isAtRisk), 31, this.showStandingSubtitleTextAnimation), 31, this.showStandingsChangeAnimation), 31, this.showProgressAnimation), 31, this.showFireworksAnimation);
        PerformanceInsightWidgetViewState performanceInsightWidgetViewState = this.performanceInsightWidgetViewState;
        int iHashCode = (iM + (performanceInsightWidgetViewState == null ? 0 : performanceInsightWidgetViewState.hashCode())) * 31;
        Banner banner = this.banner;
        return iHashCode + (banner != null ? banner.hashCode() : 0);
    }

    public final boolean isAtRisk() {
        return this.isAtRisk;
    }

    public final boolean isNewDriver() {
        return this.isNewDriver;
    }

    public String toString() {
        DriverStanding driverStanding = this.driversPreviousStanding;
        DriverStanding driverStanding2 = this.driversNewStanding;
        boolean z2 = this.isNewDriver;
        boolean z3 = this.isAtRisk;
        boolean z4 = this.showStandingSubtitleTextAnimation;
        boolean z5 = this.showStandingsChangeAnimation;
        boolean z6 = this.showProgressAnimation;
        boolean z7 = this.showFireworksAnimation;
        PerformanceInsightWidgetViewState performanceInsightWidgetViewState = this.performanceInsightWidgetViewState;
        Banner banner = this.banner;
        StringBuilder sb = new StringBuilder("StandingOverviewWidgetViewStateV3(driversPreviousStanding=");
        sb.append(driverStanding);
        sb.append(", driversNewStanding=");
        sb.append(driverStanding2);
        sb.append(", isNewDriver=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sb, z2, ", isAtRisk=", z3, ", showStandingSubtitleTextAnimation=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sb, z4, ", showStandingsChangeAnimation=", z5, ", showProgressAnimation=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sb, z6, ", showFireworksAnimation=", z7, ", performanceInsightWidgetViewState=");
        sb.append(performanceInsightWidgetViewState);
        sb.append(", banner=");
        sb.append(banner);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
