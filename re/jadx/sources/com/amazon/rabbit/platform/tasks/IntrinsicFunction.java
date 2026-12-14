package com.amazon.rabbit.platform.tasks;

import com.amazon.rabbit.asl.interpreter.JsonPathParameterParser;
import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IntrinsicFunction.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H¦@¢\u0006\u0002\u0010\u0006J$\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/IntrinsicFunction;", "Lcom/amazon/rabbit/platform/tasks/ParameterizedIntrinsicFunction;", "invoke", "Lcom/google/gson/JsonElement;", "arguments", "", "([Lcom/google/gson/JsonElement;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parameterParser", "Lcom/amazon/rabbit/asl/interpreter/JsonPathParameterParser;", "([Lcom/google/gson/JsonElement;Lcom/amazon/rabbit/asl/interpreter/JsonPathParameterParser;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IntrinsicFunction extends ParameterizedIntrinsicFunction {

    /* JADX INFO: compiled from: IntrinsicFunction.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Object invoke(IntrinsicFunction intrinsicFunction, JsonElement[] jsonElementArr, JsonPathParameterParser jsonPathParameterParser, Continuation<? super JsonElement> continuation) {
            return IntrinsicFunction.super.invoke(jsonElementArr, jsonPathParameterParser, continuation);
        }
    }

    static /* synthetic */ Object invoke$suspendImpl(IntrinsicFunction intrinsicFunction, JsonElement[] jsonElementArr, JsonPathParameterParser jsonPathParameterParser, Continuation<? super JsonElement> continuation) {
        return intrinsicFunction.invoke(jsonElementArr, continuation);
    }

    @Override // com.amazon.rabbit.platform.tasks.ParameterizedIntrinsicFunction
    default Object invoke(JsonElement[] jsonElementArr, JsonPathParameterParser jsonPathParameterParser, Continuation<? super JsonElement> continuation) {
        return invoke$suspendImpl(this, jsonElementArr, jsonPathParameterParser, continuation);
    }

    Object invoke(JsonElement[] jsonElementArr, Continuation<? super JsonElement> continuation);
}
