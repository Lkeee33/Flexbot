package com.amazon.safeguard.enforcement.config;

import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SafeguardConfigStorage.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\b¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/enforcement/config/SafeguardConfigStorage;", "", CorrelationIdMetricsHelper.ATTRIBUTE_SAVE, "", "config", "Lcom/amazon/safeguard/enforcement/config/SafeguardConfig;", "(Lcom/amazon/safeguard/enforcement/config/SafeguardConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getConfig", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "safeguard-config-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SafeguardConfigStorage {
    Object clear(Continuation<? super Unit> continuation);

    Object getConfig(Continuation<? super SafeguardConfig> continuation);

    Object save(SafeguardConfig safeguardConfig, Continuation<? super Unit> continuation);
}
