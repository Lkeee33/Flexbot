package com.amazon.rabbit.android.securedelivery.data;

import com.amazon.rabbit.android.onroad.core.securedelivery.DeliveryMethod;
import kotlin.Metadata;

/* JADX INFO: compiled from: SecureDeliveryStateMachineDataSource.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/data/GarageSecureDeliveryWorkflowStateMachineDataSynchronizer;", "Lcom/amazon/rabbit/android/securedelivery/data/SecureDeliveryWorkflowStateMachineDataSynchronizer;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GarageSecureDeliveryWorkflowStateMachineDataSynchronizer extends SecureDeliveryWorkflowStateMachineDataSynchronizer {
    public GarageSecureDeliveryWorkflowStateMachineDataSynchronizer() {
        super(DeliveryMethod.GARAGE);
    }
}
