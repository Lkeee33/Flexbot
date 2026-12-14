package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.overview;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OverviewContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewViewState;", "", "<init>", "()V", "Setup", "ReloadWhenBack", "Reloading", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewViewState$ReloadWhenBack;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewViewState$Reloading;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewViewState$Setup;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class OverviewViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: OverviewContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewViewState$ReloadWhenBack;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewViewState;", "resource", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewResources;", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewResources;)V", "getResource", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewResources;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReloadWhenBack extends OverviewViewState {
        public static final int $stable = 0;
        private final OverviewResources resource;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReloadWhenBack(OverviewResources resource) {
            super(null);
            Intrinsics.checkNotNullParameter(resource, "resource");
            this.resource = resource;
        }

        public static /* synthetic */ ReloadWhenBack copy$default(ReloadWhenBack reloadWhenBack, OverviewResources overviewResources, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                overviewResources = reloadWhenBack.resource;
            }
            return reloadWhenBack.copy(overviewResources);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OverviewResources getResource() {
            return this.resource;
        }

        public final ReloadWhenBack copy(OverviewResources resource) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            return new ReloadWhenBack(resource);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReloadWhenBack) && Intrinsics.areEqual(this.resource, ((ReloadWhenBack) other).resource);
        }

        public final OverviewResources getResource() {
            return this.resource;
        }

        public int hashCode() {
            return this.resource.hashCode();
        }

        public String toString() {
            return "ReloadWhenBack(resource=" + this.resource + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: OverviewContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewViewState$Reloading;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewViewState;", "resource", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewResources;", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewResources;)V", "getResource", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewResources;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Reloading extends OverviewViewState {
        public static final int $stable = 0;
        private final OverviewResources resource;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Reloading(OverviewResources resource) {
            super(null);
            Intrinsics.checkNotNullParameter(resource, "resource");
            this.resource = resource;
        }

        public static /* synthetic */ Reloading copy$default(Reloading reloading, OverviewResources overviewResources, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                overviewResources = reloading.resource;
            }
            return reloading.copy(overviewResources);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OverviewResources getResource() {
            return this.resource;
        }

        public final Reloading copy(OverviewResources resource) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            return new Reloading(resource);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Reloading) && Intrinsics.areEqual(this.resource, ((Reloading) other).resource);
        }

        public final OverviewResources getResource() {
            return this.resource;
        }

        public int hashCode() {
            return this.resource.hashCode();
        }

        public String toString() {
            return "Reloading(resource=" + this.resource + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: OverviewContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewViewState$Setup;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewViewState;", "resource", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewResources;", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewResources;)V", "getResource", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewResources;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends OverviewViewState {
        public static final int $stable = 0;
        private final OverviewResources resource;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(OverviewResources resource) {
            super(null);
            Intrinsics.checkNotNullParameter(resource, "resource");
            this.resource = resource;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, OverviewResources overviewResources, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                overviewResources = setup.resource;
            }
            return setup.copy(overviewResources);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OverviewResources getResource() {
            return this.resource;
        }

        public final Setup copy(OverviewResources resource) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            return new Setup(resource);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Setup) && Intrinsics.areEqual(this.resource, ((Setup) other).resource);
        }

        public final OverviewResources getResource() {
            return this.resource;
        }

        public int hashCode() {
            return this.resource.hashCode();
        }

        public String toString() {
            return "Setup(resource=" + this.resource + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private OverviewViewState() {
    }

    public /* synthetic */ OverviewViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
