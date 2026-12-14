package com.amazon.nebulasdk.storage;

import androidx.annotation.CheckResult;
import com.amazon.nebulasdk.gateways.model.FallbackReason;
import com.amazon.nebulasdk.gateways.model.Location;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FallbackReasonDao.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H§@¢\u0006\u0004\b\b\u0010\tJ \u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00032\u0006\u0010\u000b\u001a\u00020\fH§@¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H§@¢\u0006\u0004\b\u0011\u0010\t¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/storage/FallbackReasonDao;", "", "insertFallbackReason", "Lkotlin/Result;", "", "fallbackReasonList", "", "Lcom/amazon/nebulasdk/gateways/model/FallbackReason;", "insertFallbackReason-gIAlu-s", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFallbackReasonForLocation", "location", "Lcom/amazon/nebulasdk/gateways/model/Location;", "getFallbackReasonForLocation-gIAlu-s", "(Lcom/amazon/nebulasdk/gateways/model/Location;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeFallbackReasonForLocations", "locationList", "removeFallbackReasonForLocations-gIAlu-s", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FallbackReasonDao {
    @CheckResult
    /* JADX INFO: renamed from: getFallbackReasonForLocation-gIAlu-s, reason: not valid java name */
    Object mo15920getFallbackReasonForLocationgIAlus(Location location, Continuation<? super Result<FallbackReason>> continuation);

    @CheckResult
    /* JADX INFO: renamed from: insertFallbackReason-gIAlu-s, reason: not valid java name */
    Object mo15921insertFallbackReasongIAlus(List<FallbackReason> list, Continuation<? super Result<Unit>> continuation);

    @CheckResult
    /* JADX INFO: renamed from: removeFallbackReasonForLocations-gIAlu-s, reason: not valid java name */
    Object mo15922removeFallbackReasonForLocationsgIAlus(List<Location> list, Continuation<? super Result<Unit>> continuation);
}
