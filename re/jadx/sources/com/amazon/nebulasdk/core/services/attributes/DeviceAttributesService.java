package com.amazon.nebulasdk.core.services.attributes;

import com.amazon.nebulasdk.core.SecureAccessCategory;
import com.amazon.nebulasdk.gateways.model.Location;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DeviceAttributesService.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/core/services/attributes/DeviceAttributesService;", "", "getForLocation", "Lcom/amazon/nebulasdk/core/services/attributes/DeviceAttributesResult;", "location", "Lcom/amazon/nebulasdk/gateways/model/Location;", "(Lcom/amazon/nebulasdk/gateways/model/Location;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getListForLocation", "Lcom/amazon/nebulasdk/core/services/attributes/DeviceAttributesListResult;", "category", "Lcom/amazon/nebulasdk/core/SecureAccessCategory;", "(Lcom/amazon/nebulasdk/gateways/model/Location;Lcom/amazon/nebulasdk/core/SecureAccessCategory;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeviceAttributesService {
    Object getForLocation(Location location, Continuation<? super DeviceAttributesResult> continuation);

    Object getListForLocation(Location location, SecureAccessCategory secureAccessCategory, Continuation<? super DeviceAttributesListResult> continuation);
}
