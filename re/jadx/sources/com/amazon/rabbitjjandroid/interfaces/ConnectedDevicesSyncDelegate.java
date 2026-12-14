package com.amazon.rabbitjjandroid.interfaces;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ConnectedDevicesSyncDelegate.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J@\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesSyncDelegate;", "", "syncPackageScanInfo", "Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesSyncResult;", OptionalModuleUtils.BARCODE, "", "scanEventType", "Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesScanEventType;", "source", "Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesDeliveryEventSource;", "substopId", "stopId", "validateCurrentStop", "", "(Ljava/lang/String;Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesScanEventType;Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesDeliveryEventSource;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ConnectedDevicesSyncDelegate {

    /* JADX INFO: compiled from: ConnectedDevicesSyncDelegate.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object syncPackageScanInfo$default(ConnectedDevicesSyncDelegate connectedDevicesSyncDelegate, String str, ConnectedDevicesScanEventType connectedDevicesScanEventType, ConnectedDevicesDeliveryEventSource connectedDevicesDeliveryEventSource, String str2, String str3, boolean z2, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: syncPackageScanInfo");
        }
        if ((i2 & 32) != 0) {
            z2 = false;
        }
        return connectedDevicesSyncDelegate.syncPackageScanInfo(str, connectedDevicesScanEventType, connectedDevicesDeliveryEventSource, str2, str3, z2, continuation);
    }

    Object syncPackageScanInfo(String str, ConnectedDevicesScanEventType connectedDevicesScanEventType, ConnectedDevicesDeliveryEventSource connectedDevicesDeliveryEventSource, String str2, String str3, boolean z2, Continuation<? super ConnectedDevicesSyncResult> continuation);
}
