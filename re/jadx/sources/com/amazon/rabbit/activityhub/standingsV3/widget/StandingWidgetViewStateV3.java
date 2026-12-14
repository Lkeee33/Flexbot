package com.amazon.rabbit.activityhub.standingsV3.widget;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.standingsV3.details.overview.StandingOverviewWidgetViewStateV3;
import com.amazon.rabbit.android.lasthundredyards.overview.taskhandlers.DetermineFulfillmentStateMachineOutcomeTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StandingWidgetInteractorV3.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetViewStateV3;", "", "<init>", "()V", DetermineFulfillmentStateMachineOutcomeTask.DEFAULT, "DisplayStandingWidgetViewStateV3", "Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetViewStateV3$Default;", "Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetViewStateV3$DisplayStandingWidgetViewStateV3;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class StandingWidgetViewStateV3 {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: StandingWidgetInteractorV3.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetViewStateV3$Default;", "Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetViewStateV3;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Default extends StandingWidgetViewStateV3 {
        public static final int $stable = 0;
        public static final Default INSTANCE = new Default();

        private Default() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Default);
        }

        public int hashCode() {
            return -1397908565;
        }

        public String toString() {
            return DetermineFulfillmentStateMachineOutcomeTask.DEFAULT;
        }
    }

    /* JADX INFO: compiled from: StandingWidgetInteractorV3.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetViewStateV3$DisplayStandingWidgetViewStateV3;", "Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetViewStateV3;", "transporterName", "", "overviewWidgetViewState", "Lcom/amazon/rabbit/activityhub/standingsV3/details/overview/StandingOverviewWidgetViewStateV3;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/activityhub/standingsV3/details/overview/StandingOverviewWidgetViewStateV3;)V", "getTransporterName", "()Ljava/lang/String;", "getOverviewWidgetViewState", "()Lcom/amazon/rabbit/activityhub/standingsV3/details/overview/StandingOverviewWidgetViewStateV3;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayStandingWidgetViewStateV3 extends StandingWidgetViewStateV3 {
        public static final int $stable = 0;
        private final StandingOverviewWidgetViewStateV3 overviewWidgetViewState;
        private final String transporterName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayStandingWidgetViewStateV3(String str, StandingOverviewWidgetViewStateV3 overviewWidgetViewState) {
            super(null);
            Intrinsics.checkNotNullParameter(overviewWidgetViewState, "overviewWidgetViewState");
            this.transporterName = str;
            this.overviewWidgetViewState = overviewWidgetViewState;
        }

        public static /* synthetic */ DisplayStandingWidgetViewStateV3 copy$default(DisplayStandingWidgetViewStateV3 displayStandingWidgetViewStateV3, String str, StandingOverviewWidgetViewStateV3 standingOverviewWidgetViewStateV3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = displayStandingWidgetViewStateV3.transporterName;
            }
            if ((i2 & 2) != 0) {
                standingOverviewWidgetViewStateV3 = displayStandingWidgetViewStateV3.overviewWidgetViewState;
            }
            return displayStandingWidgetViewStateV3.copy(str, standingOverviewWidgetViewStateV3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTransporterName() {
            return this.transporterName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StandingOverviewWidgetViewStateV3 getOverviewWidgetViewState() {
            return this.overviewWidgetViewState;
        }

        public final DisplayStandingWidgetViewStateV3 copy(String transporterName, StandingOverviewWidgetViewStateV3 overviewWidgetViewState) {
            Intrinsics.checkNotNullParameter(overviewWidgetViewState, "overviewWidgetViewState");
            return new DisplayStandingWidgetViewStateV3(transporterName, overviewWidgetViewState);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayStandingWidgetViewStateV3)) {
                return false;
            }
            DisplayStandingWidgetViewStateV3 displayStandingWidgetViewStateV3 = (DisplayStandingWidgetViewStateV3) other;
            return Intrinsics.areEqual(this.transporterName, displayStandingWidgetViewStateV3.transporterName) && Intrinsics.areEqual(this.overviewWidgetViewState, displayStandingWidgetViewStateV3.overviewWidgetViewState);
        }

        public final StandingOverviewWidgetViewStateV3 getOverviewWidgetViewState() {
            return this.overviewWidgetViewState;
        }

        public final String getTransporterName() {
            return this.transporterName;
        }

        public int hashCode() {
            String str = this.transporterName;
            return this.overviewWidgetViewState.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public String toString() {
            return "DisplayStandingWidgetViewStateV3(transporterName=" + this.transporterName + ", overviewWidgetViewState=" + this.overviewWidgetViewState + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private StandingWidgetViewStateV3() {
    }

    public /* synthetic */ StandingWidgetViewStateV3(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
