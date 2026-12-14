package com.amazon.nebulasdk.core.services.citibox;

import com.amazon.nebulasdk.operationmanagers.AccessPointOperationInput;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SecureAccessCitiboxPayloadService.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/core/services/citibox/SecureAccessCitiboxPayloadService;", "", "requestCitiboxPayload", "Lcom/amazon/nebulasdk/core/services/citibox/CitiboxPayloadResult;", "operationInput", "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput$SecureAccess;", "uniqueIds", "", "", "(Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput$SecureAccess;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SecureAccessCitiboxPayloadService {
    Object requestCitiboxPayload(AccessPointOperationInput.SecureAccess secureAccess, List<String> list, Continuation<? super CitiboxPayloadResult> continuation);
}
