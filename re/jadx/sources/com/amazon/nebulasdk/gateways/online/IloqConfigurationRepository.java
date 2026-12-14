package com.amazon.nebulasdk.gateways.online;

import com.amazon.nebulasdk.operationmanagers.AccessPointOperationInput;
import com.amazon.nebulasdk.operationmanagers.IloqAccessPointConfiguration;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IloqConfigurationRepository.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH¦@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/gateways/online/IloqConfigurationRepository;", "", "requestIloqConfiguration", "Lkotlin/Result;", "Lcom/amazon/nebulasdk/operationmanagers/IloqAccessPointConfiguration;", "operationInput", "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput$SecureAccess;", "uniqueIds", "", "", "requestIloqConfiguration-0E7RQCE", "(Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput$SecureAccess;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IloqConfigurationRepository {
    /* JADX INFO: renamed from: requestIloqConfiguration-0E7RQCE, reason: not valid java name */
    Object mo15892requestIloqConfiguration0E7RQCE(AccessPointOperationInput.SecureAccess secureAccess, List<String> list, Continuation<? super Result<IloqAccessPointConfiguration>> continuation);
}
