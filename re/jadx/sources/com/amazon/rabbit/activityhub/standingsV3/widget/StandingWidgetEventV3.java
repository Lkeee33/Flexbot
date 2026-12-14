package com.amazon.rabbit.activityhub.standingsV3.widget;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StandingWidgetInteractorV3.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetEventV3;", "", "<init>", "()V", "LoadStandingsWidget", "StandingDetailsPressed", "PerformanceInsightCardClicked", "Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetEventV3$LoadStandingsWidget;", "Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetEventV3$PerformanceInsightCardClicked;", "Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetEventV3$StandingDetailsPressed;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class StandingWidgetEventV3 {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: StandingWidgetInteractorV3.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetEventV3$LoadStandingsWidget;", "Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetEventV3;", "standingWidgetContractV3", "Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetContractV3;", "<init>", "(Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetContractV3;)V", "getStandingWidgetContractV3", "()Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetContractV3;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LoadStandingsWidget extends StandingWidgetEventV3 {
        public static final int $stable = 8;
        private final StandingWidgetContractV3 standingWidgetContractV3;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadStandingsWidget(StandingWidgetContractV3 standingWidgetContractV3) {
            super(null);
            Intrinsics.checkNotNullParameter(standingWidgetContractV3, "standingWidgetContractV3");
            this.standingWidgetContractV3 = standingWidgetContractV3;
        }

        public static /* synthetic */ LoadStandingsWidget copy$default(LoadStandingsWidget loadStandingsWidget, StandingWidgetContractV3 standingWidgetContractV3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                standingWidgetContractV3 = loadStandingsWidget.standingWidgetContractV3;
            }
            return loadStandingsWidget.copy(standingWidgetContractV3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StandingWidgetContractV3 getStandingWidgetContractV3() {
            return this.standingWidgetContractV3;
        }

        public final LoadStandingsWidget copy(StandingWidgetContractV3 standingWidgetContractV3) {
            Intrinsics.checkNotNullParameter(standingWidgetContractV3, "standingWidgetContractV3");
            return new LoadStandingsWidget(standingWidgetContractV3);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadStandingsWidget) && Intrinsics.areEqual(this.standingWidgetContractV3, ((LoadStandingsWidget) other).standingWidgetContractV3);
        }

        public final StandingWidgetContractV3 getStandingWidgetContractV3() {
            return this.standingWidgetContractV3;
        }

        public int hashCode() {
            return this.standingWidgetContractV3.hashCode();
        }

        public String toString() {
            return "LoadStandingsWidget(standingWidgetContractV3=" + this.standingWidgetContractV3 + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StandingWidgetInteractorV3.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetEventV3$PerformanceInsightCardClicked;", "Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetEventV3;", "alertTitleKey", "", "<init>", "(Ljava/lang/String;)V", "getAlertTitleKey", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PerformanceInsightCardClicked extends StandingWidgetEventV3 {
        public static final int $stable = 0;
        private final String alertTitleKey;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PerformanceInsightCardClicked(String alertTitleKey) {
            super(null);
            Intrinsics.checkNotNullParameter(alertTitleKey, "alertTitleKey");
            this.alertTitleKey = alertTitleKey;
        }

        public static /* synthetic */ PerformanceInsightCardClicked copy$default(PerformanceInsightCardClicked performanceInsightCardClicked, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = performanceInsightCardClicked.alertTitleKey;
            }
            return performanceInsightCardClicked.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAlertTitleKey() {
            return this.alertTitleKey;
        }

        public final PerformanceInsightCardClicked copy(String alertTitleKey) {
            Intrinsics.checkNotNullParameter(alertTitleKey, "alertTitleKey");
            return new PerformanceInsightCardClicked(alertTitleKey);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PerformanceInsightCardClicked) && Intrinsics.areEqual(this.alertTitleKey, ((PerformanceInsightCardClicked) other).alertTitleKey);
        }

        public final String getAlertTitleKey() {
            return this.alertTitleKey;
        }

        public int hashCode() {
            return this.alertTitleKey.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("PerformanceInsightCardClicked(alertTitleKey=", this.alertTitleKey, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: StandingWidgetInteractorV3.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetEventV3$StandingDetailsPressed;", "Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetEventV3;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StandingDetailsPressed extends StandingWidgetEventV3 {
        public static final int $stable = 0;
        public static final StandingDetailsPressed INSTANCE = new StandingDetailsPressed();

        private StandingDetailsPressed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof StandingDetailsPressed);
        }

        public int hashCode() {
            return -317974828;
        }

        public String toString() {
            return "StandingDetailsPressed";
        }
    }

    private StandingWidgetEventV3() {
    }

    public /* synthetic */ StandingWidgetEventV3(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
