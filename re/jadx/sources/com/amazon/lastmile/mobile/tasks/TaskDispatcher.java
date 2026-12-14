package com.amazon.lastmile.mobile.tasks;

import com.amazon.rabbit.platform.aspects.AspectsInterpreter;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: TaskDispatcher.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/tasks/TaskDispatcher;", "", "dispatch", AspectsInterpreter.RUNTIME_RESOURCE, "", "contextId", "data", "Lkotlinx/coroutines/flow/Flow;", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface TaskDispatcher {
    Object dispatch(String str, String str2, Flow<? extends Object> flow, Continuation<Object> continuation);
}
