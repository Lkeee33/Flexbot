package com.amazon.rabbit.nebulasdk.dao;

import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.nebulasdk.dao.model.NebulaDeviceAttributes;
import com.amazon.rabbit.nebulasdk.dao.model.NebulaLocation;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DeviceAttributesDao.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H¦@¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\f\u0010\rJ$\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00032\u0006\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0004\b\u0011\u0010\u0012J(\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015H¦@¢\u0006\u0004\b\u0016\u0010\u0017J$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H¦@¢\u0006\u0004\b\u0019\u0010\tJ\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/nebulasdk/dao/DeviceAttributesDao;", "", "insertDeviceAttributesList", "Lkotlin/Result;", "", "deviceAttributesList", "", "Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaDeviceAttributes;", "insertDeviceAttributesList-gIAlu-s", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDeviceAttributes", MadsConstants.JSON_DEVICE_ATTRIBUTES, "updateDeviceAttributes-gIAlu-s", "(Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaDeviceAttributes;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDeviceAttributesListForLocation", "location", "Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocation;", "getDeviceAttributesListForLocation-gIAlu-s", "(Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDeviceAttributesListForAccessPointId", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "getDeviceAttributesListForAccessPointId-0E7RQCE", "(Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocation;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeDeviceAttributesList", "removeDeviceAttributesList-gIAlu-s", "clear", "clear-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nebula-data-layer-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeviceAttributesDao {
    /* JADX INFO: renamed from: clear-IoAF18A, reason: not valid java name */
    Object mo19282clearIoAF18A(Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: getDeviceAttributesListForAccessPointId-0E7RQCE, reason: not valid java name */
    Object mo19283getDeviceAttributesListForAccessPointId0E7RQCE(NebulaLocation nebulaLocation, String str, Continuation<? super Result<NebulaDeviceAttributes>> continuation);

    /* JADX INFO: renamed from: getDeviceAttributesListForLocation-gIAlu-s, reason: not valid java name */
    Object mo19284getDeviceAttributesListForLocationgIAlus(NebulaLocation nebulaLocation, Continuation<? super Result<? extends List<NebulaDeviceAttributes>>> continuation);

    /* JADX INFO: renamed from: insertDeviceAttributesList-gIAlu-s, reason: not valid java name */
    Object mo19285insertDeviceAttributesListgIAlus(List<NebulaDeviceAttributes> list, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: removeDeviceAttributesList-gIAlu-s, reason: not valid java name */
    Object mo19286removeDeviceAttributesListgIAlus(List<NebulaDeviceAttributes> list, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: updateDeviceAttributes-gIAlu-s, reason: not valid java name */
    Object mo19287updateDeviceAttributesgIAlus(NebulaDeviceAttributes nebulaDeviceAttributes, Continuation<? super Result<Unit>> continuation);
}
