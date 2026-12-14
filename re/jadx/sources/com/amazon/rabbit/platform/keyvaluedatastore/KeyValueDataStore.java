package com.amazon.rabbit.platform.keyvaluedatastore;

import com.amazon.rabbit.platform.scope.Scope;
import com.google.gson.JsonElement;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: KeyValueDataStore.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0002\u0010\nJ,\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0002\u0010\u000eJ&\u0010\u000f\u001a\u00020\f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0002\u0010\n¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/keyvaluedatastore/KeyValueDataStore;", "", "getData", "", "", "Lcom/google/gson/JsonElement;", "keys", "", "scope", "Lcom/amazon/rabbit/platform/scope/Scope;", "(Ljava/util/List;Lcom/amazon/rabbit/platform/scope/Scope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putData", "", "data", "(Ljava/util/Map;Lcom/amazon/rabbit/platform/scope/Scope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeData", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface KeyValueDataStore {
    Object getData(List<String> list, Scope scope, Continuation<? super Map<String, ? extends JsonElement>> continuation);

    Object putData(Map<String, ? extends JsonElement> map, Scope scope, Continuation<? super Unit> continuation);

    Object removeData(List<String> list, Scope scope, Continuation<? super Unit> continuation);
}
