package com.amazon.rabbit.android.securedelivery.utils;

import com.amazon.accesscommontypes.constants.FallbackDeliveryTypes;
import com.amazon.nebulasdk.gateways.model.DeviceAttributes;
import com.amazon.rabbit.android.log.RLog;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceAttributesExtensions.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\u0016\u0010\u0003\u001a\u00020\u0004*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\"\u0016\u0010\u0007\u001a\n \b*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"getFallbackDeliveryTypes", "Lcom/amazon/accesscommontypes/constants/FallbackDeliveryTypes;", "Lcom/amazon/nebulasdk/gateways/model/DeviceAttributes;", "supportsOfflineMode", "", "", "", "TAG", "kotlin.jvm.PlatformType", "RabbitAndroidSecureDelivery_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DeviceAttributesHelper {
    private static final String TAG = "DeviceAttributes";

    public static final FallbackDeliveryTypes getFallbackDeliveryTypes(DeviceAttributes deviceAttributes) {
        if (deviceAttributes == null || !deviceAttributes.attributesMap.containsKey("FALLBACK_DELIVERY")) {
            RLog.i(TAG, "Fallback is empty or null, defaulting to STANDARD");
            return FallbackDeliveryTypes.STANDARD;
        }
        String str = deviceAttributes.attributesMap.get("FALLBACK_DELIVERY");
        if (str == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String str2 = str;
        try {
            return FallbackDeliveryTypes.valueOf(str2);
        } catch (IllegalArgumentException e2) {
            RLog.e(TAG, "Unknown string [" + str2 + "] for enum value, defaulting to STANDARD", e2);
            return FallbackDeliveryTypes.STANDARD;
        }
    }

    public static final boolean supportsOfflineMode(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        String str = map.get("SUPPORTS_UNCONNECTED_DELIVERY");
        return str == null || str.length() == 0 || Boolean.parseBoolean(str);
    }
}
