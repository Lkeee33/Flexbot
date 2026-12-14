package com.amazon.rabbit.android.securedelivery.performsecuredeliveryproximitycheck;

import com.amazon.ags.ProximityTypes;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformSecureDeliveryProximityCheckInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckEvent;", "", "<init>", "()V", "ProximityCheckInRange", "ProximityCheckSucceed", "GestureConfirmed", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckEvent$GestureConfirmed;", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckEvent$ProximityCheckInRange;", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckEvent$ProximityCheckSucceed;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PerformSecureDeliveryProximityCheckEvent {

    /* JADX INFO: compiled from: PerformSecureDeliveryProximityCheckInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckEvent$GestureConfirmed;", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckEvent;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GestureConfirmed extends PerformSecureDeliveryProximityCheckEvent {
        public static final GestureConfirmed INSTANCE = new GestureConfirmed();

        private GestureConfirmed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PerformSecureDeliveryProximityCheckInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckEvent$ProximityCheckInRange;", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckEvent;", "proximityType", "Lcom/amazon/ags/ProximityTypes;", "<init>", "(Lcom/amazon/ags/ProximityTypes;)V", "getProximityType", "()Lcom/amazon/ags/ProximityTypes;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ProximityCheckInRange extends PerformSecureDeliveryProximityCheckEvent {
        private final ProximityTypes proximityType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProximityCheckInRange(ProximityTypes proximityType) {
            super(null);
            Intrinsics.checkNotNullParameter(proximityType, "proximityType");
            this.proximityType = proximityType;
        }

        public static /* synthetic */ ProximityCheckInRange copy$default(ProximityCheckInRange proximityCheckInRange, ProximityTypes proximityTypes, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                proximityTypes = proximityCheckInRange.proximityType;
            }
            return proximityCheckInRange.copy(proximityTypes);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProximityTypes getProximityType() {
            return this.proximityType;
        }

        public final ProximityCheckInRange copy(ProximityTypes proximityType) {
            Intrinsics.checkNotNullParameter(proximityType, "proximityType");
            return new ProximityCheckInRange(proximityType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProximityCheckInRange) && this.proximityType == ((ProximityCheckInRange) other).proximityType;
        }

        public final ProximityTypes getProximityType() {
            return this.proximityType;
        }

        public int hashCode() {
            return this.proximityType.hashCode();
        }

        public String toString() {
            return "ProximityCheckInRange(proximityType=" + this.proximityType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PerformSecureDeliveryProximityCheckInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckEvent$ProximityCheckSucceed;", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckEvent;", "proximityType", "Lcom/amazon/ags/ProximityTypes;", "<init>", "(Lcom/amazon/ags/ProximityTypes;)V", "getProximityType", "()Lcom/amazon/ags/ProximityTypes;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ProximityCheckSucceed extends PerformSecureDeliveryProximityCheckEvent {
        private final ProximityTypes proximityType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProximityCheckSucceed(ProximityTypes proximityType) {
            super(null);
            Intrinsics.checkNotNullParameter(proximityType, "proximityType");
            this.proximityType = proximityType;
        }

        public static /* synthetic */ ProximityCheckSucceed copy$default(ProximityCheckSucceed proximityCheckSucceed, ProximityTypes proximityTypes, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                proximityTypes = proximityCheckSucceed.proximityType;
            }
            return proximityCheckSucceed.copy(proximityTypes);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProximityTypes getProximityType() {
            return this.proximityType;
        }

        public final ProximityCheckSucceed copy(ProximityTypes proximityType) {
            Intrinsics.checkNotNullParameter(proximityType, "proximityType");
            return new ProximityCheckSucceed(proximityType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProximityCheckSucceed) && this.proximityType == ((ProximityCheckSucceed) other).proximityType;
        }

        public final ProximityTypes getProximityType() {
            return this.proximityType;
        }

        public int hashCode() {
            return this.proximityType.hashCode();
        }

        public String toString() {
            return "ProximityCheckSucceed(proximityType=" + this.proximityType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private PerformSecureDeliveryProximityCheckEvent() {
    }

    public /* synthetic */ PerformSecureDeliveryProximityCheckEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
