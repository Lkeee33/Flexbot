package com.amazon.rabbit.platform.tasks;

import com.amazon.rabbit.asl.interpreter.JsonPathParameterParser;
import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IntrinsicFunction.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/ParameterizedIntrinsicFunction;", "", "invoke", "Lcom/google/gson/JsonElement;", "arguments", "", "parameterParser", "Lcom/amazon/rabbit/asl/interpreter/JsonPathParameterParser;", "([Lcom/google/gson/JsonElement;Lcom/amazon/rabbit/asl/interpreter/JsonPathParameterParser;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ParameterizedIntrinsicFunction {
    Object invoke(JsonElement[] jsonElementArr, JsonPathParameterParser jsonPathParameterParser, Continuation<? super JsonElement> continuation);
}
