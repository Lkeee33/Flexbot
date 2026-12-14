package com.amazon.rabbit.platform.context;

import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import com.amazon.rabbit.platform.scope.Scope;
import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: ResourceProvider.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&Jd\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052&\u0010\u000f\u001a\"\b\u0001\u0012\u0004\u0012\u00020\b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0010H¦@¢\u0006\u0002\u0010\u0012¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/context/ResourceProvider;", "", "createResourceProviderData", "Lcom/amazon/rabbit/platform/context/ResourceProviderData;", "scope", "Lcom/amazon/rabbit/platform/scope/Scope;", "get", "Lkotlin/Pair;", "Lcom/google/gson/JsonElement;", "Lkotlinx/coroutines/flow/Flow;", "", RabbitGeoStudioLaunchContext.PARAM_PATH, "", "asFlow", "", "parameterProcessor", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/String;ZLcom/amazon/rabbit/platform/scope/Scope;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ResourceProvider {
    ResourceProviderData createResourceProviderData(Scope scope);

    Object get(String str, boolean z2, Scope scope, Function2<? super JsonElement, ? super Continuation<? super JsonElement>, ? extends Object> function2, Continuation<? super Pair<? extends JsonElement, ? extends Flow<Unit>>> continuation) throws IllegalArgumentException;
}
