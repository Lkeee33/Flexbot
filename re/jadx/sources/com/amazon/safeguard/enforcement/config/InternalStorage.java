package com.amazon.safeguard.enforcement.config;

import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SafeguardConfigStorage.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0004¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/enforcement/config/InternalStorage;", "", "get", "Lcom/amazon/safeguard/enforcement/config/SafeguardConfig;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "set", "", "value", "(Lcom/amazon/safeguard/enforcement/config/SafeguardConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CorrelationIdMetricsHelper.ATTRIBUTE_DELETE, "safeguard-config-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InternalStorage {
    Object delete(Continuation<? super Unit> continuation);

    Object get(Continuation<? super SafeguardConfig> continuation);

    Object set(SafeguardConfig safeguardConfig, Continuation<? super Unit> continuation);
}
