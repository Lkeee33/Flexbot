package com.amazon.rabbit.android.accessinformation.mapper;

import com.amazon.nebulasdk.gateways.model.DeviceAttributes;
import com.amazon.rabbit.lasthundredyards.models.AccessPointAttributes;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceAttributesMapper.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/mapper/DeviceAttributesMapper;", "", "map", "", "Lcom/amazon/rabbit/lasthundredyards/models/AccessPointAttributes;", "deviceAttributesList", "Lcom/amazon/nebulasdk/gateways/model/DeviceAttributes;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeviceAttributesMapper {
    List<AccessPointAttributes> map(List<DeviceAttributes> deviceAttributesList);
}
