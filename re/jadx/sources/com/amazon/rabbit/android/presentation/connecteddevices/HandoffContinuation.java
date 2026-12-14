package com.amazon.rabbit.android.presentation.connecteddevices;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.lasthundredyards.overview.taskhandlers.DetermineFulfillmentStateMachineOutcomeTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectedDevicesHandoffDeliveryActivity.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/connecteddevices/HandoffContinuation;", "", DetermineFulfillmentStateMachineOutcomeTask.OVERVIEW_SCREEN, "NextStop", "LeaveAlone", "Lcom/amazon/rabbit/android/presentation/connecteddevices/HandoffContinuation$LeaveAlone;", "Lcom/amazon/rabbit/android/presentation/connecteddevices/HandoffContinuation$NextStop;", "Lcom/amazon/rabbit/android/presentation/connecteddevices/HandoffContinuation$Overview;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HandoffContinuation {

    /* JADX INFO: compiled from: ConnectedDevicesHandoffDeliveryActivity.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/connecteddevices/HandoffContinuation$LeaveAlone;", "Lcom/amazon/rabbit/android/presentation/connecteddevices/HandoffContinuation;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LeaveAlone implements HandoffContinuation {
        public static final int $stable = 0;
        public static final LeaveAlone INSTANCE = new LeaveAlone();

        private LeaveAlone() {
        }
    }

    /* JADX INFO: compiled from: ConnectedDevicesHandoffDeliveryActivity.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/connecteddevices/HandoffContinuation$NextStop;", "Lcom/amazon/rabbit/android/presentation/connecteddevices/HandoffContinuation;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NextStop implements HandoffContinuation {
        public static final int $stable = 0;
        public static final NextStop INSTANCE = new NextStop();

        private NextStop() {
        }
    }

    /* JADX INFO: compiled from: ConnectedDevicesHandoffDeliveryActivity.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/connecteddevices/HandoffContinuation$Overview;", "Lcom/amazon/rabbit/android/presentation/connecteddevices/HandoffContinuation;", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "<init>", "(Lcom/amazon/rabbit/android/data/stops/model/Stop;)V", "getStop", "()Lcom/amazon/rabbit/android/data/stops/model/Stop;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Overview implements HandoffContinuation {
        public static final int $stable = 8;
        private final Stop stop;

        public Overview(Stop stop) {
            Intrinsics.checkNotNullParameter(stop, "stop");
            this.stop = stop;
        }

        public static /* synthetic */ Overview copy$default(Overview overview, Stop stop, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stop = overview.stop;
            }
            return overview.copy(stop);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Stop getStop() {
            return this.stop;
        }

        public final Overview copy(Stop stop) {
            Intrinsics.checkNotNullParameter(stop, "stop");
            return new Overview(stop);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Overview) && Intrinsics.areEqual(this.stop, ((Overview) other).stop);
        }

        public final Stop getStop() {
            return this.stop;
        }

        public int hashCode() {
            return this.stop.hashCode();
        }

        public String toString() {
            return "Overview(stop=" + this.stop + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }
}
