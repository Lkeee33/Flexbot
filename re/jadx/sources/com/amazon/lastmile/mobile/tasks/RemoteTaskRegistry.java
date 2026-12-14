package com.amazon.lastmile.mobile.tasks;

import com.amazon.mobile.attestation.AttestationMetricFlag;
import com.amazon.rabbit.platform.aspects.AspectsInterpreter;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: RemoteTaskRegistry.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J4\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\rH¦@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/tasks/RemoteTaskRegistry;", "", "register", "", "definition", "Lcom/amazon/lastmile/mobile/tasks/TaskDefinition;", "getTask", AspectsInterpreter.RUNTIME_RESOURCE, "", "executeRemoteTask", "Lkotlin/Result;", "contextId", AttestationMetricFlag.FLOW, "Lkotlinx/coroutines/flow/Flow;", "executeRemoteTask-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RemoteTaskRegistry {
    /* JADX INFO: renamed from: executeRemoteTask-BWLJW6A, reason: not valid java name */
    Object mo13590executeRemoteTaskBWLJW6A(String str, String str2, Flow<? extends Object> flow, Continuation<? super Result<? extends Object>> continuation);

    TaskDefinition getTask(String arn);

    void register(TaskDefinition definition);
}
