package com.amazon.rabbit.android.accessinformation.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.keygatewayservice.constants.AccessPointType;
import com.amazon.nebulasdk.gateways.model.DeviceAttributeFields;
import com.amazon.nebulasdk.gateways.model.DeviceAttributes;
import com.amazon.nebulasdk.utils.AccessPointTypeHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceAttributesExtensions.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u0005*\u00020\u0006H\u0000¢\u0006\u0002\b\u0007J\u0019\u0010\b\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/utils/DeviceAttributesExtensions;", "", "<init>", "()V", "isAccessPointOneClickExit", "", "Lcom/amazon/nebulasdk/gateways/model/DeviceAttributes;", "isAccessPointOneClickExit$RabbitAndroidAccessInformation_release", "isAccessPointOfType", "accessPointType", "Lcom/amazon/keygatewayservice/constants/AccessPointType;", "isAccessPointOfType$RabbitAndroidAccessInformation_release", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeviceAttributesExtensions {
    public static final int $stable = 0;
    public static final DeviceAttributesExtensions INSTANCE = new DeviceAttributesExtensions();

    private DeviceAttributesExtensions() {
    }

    public final boolean isAccessPointOfType$RabbitAndroidAccessInformation_release(DeviceAttributes deviceAttributes, AccessPointType accessPointType) {
        Intrinsics.checkNotNullParameter(deviceAttributes, "<this>");
        Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
        return accessPointType == AccessPointTypeHelper.getAccessPointTypeOrDefault(deviceAttributes.attributesMap.get("ACCESS_POINT_TYPE"));
    }

    public final boolean isAccessPointOneClickExit$RabbitAndroidAccessInformation_release(DeviceAttributes deviceAttributes) {
        Intrinsics.checkNotNullParameter(deviceAttributes, "<this>");
        return Intrinsics.areEqual(deviceAttributes.attributesMap.get("ACCESS_ONE_CLICK_EXIT"), DeviceAttributeFields.ACCESS_ENABLED);
    }
}
