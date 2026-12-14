package com.amazon.rabbit.unifiedautoassign.workflowmanagerbric;

import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkflowManagerEventsListener.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H&J\u001e\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H&J\u001e\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H&J\u001e\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H&J(\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/unifiedautoassign/workflowmanagerbric/WorkflowManagerEventsListener;", "", "onWaitForRoute", "", HistoryManagerImpl.INPUT_KEY, "Lcom/google/gson/JsonElement;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lkotlinx/coroutines/CancellableContinuation;", "onRouteReady", "onPresentOffer", "onBlocked", "onAWFFetch", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WorkflowManagerEventsListener {
    void onAWFFetch(JsonElement input, CoroutineScope coroutineScope, CancellableContinuation<? super JsonElement> callback);

    void onBlocked(JsonElement input, CancellableContinuation<? super JsonElement> callback);

    void onPresentOffer(JsonElement input, CancellableContinuation<? super JsonElement> callback);

    void onRouteReady(JsonElement input, CancellableContinuation<? super JsonElement> callback);

    void onWaitForRoute(JsonElement input, CancellableContinuation<? super JsonElement> callback);
}
