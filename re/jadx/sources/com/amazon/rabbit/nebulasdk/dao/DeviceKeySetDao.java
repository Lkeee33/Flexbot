package com.amazon.rabbit.nebulasdk.dao;

import com.amazon.rabbit.nebulasdk.dao.model.KeySetType;
import com.amazon.rabbit.nebulasdk.dao.model.NebulaDeviceKeySet;
import com.amazon.rabbit.nebulasdk.dao.model.NebulaLocationType;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DeviceKeySetDao.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H¦@¢\u0006\u0004\b\b\u0010\tJ.\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0004\b\u000f\u0010\u0010J,\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00120\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H¦@¢\u0006\u0004\b\u0015\u0010\u0016J,\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0004\b\u0018\u0010\u0010J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/nebulasdk/dao/DeviceKeySetDao;", "", "insertDeviceKeySets", "Lkotlin/Result;", "", "deviceKeySets", "", "Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaDeviceKeySet;", "insertDeviceKeySets-gIAlu-s", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getKeySetForUniqueIdList", "uniqueIdList", "", "keySetType", "Lcom/amazon/rabbit/nebulasdk/dao/model/KeySetType;", "getKeySetForUniqueIdList-0E7RQCE", "(Ljava/util/List;Lcom/amazon/rabbit/nebulasdk/dao/model/KeySetType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDeviceKeyUniqueIdSetByLocationType", "", "locationType", "Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocationType;", "getDeviceKeyUniqueIdSetByLocationType-0E7RQCE", "(Lcom/amazon/rabbit/nebulasdk/dao/model/KeySetType;Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocationType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeDeviceKeySetsForUniqueIds", "removeDeviceKeySetsForUniqueIds-0E7RQCE", "clear", "clear-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nebula-data-layer-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeviceKeySetDao {
    /* JADX INFO: renamed from: clear-IoAF18A, reason: not valid java name */
    Object mo19291clearIoAF18A(Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: getDeviceKeyUniqueIdSetByLocationType-0E7RQCE, reason: not valid java name */
    Object mo19292getDeviceKeyUniqueIdSetByLocationType0E7RQCE(KeySetType keySetType, NebulaLocationType nebulaLocationType, Continuation<? super Result<? extends Set<String>>> continuation);

    /* JADX INFO: renamed from: getKeySetForUniqueIdList-0E7RQCE, reason: not valid java name */
    Object mo19293getKeySetForUniqueIdList0E7RQCE(List<String> list, KeySetType keySetType, Continuation<? super Result<NebulaDeviceKeySet>> continuation);

    /* JADX INFO: renamed from: insertDeviceKeySets-gIAlu-s, reason: not valid java name */
    Object mo19294insertDeviceKeySetsgIAlus(List<NebulaDeviceKeySet> list, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: removeDeviceKeySetsForUniqueIds-0E7RQCE, reason: not valid java name */
    Object mo19295removeDeviceKeySetsForUniqueIds0E7RQCE(List<String> list, KeySetType keySetType, Continuation<? super Result<Unit>> continuation);
}
