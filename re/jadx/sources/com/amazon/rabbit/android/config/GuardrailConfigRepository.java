package com.amazon.rabbit.android.config;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: GuardrailConfigRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H¦@¢\u0006\u0002\u0010\u0004J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H¦@¢\u0006\u0002\u0010\u0004¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/config/GuardrailConfigRepository;", "", "publishConfigRequest", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startConfigUpdates", "getConfig", "Lkotlinx/coroutines/flow/Flow;", "", "getConfigSavedTimeStamp", "", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GuardrailConfigRepository {
    Object getConfig(Continuation<? super Flow<String>> continuation);

    Object getConfigSavedTimeStamp(Continuation<? super Flow<Long>> continuation);

    Object publishConfigRequest(Continuation<? super Unit> continuation);

    Object startConfigUpdates(Continuation<? super Unit> continuation);
}
