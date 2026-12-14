package com.amazon.rabbit.android.robot.robotvehiclecontroller;

import com.amazon.lastmile.vehicletelemetryservice.models.VehicleLocation;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleLocationResult.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/robot/robotvehiclecontroller/VehicleLocationResult;", "", CommunicationMetricFailedReason.SUCCESS, "Failure", "Lcom/amazon/rabbit/android/robot/robotvehiclecontroller/VehicleLocationResult$Failure;", "Lcom/amazon/rabbit/android/robot/robotvehiclecontroller/VehicleLocationResult$Success;", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface VehicleLocationResult {

    /* JADX INFO: compiled from: VehicleLocationResult.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/robot/robotvehiclecontroller/VehicleLocationResult$Failure;", "Lcom/amazon/rabbit/android/robot/robotvehiclecontroller/VehicleLocationResult;", "reason", "Lcom/amazon/rabbit/android/robot/robotvehiclecontroller/FailureReason;", "<init>", "(Lcom/amazon/rabbit/android/robot/robotvehiclecontroller/FailureReason;)V", "getReason", "()Lcom/amazon/rabbit/android/robot/robotvehiclecontroller/FailureReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failure implements VehicleLocationResult {
        private final FailureReason reason;

        public Failure(FailureReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public static /* synthetic */ Failure copy$default(Failure failure, FailureReason failureReason, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                failureReason = failure.reason;
            }
            return failure.copy(failureReason);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FailureReason getReason() {
            return this.reason;
        }

        public final Failure copy(FailureReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Failure(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failure) && this.reason == ((Failure) other).reason;
        }

        public final FailureReason getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Failure(reason=" + this.reason + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: VehicleLocationResult.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/robot/robotvehiclecontroller/VehicleLocationResult$Success;", "Lcom/amazon/rabbit/android/robot/robotvehiclecontroller/VehicleLocationResult;", "vehicleLocation", "Lcom/amazon/lastmile/vehicletelemetryservice/models/VehicleLocation;", "<init>", "(Lcom/amazon/lastmile/vehicletelemetryservice/models/VehicleLocation;)V", "getVehicleLocation", "()Lcom/amazon/lastmile/vehicletelemetryservice/models/VehicleLocation;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success implements VehicleLocationResult {
        private final VehicleLocation vehicleLocation;

        public Success(VehicleLocation vehicleLocation) {
            Intrinsics.checkNotNullParameter(vehicleLocation, "vehicleLocation");
            this.vehicleLocation = vehicleLocation;
        }

        public static /* synthetic */ Success copy$default(Success success, VehicleLocation vehicleLocation, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                vehicleLocation = success.vehicleLocation;
            }
            return success.copy(vehicleLocation);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VehicleLocation getVehicleLocation() {
            return this.vehicleLocation;
        }

        public final Success copy(VehicleLocation vehicleLocation) {
            Intrinsics.checkNotNullParameter(vehicleLocation, "vehicleLocation");
            return new Success(vehicleLocation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.vehicleLocation, ((Success) other).vehicleLocation);
        }

        public final VehicleLocation getVehicleLocation() {
            return this.vehicleLocation;
        }

        public int hashCode() {
            return this.vehicleLocation.hashCode();
        }

        public String toString() {
            return "Success(vehicleLocation=" + this.vehicleLocation + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }
}
