package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.step;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: StepContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepCommand;", "", "<init>", "()V", "UserProceed", "UserBackPressed", "ReloadTitle", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepCommand$ReloadTitle;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepCommand$UserBackPressed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepCommand$UserProceed;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class StepCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: StepContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepCommand$ReloadTitle;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReloadTitle extends StepCommand {
        public static final int $stable = 0;
        public static final ReloadTitle INSTANCE = new ReloadTitle();

        private ReloadTitle() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StepContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepCommand$UserBackPressed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UserBackPressed extends StepCommand {
        public static final int $stable = 0;
        public static final UserBackPressed INSTANCE = new UserBackPressed();

        private UserBackPressed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StepContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepCommand$UserProceed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UserProceed extends StepCommand {
        public static final int $stable = 0;
        public static final UserProceed INSTANCE = new UserProceed();

        private UserProceed() {
            super(null);
        }
    }

    private StepCommand() {
    }

    public /* synthetic */ StepCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
