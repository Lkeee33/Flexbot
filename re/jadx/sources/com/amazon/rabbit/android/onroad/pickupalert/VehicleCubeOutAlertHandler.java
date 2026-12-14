package com.amazon.rabbit.android.onroad.pickupalert;

import com.amazon.rabbit.android.onroad.pickupalertconfirmation.CubeOutAlertContract;
import kotlin.Metadata;

/* JADX INFO: compiled from: VehicleCubeOutAlertHandler.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pickupalert/VehicleCubeOutAlertHandler;", "", "supportedPickupAlertType", "Lcom/amazon/rabbit/android/onroad/pickupalert/PickupAlertType;", "getSupportedPickupAlertType", "()Lcom/amazon/rabbit/android/onroad/pickupalert/PickupAlertType;", "handleAlert", "", "alertData", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertContract;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface VehicleCubeOutAlertHandler {
    PickupAlertType getSupportedPickupAlertType();

    boolean handleAlert(CubeOutAlertContract alertData);
}
