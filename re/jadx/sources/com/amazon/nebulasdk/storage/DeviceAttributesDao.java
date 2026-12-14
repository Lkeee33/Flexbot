package com.amazon.nebulasdk.storage;

import androidx.annotation.CheckResult;
import com.amazon.nebulasdk.gateways.model.DeviceAttributes;
import com.amazon.nebulasdk.gateways.model.Location;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DeviceAttributesDao.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\f\b`\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H§@¢\u0006\u0004\b\b\u0010\tJ2\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000eH§@¢\u0006\u0004\b\u0010\u0010\u0011J$\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00032\u0006\u0010\u000b\u001a\u00020\fH§@¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u000fH§@¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H§@¢\u0006\u0004\b\u001a\u0010\t¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/storage/DeviceAttributesDao;", "", "insertDeviceAttributesList", "Lkotlin/Result;", "", "deviceAttributesList", "", "Lcom/amazon/nebulasdk/gateways/model/DeviceAttributes;", "insertDeviceAttributesList-gIAlu-s", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDeviceAttributes", "location", "Lcom/amazon/nebulasdk/gateways/model/Location;", "attributesMap", "", "", "updateDeviceAttributes-0E7RQCE", "(Lcom/amazon/nebulasdk/gateways/model/Location;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDeviceAttributesListForLocation", "getDeviceAttributesListForLocation-gIAlu-s", "(Lcom/amazon/nebulasdk/gateways/model/Location;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDeviceAttributesListForAccessPointId", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "getDeviceAttributesListForAccessPointId-0E7RQCE", "(Lcom/amazon/nebulasdk/gateways/model/Location;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeDeviceAttributesList", "removeDeviceAttributesList-gIAlu-s", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeviceAttributesDao {
    @CheckResult
    /* JADX INFO: renamed from: getDeviceAttributesListForAccessPointId-0E7RQCE, reason: not valid java name */
    Object mo15909getDeviceAttributesListForAccessPointId0E7RQCE(Location location, String str, Continuation<? super Result<DeviceAttributes>> continuation);

    @CheckResult
    /* JADX INFO: renamed from: getDeviceAttributesListForLocation-gIAlu-s, reason: not valid java name */
    Object mo15910getDeviceAttributesListForLocationgIAlus(Location location, Continuation<? super Result<? extends List<DeviceAttributes>>> continuation);

    @CheckResult
    /* JADX INFO: renamed from: insertDeviceAttributesList-gIAlu-s, reason: not valid java name */
    Object mo15911insertDeviceAttributesListgIAlus(List<DeviceAttributes> list, Continuation<? super Result<Unit>> continuation);

    @CheckResult
    /* JADX INFO: renamed from: removeDeviceAttributesList-gIAlu-s, reason: not valid java name */
    Object mo15912removeDeviceAttributesListgIAlus(List<DeviceAttributes> list, Continuation<? super Result<Unit>> continuation);

    @CheckResult
    /* JADX INFO: renamed from: updateDeviceAttributes-0E7RQCE, reason: not valid java name */
    Object mo15913updateDeviceAttributes0E7RQCE(Location location, Map<String, String> map, Continuation<? super Result<Unit>> continuation);
}
