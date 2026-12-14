package com.amazon.flex.scheduling.options.servicearea.view;

import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.mvi.ViewState;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServiceAreaSelectionState.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState;", "Lcom/amazon/flex/scheduling/mvi/ViewState;", "<init>", "()V", "DisplayServiceAreas", "Error", CommunicationMetricFailedReason.SUCCESS, "InterestList", "Loading", "EmailSupport", "LogOut", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState$DisplayServiceAreas;", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState$EmailSupport;", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState$Error;", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState$InterestList;", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState$Loading;", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState$LogOut;", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState$Success;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ServiceAreaSelectionState implements ViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ServiceAreaSelectionState.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState$DisplayServiceAreas;", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState;", "serviceAreas", "", "", "<init>", "(Ljava/util/Map;)V", "getServiceAreas", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayServiceAreas extends ServiceAreaSelectionState {
        public static final int $stable = 8;
        private final Map<String, String> serviceAreas;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayServiceAreas(Map<String, String> serviceAreas) {
            super(null);
            Intrinsics.checkNotNullParameter(serviceAreas, "serviceAreas");
            this.serviceAreas = serviceAreas;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisplayServiceAreas copy$default(DisplayServiceAreas displayServiceAreas, Map map, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                map = displayServiceAreas.serviceAreas;
            }
            return displayServiceAreas.copy(map);
        }

        public final Map<String, String> component1() {
            return this.serviceAreas;
        }

        public final DisplayServiceAreas copy(Map<String, String> serviceAreas) {
            Intrinsics.checkNotNullParameter(serviceAreas, "serviceAreas");
            return new DisplayServiceAreas(serviceAreas);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayServiceAreas) && Intrinsics.areEqual(this.serviceAreas, ((DisplayServiceAreas) other).serviceAreas);
        }

        public final Map<String, String> getServiceAreas() {
            return this.serviceAreas;
        }

        public int hashCode() {
            return this.serviceAreas.hashCode();
        }

        public String toString() {
            return DoubleList$$ExternalSyntheticOutline1.m("DisplayServiceAreas(serviceAreas=", CrashDetailKeys.CLOSED_PARENTHESIS, this.serviceAreas);
        }
    }

    /* JADX INFO: compiled from: ServiceAreaSelectionState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState$EmailSupport;", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EmailSupport extends ServiceAreaSelectionState {
        public static final int $stable = 0;
        public static final EmailSupport INSTANCE = new EmailSupport();

        private EmailSupport() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ServiceAreaSelectionState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState$Error;", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Error extends ServiceAreaSelectionState {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ServiceAreaSelectionState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState$InterestList;", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InterestList extends ServiceAreaSelectionState {
        public static final int $stable = 0;
        public static final InterestList INSTANCE = new InterestList();

        private InterestList() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ServiceAreaSelectionState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState$Loading;", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Loading extends ServiceAreaSelectionState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ServiceAreaSelectionState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState$LogOut;", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LogOut extends ServiceAreaSelectionState {
        public static final int $stable = 0;
        public static final LogOut INSTANCE = new LogOut();

        private LogOut() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ServiceAreaSelectionState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState$Success;", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionState;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Success extends ServiceAreaSelectionState {
        public static final int $stable = 0;
        public static final Success INSTANCE = new Success();

        private Success() {
            super(null);
        }
    }

    private ServiceAreaSelectionState() {
    }

    public /* synthetic */ ServiceAreaSelectionState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
