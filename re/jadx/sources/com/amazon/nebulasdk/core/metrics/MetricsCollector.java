package com.amazon.nebulasdk.core.metrics;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.nebulasdk.core.context.OperationContext;
import com.amazon.nebulasdk.core.result.NebulaResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MetricsCollector.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u0002H\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ,\u0010\n\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u0002H\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ,\u0010\r\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u0002H\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ,\u0010\u0010\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u0002H\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0012J,\u0010\u0013\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u0002H\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0015J,\u0010\u0016\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u0002H\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0017H¦@¢\u0006\u0002\u0010\u0018¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/core/metrics/MetricsCollector;", "", "recordUnlock", "", ExifInterface.GPS_DIRECTION_TRUE, "result", "Lcom/amazon/nebulasdk/core/result/NebulaResult;", "operationContext", "Lcom/amazon/nebulasdk/core/context/OperationContext$Unlock;", "(Lcom/amazon/nebulasdk/core/result/NebulaResult;Lcom/amazon/nebulasdk/core/context/OperationContext$Unlock;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordLock", "Lcom/amazon/nebulasdk/core/context/OperationContext$Lock;", "(Lcom/amazon/nebulasdk/core/result/NebulaResult;Lcom/amazon/nebulasdk/core/context/OperationContext$Lock;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordEndAccess", "Lcom/amazon/nebulasdk/core/context/OperationContext$EndAccess;", "(Lcom/amazon/nebulasdk/core/result/NebulaResult;Lcom/amazon/nebulasdk/core/context/OperationContext$EndAccess;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordPrecheck", "Lcom/amazon/nebulasdk/core/context/OperationContext$Precheck;", "(Lcom/amazon/nebulasdk/core/result/NebulaResult;Lcom/amazon/nebulasdk/core/context/OperationContext$Precheck;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordImageDownload", "Lcom/amazon/nebulasdk/core/context/OperationContext$ImageDownload;", "(Lcom/amazon/nebulasdk/core/result/NebulaResult;Lcom/amazon/nebulasdk/core/context/OperationContext$ImageDownload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordCitiboxPayloadSync", "Lcom/amazon/nebulasdk/core/context/OperationContext$CitiboxPayloadSync;", "(Lcom/amazon/nebulasdk/core/result/NebulaResult;Lcom/amazon/nebulasdk/core/context/OperationContext$CitiboxPayloadSync;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MetricsCollector {
    <T> Object recordCitiboxPayloadSync(NebulaResult<? extends T> nebulaResult, OperationContext.CitiboxPayloadSync citiboxPayloadSync, Continuation<? super Unit> continuation);

    <T> Object recordEndAccess(NebulaResult<? extends T> nebulaResult, OperationContext.EndAccess endAccess, Continuation<? super Unit> continuation);

    <T> Object recordImageDownload(NebulaResult<? extends T> nebulaResult, OperationContext.ImageDownload imageDownload, Continuation<? super Unit> continuation);

    <T> Object recordLock(NebulaResult<? extends T> nebulaResult, OperationContext.Lock lock, Continuation<? super Unit> continuation);

    <T> Object recordPrecheck(NebulaResult<? extends T> nebulaResult, OperationContext.Precheck precheck, Continuation<? super Unit> continuation);

    <T> Object recordUnlock(NebulaResult<? extends T> nebulaResult, OperationContext.Unlock unlock, Continuation<? super Unit> continuation);
}
