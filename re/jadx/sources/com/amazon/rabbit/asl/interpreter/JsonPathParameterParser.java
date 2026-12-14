package com.amazon.rabbit.asl.interpreter;

import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: JsonPath.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0006\"\u00020\u0003H¦@¢\u0006\u0002\u0010\u0007J.\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0006\"\u00020\bH¦@¢\u0006\u0002\u0010\tJL\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u000b0\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0006\"\u00020\bH¦@¢\u0006\u0002\u0010\u000eJ,\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0006\"\u00020\bH¦@¢\u0006\u0002\u0010\tJ,\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0006\"\u00020\bH¦@¢\u0006\u0002\u0010\u0012¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/asl/interpreter/JsonPathParameterParser;", "", "processParameters", "Lcom/google/gson/JsonElement;", "parameters", "context", "", "(Lcom/google/gson/JsonElement;[Lcom/google/gson/JsonElement;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/amazon/rabbit/asl/interpreter/Interpreter$Context;", "(Lcom/google/gson/JsonElement;[Lcom/amazon/rabbit/asl/interpreter/Interpreter$Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Pair;", "Lkotlinx/coroutines/flow/Flow;", "asFlow", "", "(Lcom/google/gson/JsonElement;Z[Lcom/amazon/rabbit/asl/interpreter/Interpreter$Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getValue", "value", "", "(Ljava/lang/String;[Lcom/amazon/rabbit/asl/interpreter/Interpreter$Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface JsonPathParameterParser {
    Object getValue(JsonElement jsonElement, Interpreter.Context[] contextArr, Continuation<? super JsonElement> continuation);

    Object getValue(String str, Interpreter.Context[] contextArr, Continuation<? super JsonElement> continuation);

    Object processParameters(JsonElement jsonElement, boolean z2, Interpreter.Context[] contextArr, Continuation<? super Pair<? extends JsonElement, ? extends Flow<? extends JsonElement>>> continuation);

    Object processParameters(JsonElement jsonElement, Interpreter.Context[] contextArr, Continuation<? super JsonElement> continuation);

    Object processParameters(JsonElement jsonElement, JsonElement[] jsonElementArr, Continuation<? super JsonElement> continuation);
}
