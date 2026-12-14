package com.amazon.rabbit.routeassignment.presentation.routereadywithoutcart;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoAssignRouteReadyWithoutCartInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/routereadywithoutcart/AutoAssignRouteReadyWithoutCartEvent;", "", "<init>", "()V", "ContinueButtonClicked", "SeeRouteOverviewButtonClicked", "ShowSeeRouteOverviewButton", "Initialize", "StagingLocationReady", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithoutcart/AutoAssignRouteReadyWithoutCartEvent$ContinueButtonClicked;", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithoutcart/AutoAssignRouteReadyWithoutCartEvent$Initialize;", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithoutcart/AutoAssignRouteReadyWithoutCartEvent$SeeRouteOverviewButtonClicked;", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithoutcart/AutoAssignRouteReadyWithoutCartEvent$ShowSeeRouteOverviewButton;", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithoutcart/AutoAssignRouteReadyWithoutCartEvent$StagingLocationReady;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AutoAssignRouteReadyWithoutCartEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AutoAssignRouteReadyWithoutCartInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/routereadywithoutcart/AutoAssignRouteReadyWithoutCartEvent$ContinueButtonClicked;", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithoutcart/AutoAssignRouteReadyWithoutCartEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ContinueButtonClicked extends AutoAssignRouteReadyWithoutCartEvent {
        public static final int $stable = 0;
        public static final ContinueButtonClicked INSTANCE = new ContinueButtonClicked();

        private ContinueButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AutoAssignRouteReadyWithoutCartInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/routereadywithoutcart/AutoAssignRouteReadyWithoutCartEvent$Initialize;", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithoutcart/AutoAssignRouteReadyWithoutCartEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initialize extends AutoAssignRouteReadyWithoutCartEvent {
        public static final int $stable = 0;
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AutoAssignRouteReadyWithoutCartInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/routereadywithoutcart/AutoAssignRouteReadyWithoutCartEvent$SeeRouteOverviewButtonClicked;", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithoutcart/AutoAssignRouteReadyWithoutCartEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SeeRouteOverviewButtonClicked extends AutoAssignRouteReadyWithoutCartEvent {
        public static final int $stable = 0;
        public static final SeeRouteOverviewButtonClicked INSTANCE = new SeeRouteOverviewButtonClicked();

        private SeeRouteOverviewButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AutoAssignRouteReadyWithoutCartInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/routereadywithoutcart/AutoAssignRouteReadyWithoutCartEvent$ShowSeeRouteOverviewButton;", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithoutcart/AutoAssignRouteReadyWithoutCartEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowSeeRouteOverviewButton extends AutoAssignRouteReadyWithoutCartEvent {
        public static final int $stable = 0;
        public static final ShowSeeRouteOverviewButton INSTANCE = new ShowSeeRouteOverviewButton();

        private ShowSeeRouteOverviewButton() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AutoAssignRouteReadyWithoutCartInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/routereadywithoutcart/AutoAssignRouteReadyWithoutCartEvent$StagingLocationReady;", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithoutcart/AutoAssignRouteReadyWithoutCartEvent;", "stagingLocation", "", "shouldShowButton", "", "<init>", "(Ljava/lang/String;Z)V", "getStagingLocation", "()Ljava/lang/String;", "getShouldShowButton", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StagingLocationReady extends AutoAssignRouteReadyWithoutCartEvent {
        public static final int $stable = 0;
        private final boolean shouldShowButton;
        private final String stagingLocation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StagingLocationReady(String stagingLocation, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(stagingLocation, "stagingLocation");
            this.stagingLocation = stagingLocation;
            this.shouldShowButton = z2;
        }

        public static /* synthetic */ StagingLocationReady copy$default(StagingLocationReady stagingLocationReady, String str, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stagingLocationReady.stagingLocation;
            }
            if ((i2 & 2) != 0) {
                z2 = stagingLocationReady.shouldShowButton;
            }
            return stagingLocationReady.copy(str, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStagingLocation() {
            return this.stagingLocation;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getShouldShowButton() {
            return this.shouldShowButton;
        }

        public final StagingLocationReady copy(String stagingLocation, boolean shouldShowButton) {
            Intrinsics.checkNotNullParameter(stagingLocation, "stagingLocation");
            return new StagingLocationReady(stagingLocation, shouldShowButton);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StagingLocationReady)) {
                return false;
            }
            StagingLocationReady stagingLocationReady = (StagingLocationReady) other;
            return Intrinsics.areEqual(this.stagingLocation, stagingLocationReady.stagingLocation) && this.shouldShowButton == stagingLocationReady.shouldShowButton;
        }

        public final boolean getShouldShowButton() {
            return this.shouldShowButton;
        }

        public final String getStagingLocation() {
            return this.stagingLocation;
        }

        public int hashCode() {
            return Boolean.hashCode(this.shouldShowButton) + (this.stagingLocation.hashCode() * 31);
        }

        public String toString() {
            return FloatFloatMap$$ExternalSyntheticOutline1.m("StagingLocationReady(stagingLocation=", this.stagingLocation, ", shouldShowButton=", CrashDetailKeys.CLOSED_PARENTHESIS, this.shouldShowButton);
        }
    }

    private AutoAssignRouteReadyWithoutCartEvent() {
    }

    public /* synthetic */ AutoAssignRouteReadyWithoutCartEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
