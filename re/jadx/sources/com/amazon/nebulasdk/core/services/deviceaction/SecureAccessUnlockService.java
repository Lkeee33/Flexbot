package com.amazon.nebulasdk.core.services.deviceaction;

import com.amazon.nebulasdk.operationmanagers.AccessPointOperationInput;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SecureAccessUnlockService.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/core/services/deviceaction/SecureAccessUnlockService;", "", "unlock", "Lcom/amazon/nebulasdk/core/services/deviceaction/UnlockResult;", "operationInput", "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput$SecureAccess;", "uniqueIds", "", "", "amazonAccessExitElapsedTime", "", "amazonAccessIngressPoint", "(Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput$SecureAccess;Ljava/util/List;Ljava/lang/Long;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SecureAccessUnlockService {
    Object unlock(AccessPointOperationInput.SecureAccess secureAccess, List<String> list, Long l2, String str, Continuation<? super UnlockResult> continuation);
}
