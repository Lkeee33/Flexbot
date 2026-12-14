package com.amazon.rabbit.android.dvic.presentation.vsagrounding;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.metrics.AppTransitionEvent;
import com.amazon.rabbit.android.presentation.core.BaseHelpOptions;
import com.amazon.rabbit.android.presentation.scan.PickupScanFragmentWithRecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VsaGroundingContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingEvent;", "", "<init>", "()V", "Cancel", PickupScanFragmentWithRecyclerView.SWITCH_VEHICLE, BaseHelpOptions.RETURN_TO_STATION_OPTION_TAG, AppTransitionEvent.GO_OFF_DUTY, "Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingEvent$Cancel;", "Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingEvent$GoOffDuty;", "Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingEvent$ReturnToStation;", "Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingEvent$SwitchVehicle;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class VsaGroundingEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: VsaGroundingContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingEvent$Cancel;", "Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingEvent;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Cancel extends VsaGroundingEvent {
        public static final int $stable = 0;
        public static final Cancel INSTANCE = new Cancel();

        private Cancel() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: VsaGroundingContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingEvent$GoOffDuty;", "Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingEvent;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GoOffDuty extends VsaGroundingEvent {
        public static final int $stable = 0;
        public static final GoOffDuty INSTANCE = new GoOffDuty();

        private GoOffDuty() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: VsaGroundingContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingEvent$ReturnToStation;", "Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingEvent;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReturnToStation extends VsaGroundingEvent {
        public static final int $stable = 0;
        public static final ReturnToStation INSTANCE = new ReturnToStation();

        private ReturnToStation() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: VsaGroundingContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingEvent$SwitchVehicle;", "Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/VsaGroundingEvent;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SwitchVehicle extends VsaGroundingEvent {
        public static final int $stable = 0;
        public static final SwitchVehicle INSTANCE = new SwitchVehicle();

        private SwitchVehicle() {
            super(null);
        }
    }

    private VsaGroundingEvent() {
    }

    public /* synthetic */ VsaGroundingEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
