package com.amazon.rabbit.platform.tasks;

import com.amazon.rabbit.platform.scope.Scope;
import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Task.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/Task;", "", "execute", "Lcom/google/gson/JsonElement;", HistoryManagerImpl.INPUT_KEY, "scope", "Lcom/amazon/rabbit/platform/scope/Scope;", "(Lcom/google/gson/JsonElement;Lcom/amazon/rabbit/platform/scope/Scope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Task {

    /* JADX INFO: compiled from: Task.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static JsonElement execute(Task task, JsonElement input) {
            Intrinsics.checkNotNullParameter(input, "input");
            return Task.super.execute(input);
        }

        @Deprecated
        public static Object execute(Task task, JsonElement jsonElement, Scope scope, Continuation<? super JsonElement> continuation) {
            return Task.super.execute(jsonElement, scope, continuation);
        }
    }

    static /* synthetic */ Object execute$suspendImpl(Task task, JsonElement jsonElement, Scope scope, Continuation<? super JsonElement> continuation) {
        return task.execute(jsonElement);
    }

    default JsonElement execute(JsonElement input) {
        Intrinsics.checkNotNullParameter(input, "input");
        throw new NotImplementedError(0);
    }

    default Object execute(JsonElement jsonElement, Scope scope, Continuation<? super JsonElement> continuation) {
        return execute$suspendImpl(this, jsonElement, scope, continuation);
    }
}
