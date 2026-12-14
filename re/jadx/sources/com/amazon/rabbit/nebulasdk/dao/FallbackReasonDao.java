package com.amazon.rabbit.nebulasdk.dao;

import com.amazon.rabbit.nebulasdk.dao.model.NebulaFallbackReason;
import com.amazon.rabbit.nebulasdk.dao.model.NebulaLocation;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FallbackReasonDao.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H¦@¢\u0006\u0004\b\b\u0010\tJ \u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00032\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H¦@¢\u0006\u0004\b\u0011\u0010\tJ\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/nebulasdk/dao/FallbackReasonDao;", "", "insertFallbackReason", "Lkotlin/Result;", "", "fallbackReasonList", "", "Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaFallbackReason;", "insertFallbackReason-gIAlu-s", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFallbackReasonForLocation", "location", "Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocation;", "getFallbackReasonForLocation-gIAlu-s", "(Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeFallbackReasonForLocations", "locationList", "removeFallbackReasonForLocations-gIAlu-s", "clear", "clear-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nebula-data-layer-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FallbackReasonDao {
    /* JADX INFO: renamed from: clear-IoAF18A, reason: not valid java name */
    Object mo19297clearIoAF18A(Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: getFallbackReasonForLocation-gIAlu-s, reason: not valid java name */
    Object mo19298getFallbackReasonForLocationgIAlus(NebulaLocation nebulaLocation, Continuation<? super Result<NebulaFallbackReason>> continuation);

    /* JADX INFO: renamed from: insertFallbackReason-gIAlu-s, reason: not valid java name */
    Object mo19299insertFallbackReasongIAlus(List<NebulaFallbackReason> list, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: removeFallbackReasonForLocations-gIAlu-s, reason: not valid java name */
    Object mo19300removeFallbackReasonForLocationsgIAlus(List<NebulaLocation> list, Continuation<? super Result<Unit>> continuation);
}
