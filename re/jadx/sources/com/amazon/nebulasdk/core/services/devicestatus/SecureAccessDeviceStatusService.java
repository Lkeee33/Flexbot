package com.amazon.nebulasdk.core.services.devicestatus;

import com.amazon.nebulasdk.gateways.model.DeviceStatus;
import com.amazon.nebulasdk.gateways.model.DeviceStatusActionSource;
import com.amazon.nebulasdk.operationmanagers.AccessPointOperationInput;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SecureAccessDeviceStatusService.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J<\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000eJ\u001e\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0012\u001a\u00020\u0007H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/core/services/devicestatus/SecureAccessDeviceStatusService;", "", "getStatus", "Lcom/amazon/nebulasdk/core/services/devicestatus/DeviceStatusResult;", "setOfTRLists", "", "", "", "actionSource", "Lcom/amazon/nebulasdk/gateways/model/DeviceStatusActionSource;", "operationInput", "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput;", "useCache", "", "(Ljava/util/Set;Lcom/amazon/nebulasdk/gateways/model/DeviceStatusActionSource;Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCachedStatus", "Lcom/amazon/nebulasdk/gateways/model/DeviceStatus;", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SecureAccessDeviceStatusService {

    /* JADX INFO: compiled from: SecureAccessDeviceStatusService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getStatus$default(SecureAccessDeviceStatusService secureAccessDeviceStatusService, Set set, DeviceStatusActionSource deviceStatusActionSource, AccessPointOperationInput accessPointOperationInput, boolean z2, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getStatus");
        }
        if ((i2 & 8) != 0) {
            z2 = true;
        }
        return secureAccessDeviceStatusService.getStatus(set, deviceStatusActionSource, accessPointOperationInput, z2, continuation);
    }

    DeviceStatus getCachedStatus(List<String> trIds, String accessPointId);

    Object getStatus(Set<? extends List<String>> set, DeviceStatusActionSource deviceStatusActionSource, AccessPointOperationInput accessPointOperationInput, boolean z2, Continuation<? super DeviceStatusResult> continuation);
}
