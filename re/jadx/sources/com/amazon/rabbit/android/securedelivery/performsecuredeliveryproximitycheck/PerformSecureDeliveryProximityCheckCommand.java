package com.amazon.rabbit.android.securedelivery.performsecuredeliveryproximitycheck;

import com.amazon.ags.ProximityTypes;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformSecureDeliveryProximityCheckInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckCommand;", "", "<init>", "()V", "Succeed", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckCommand$Succeed;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PerformSecureDeliveryProximityCheckCommand {

    /* JADX INFO: compiled from: PerformSecureDeliveryProximityCheckInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckCommand$Succeed;", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckCommand;", "proximityType", "Lcom/amazon/ags/ProximityTypes;", "<init>", "(Lcom/amazon/ags/ProximityTypes;)V", "getProximityType", "()Lcom/amazon/ags/ProximityTypes;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Succeed extends PerformSecureDeliveryProximityCheckCommand {
        private final ProximityTypes proximityType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Succeed(ProximityTypes proximityType) {
            super(null);
            Intrinsics.checkNotNullParameter(proximityType, "proximityType");
            this.proximityType = proximityType;
        }

        public static /* synthetic */ Succeed copy$default(Succeed succeed, ProximityTypes proximityTypes, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                proximityTypes = succeed.proximityType;
            }
            return succeed.copy(proximityTypes);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProximityTypes getProximityType() {
            return this.proximityType;
        }

        public final Succeed copy(ProximityTypes proximityType) {
            Intrinsics.checkNotNullParameter(proximityType, "proximityType");
            return new Succeed(proximityType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Succeed) && this.proximityType == ((Succeed) other).proximityType;
        }

        public final ProximityTypes getProximityType() {
            return this.proximityType;
        }

        public int hashCode() {
            return this.proximityType.hashCode();
        }

        public String toString() {
            return "Succeed(proximityType=" + this.proximityType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private PerformSecureDeliveryProximityCheckCommand() {
    }

    public /* synthetic */ PerformSecureDeliveryProximityCheckCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
