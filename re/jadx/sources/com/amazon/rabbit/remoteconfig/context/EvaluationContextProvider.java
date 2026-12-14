package com.amazon.rabbit.remoteconfig.context;

import com.amazon.rabbit.remoteconfig.model.EvaluationContext;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: EvaluationContextProvider.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/context/EvaluationContextProvider;", "", "get", "Lcom/amazon/rabbit/remoteconfig/model/EvaluationContext;", "observe", "Lkotlinx/coroutines/flow/StateFlow;", "update", "", "appconfig-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EvaluationContextProvider {

    /* JADX INFO: compiled from: EvaluationContextProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void update(EvaluationContextProvider evaluationContextProvider) {
            EvaluationContextProvider.super.update();
        }
    }

    EvaluationContext get();

    StateFlow<EvaluationContext> observe();

    default void update() {
    }
}
