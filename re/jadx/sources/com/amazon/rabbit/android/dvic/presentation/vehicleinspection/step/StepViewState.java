package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.step;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepViewState;", "", "<init>", "()V", "Setup", "ReloadWhenBack", "Reloading", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepViewState$ReloadWhenBack;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepViewState$Reloading;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepViewState$Setup;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class StepViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: StepContract.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepViewState$ReloadWhenBack;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepViewState;", "stepContract", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepContract;", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepContract;)V", "getStepContract", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReloadWhenBack extends StepViewState {
        public static final int $stable = 8;
        private final StepContract stepContract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReloadWhenBack(StepContract stepContract) {
            super(null);
            Intrinsics.checkNotNullParameter(stepContract, "stepContract");
            this.stepContract = stepContract;
        }

        public static /* synthetic */ ReloadWhenBack copy$default(ReloadWhenBack reloadWhenBack, StepContract stepContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stepContract = reloadWhenBack.stepContract;
            }
            return reloadWhenBack.copy(stepContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StepContract getStepContract() {
            return this.stepContract;
        }

        public final ReloadWhenBack copy(StepContract stepContract) {
            Intrinsics.checkNotNullParameter(stepContract, "stepContract");
            return new ReloadWhenBack(stepContract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReloadWhenBack) && Intrinsics.areEqual(this.stepContract, ((ReloadWhenBack) other).stepContract);
        }

        public final StepContract getStepContract() {
            return this.stepContract;
        }

        public int hashCode() {
            return this.stepContract.hashCode();
        }

        public String toString() {
            return "ReloadWhenBack(stepContract=" + this.stepContract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StepContract.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepViewState$Reloading;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepViewState;", "stepContract", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepContract;", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepContract;)V", "getStepContract", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Reloading extends StepViewState {
        public static final int $stable = 8;
        private final StepContract stepContract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Reloading(StepContract stepContract) {
            super(null);
            Intrinsics.checkNotNullParameter(stepContract, "stepContract");
            this.stepContract = stepContract;
        }

        public static /* synthetic */ Reloading copy$default(Reloading reloading, StepContract stepContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stepContract = reloading.stepContract;
            }
            return reloading.copy(stepContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StepContract getStepContract() {
            return this.stepContract;
        }

        public final Reloading copy(StepContract stepContract) {
            Intrinsics.checkNotNullParameter(stepContract, "stepContract");
            return new Reloading(stepContract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Reloading) && Intrinsics.areEqual(this.stepContract, ((Reloading) other).stepContract);
        }

        public final StepContract getStepContract() {
            return this.stepContract;
        }

        public int hashCode() {
            return this.stepContract.hashCode();
        }

        public String toString() {
            return "Reloading(stepContract=" + this.stepContract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StepContract.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepViewState$Setup;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepViewState;", "stepContract", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepContract;", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepContract;)V", "getStepContract", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends StepViewState {
        public static final int $stable = 8;
        private final StepContract stepContract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(StepContract stepContract) {
            super(null);
            Intrinsics.checkNotNullParameter(stepContract, "stepContract");
            this.stepContract = stepContract;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, StepContract stepContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stepContract = setup.stepContract;
            }
            return setup.copy(stepContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StepContract getStepContract() {
            return this.stepContract;
        }

        public final Setup copy(StepContract stepContract) {
            Intrinsics.checkNotNullParameter(stepContract, "stepContract");
            return new Setup(stepContract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Setup) && Intrinsics.areEqual(this.stepContract, ((Setup) other).stepContract);
        }

        public final StepContract getStepContract() {
            return this.stepContract;
        }

        public int hashCode() {
            return this.stepContract.hashCode();
        }

        public String toString() {
            return "Setup(stepContract=" + this.stepContract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private StepViewState() {
    }

    public /* synthetic */ StepViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
