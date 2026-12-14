package com.amazon.rabbit.android.securedelivery.performsecuredeliverylockaction;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PerformSecureDeliveryLockActionInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverylockaction/PerformSecureDeliveryLockActionCommand;", "", "<init>", "()V", "GarageFoundConfirmed", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverylockaction/PerformSecureDeliveryLockActionCommand$GarageFoundConfirmed;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PerformSecureDeliveryLockActionCommand {

    /* JADX INFO: compiled from: PerformSecureDeliveryLockActionInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverylockaction/PerformSecureDeliveryLockActionCommand$GarageFoundConfirmed;", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverylockaction/PerformSecureDeliveryLockActionCommand;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GarageFoundConfirmed extends PerformSecureDeliveryLockActionCommand {
        public static final GarageFoundConfirmed INSTANCE = new GarageFoundConfirmed();

        private GarageFoundConfirmed() {
            super(null);
        }
    }

    private PerformSecureDeliveryLockActionCommand() {
    }

    public /* synthetic */ PerformSecureDeliveryLockActionCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
