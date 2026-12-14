package com.amazon.nebulasdk.operationmanagers;

import androidx.annotation.WorkerThread;
import com.amazon.nebulasdk.core.SecureAccessCategory;
import com.amazon.nebulasdk.gateways.model.DeviceAttributes;
import com.amazon.nebulasdk.gateways.model.FallbackReason;
import com.amazon.nebulasdk.gateways.model.Location;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: OperationManager.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0007J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH'J$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0007¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/operationmanagers/OperationManager;", "", "getDeviceAttributesForLocation", "Lcom/amazon/nebulasdk/gateways/model/DeviceAttributes;", "location", "Lcom/amazon/nebulasdk/gateways/model/Location;", "getDeviceAttributesForLocationAsync", "(Lcom/amazon/nebulasdk/gateways/model/Location;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDeviceAttributesListForLocation", "", "category", "Lcom/amazon/nebulasdk/core/SecureAccessCategory;", "getDeviceAttributesListForLocationAsync", "(Lcom/amazon/nebulasdk/gateways/model/Location;Lcom/amazon/nebulasdk/core/SecureAccessCategory;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFallbackReasonForLocation", "Lcom/amazon/nebulasdk/gateways/model/FallbackReason;", "getFallbackReasonForLocationAsync", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OperationManager {

    /* JADX INFO: compiled from: OperationManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Object getDeviceAttributesForLocationAsync(OperationManager operationManager, Location location, Continuation<? super DeviceAttributes> continuation) {
            return OperationManager.super.getDeviceAttributesForLocationAsync(location, continuation);
        }

        @Deprecated
        public static Object getDeviceAttributesListForLocationAsync(OperationManager operationManager, Location location, SecureAccessCategory secureAccessCategory, Continuation<? super List<DeviceAttributes>> continuation) {
            return OperationManager.super.getDeviceAttributesListForLocationAsync(location, secureAccessCategory, continuation);
        }

        @Deprecated
        public static Object getFallbackReasonForLocationAsync(OperationManager operationManager, Location location, Continuation<? super FallbackReason> continuation) {
            return OperationManager.super.getFallbackReasonForLocationAsync(location, continuation);
        }
    }

    static /* synthetic */ Object getDeviceAttributesForLocationAsync$suspendImpl(OperationManager operationManager, Location location, Continuation<? super DeviceAttributes> continuation) {
        return operationManager.getDeviceAttributesForLocation(location);
    }

    static /* synthetic */ Object getDeviceAttributesListForLocationAsync$suspendImpl(OperationManager operationManager, Location location, SecureAccessCategory secureAccessCategory, Continuation<? super List<DeviceAttributes>> continuation) {
        return operationManager.getDeviceAttributesListForLocation(location, secureAccessCategory);
    }

    static /* synthetic */ Object getFallbackReasonForLocationAsync$suspendImpl(OperationManager operationManager, Location location, Continuation<? super FallbackReason> continuation) {
        return operationManager.getFallbackReasonForLocation(location);
    }

    @Deprecated
    @WorkerThread
    DeviceAttributes getDeviceAttributesForLocation(Location location);

    default Object getDeviceAttributesForLocationAsync(Location location, Continuation<? super DeviceAttributes> continuation) {
        return getDeviceAttributesForLocationAsync$suspendImpl(this, location, continuation);
    }

    @Deprecated
    @WorkerThread
    List<DeviceAttributes> getDeviceAttributesListForLocation(Location location, SecureAccessCategory category);

    default Object getDeviceAttributesListForLocationAsync(Location location, SecureAccessCategory secureAccessCategory, Continuation<? super List<DeviceAttributes>> continuation) {
        return getDeviceAttributesListForLocationAsync$suspendImpl(this, location, secureAccessCategory, continuation);
    }

    @Deprecated
    @WorkerThread
    FallbackReason getFallbackReasonForLocation(Location location);

    default Object getFallbackReasonForLocationAsync(Location location, Continuation<? super FallbackReason> continuation) {
        return getFallbackReasonForLocationAsync$suspendImpl(this, location, continuation);
    }
}
