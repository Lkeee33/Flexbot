package com.amazon.rabbit.android.securedelivery.performproximitycheck;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.alert.notification.RabbitNotificationType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformProximityCheckInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand;", "", "<init>", "()V", "CreateChecks", "StartChecks", "DisplayNotification", "VerifyPreCheckReady", "ProximityInRange", "StopChecks", "RemoveChecks", "Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand$CreateChecks;", "Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand$DisplayNotification;", "Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand$ProximityInRange;", "Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand$RemoveChecks;", "Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand$StartChecks;", "Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand$StopChecks;", "Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand$VerifyPreCheckReady;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PerformProximityCheckCommand {

    /* JADX INFO: compiled from: PerformProximityCheckInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand$CreateChecks;", "Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CreateChecks extends PerformProximityCheckCommand {
        public static final CreateChecks INSTANCE = new CreateChecks();

        private CreateChecks() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PerformProximityCheckInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand$DisplayNotification;", "Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand;", "notificationType", "Lcom/amazon/rabbit/android/presentation/alert/notification/RabbitNotificationType;", "<init>", "(Lcom/amazon/rabbit/android/presentation/alert/notification/RabbitNotificationType;)V", "getNotificationType", "()Lcom/amazon/rabbit/android/presentation/alert/notification/RabbitNotificationType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayNotification extends PerformProximityCheckCommand {
        private final RabbitNotificationType notificationType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayNotification(RabbitNotificationType notificationType) {
            super(null);
            Intrinsics.checkNotNullParameter(notificationType, "notificationType");
            this.notificationType = notificationType;
        }

        public static /* synthetic */ DisplayNotification copy$default(DisplayNotification displayNotification, RabbitNotificationType rabbitNotificationType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                rabbitNotificationType = displayNotification.notificationType;
            }
            return displayNotification.copy(rabbitNotificationType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RabbitNotificationType getNotificationType() {
            return this.notificationType;
        }

        public final DisplayNotification copy(RabbitNotificationType notificationType) {
            Intrinsics.checkNotNullParameter(notificationType, "notificationType");
            return new DisplayNotification(notificationType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayNotification) && this.notificationType == ((DisplayNotification) other).notificationType;
        }

        public final RabbitNotificationType getNotificationType() {
            return this.notificationType;
        }

        public int hashCode() {
            return this.notificationType.hashCode();
        }

        public String toString() {
            return "DisplayNotification(notificationType=" + this.notificationType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PerformProximityCheckInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand$ProximityInRange;", "Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ProximityInRange extends PerformProximityCheckCommand {
        public static final ProximityInRange INSTANCE = new ProximityInRange();

        private ProximityInRange() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PerformProximityCheckInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand$RemoveChecks;", "Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RemoveChecks extends PerformProximityCheckCommand {
        public static final RemoveChecks INSTANCE = new RemoveChecks();

        private RemoveChecks() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PerformProximityCheckInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand$StartChecks;", "Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StartChecks extends PerformProximityCheckCommand {
        public static final StartChecks INSTANCE = new StartChecks();

        private StartChecks() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PerformProximityCheckInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand$StopChecks;", "Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StopChecks extends PerformProximityCheckCommand {
        public static final StopChecks INSTANCE = new StopChecks();

        private StopChecks() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PerformProximityCheckInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand$VerifyPreCheckReady;", "Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckCommand;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class VerifyPreCheckReady extends PerformProximityCheckCommand {
        public static final VerifyPreCheckReady INSTANCE = new VerifyPreCheckReady();

        private VerifyPreCheckReady() {
            super(null);
        }
    }

    private PerformProximityCheckCommand() {
    }

    public /* synthetic */ PerformProximityCheckCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
