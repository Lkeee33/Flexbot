package com.amazon.rabbit.android.data.device;

import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.amazon.rabbit.android.startup.UpdateConditionsTaskHandlerInteractor;
import kotlin.Metadata;

/* JADX INFO: compiled from: OdcsGateway.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/device/OdcsGateway;", "", "registerGCMRegistrationId", "", "gcmRegistrationId", "", "makeCurrentDeviceActive", UpdateConditionsTaskHandlerInteractor.IS_CURRENT_DEVICE_ACTIVE, "deregisterDeviceForUser", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OdcsGateway {
    boolean deregisterDeviceForUser() throws NetworkFailureException, OdcsGatewayException;

    boolean isCurrentDeviceActive() throws NetworkFailureException, OdcsGatewayException;

    boolean makeCurrentDeviceActive() throws NetworkFailureException, OdcsGatewayException;

    boolean registerGCMRegistrationId(String gcmRegistrationId) throws NetworkFailureException, OdcsGatewayException;
}
