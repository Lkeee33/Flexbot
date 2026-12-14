package com.amazon.rabbit.android.dvic.presentation.vsagrounding;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VsaGroundingContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingCommand;", "", "<init>", "()V", "UserCancel", "UserSwitchVehicle", "UserReturnToStation", "UserGoOffDuty", "Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingCommand$UserCancel;", "Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingCommand$UserGoOffDuty;", "Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingCommand$UserReturnToStation;", "Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingCommand$UserSwitchVehicle;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class VsaGroundingCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: VsaGroundingContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingCommand$UserCancel;", "Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UserCancel extends VsaGroundingCommand {
        public static final int $stable = 0;
        public static final UserCancel INSTANCE = new UserCancel();

        private UserCancel() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: VsaGroundingContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingCommand$UserGoOffDuty;", "Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UserGoOffDuty extends VsaGroundingCommand {
        public static final int $stable = 0;
        public static final UserGoOffDuty INSTANCE = new UserGoOffDuty();

        private UserGoOffDuty() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: VsaGroundingContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingCommand$UserReturnToStation;", "Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UserReturnToStation extends VsaGroundingCommand {
        public static final int $stable = 0;
        public static final UserReturnToStation INSTANCE = new UserReturnToStation();

        private UserReturnToStation() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: VsaGroundingContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingCommand$UserSwitchVehicle;", "Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UserSwitchVehicle extends VsaGroundingCommand {
        public static final int $stable = 0;
        public static final UserSwitchVehicle INSTANCE = new UserSwitchVehicle();

        private UserSwitchVehicle() {
            super(null);
        }
    }

    private VsaGroundingCommand() {
    }

    public /* synthetic */ VsaGroundingCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
