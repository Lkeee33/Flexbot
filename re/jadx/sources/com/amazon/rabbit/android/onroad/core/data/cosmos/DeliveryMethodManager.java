package com.amazon.rabbit.android.onroad.core.data.cosmos;

import androidx.annotation.NonNull;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.onroad.core.securedelivery.DeliveryMethod;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public interface DeliveryMethodManager {
    void cacheLocationAccessType(String str, Map<String, String> map);

    void clearDeliveryMethod(Stop stop);

    DeliveryMethod getCachedDeliveryMethod(@NonNull Stop stop);

    @NonNull
    default DeliveryMethod getCachedDeliveryMethodForLhyStop(@NonNull com.amazon.rabbit.lasthundredyards.models.Stop stop) {
        return DeliveryMethod.STANDARD;
    }

    DeliveryMethod getDefaultDeliveryMethod(Stop stop);

    DeliveryMethod getDeliveryMethod(Stop stop);

    DeliveryMethod getNavigationDeliveryMethod(Stop stop, DeliveryMethod deliveryMethod);

    boolean isCurrentDeliveryMethod(DeliveryMethod deliveryMethod);

    boolean isDeliveryMethodNull();

    void setDefaultAccessType(Stop stop, Map<String, String> map);

    void setDeliveryMethod(Stop stop, DeliveryMethod deliveryMethod);
}
