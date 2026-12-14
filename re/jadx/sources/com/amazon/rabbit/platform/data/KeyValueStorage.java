package com.amazon.rabbit.platform.data;

import com.google.gson.JsonElement;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: KeyValueStorage.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001JF\u0010\u0002\u001a\"\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\"\u0010\u000e\u001a\u00020\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H¦@¢\u0006\u0002\u0010\u0010J\u001c\u0010\u0011\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nH¦@¢\u0006\u0002\u0010\u0012J\b\u0010\u0013\u001a\u00020\bH&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/data/KeyValueStorage;", "", "getData", "Lkotlin/Pair;", "", "", "Lcom/google/gson/JsonElement;", "Lkotlinx/coroutines/flow/Flow;", "", "keys", "", "asFlow", "", "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putData", "data", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeData", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface KeyValueStorage {

    /* JADX INFO: compiled from: KeyValueStorage.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getData$default(KeyValueStorage keyValueStorage, List list, boolean z2, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getData");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        return keyValueStorage.getData(list, z2, continuation);
    }

    void close();

    Object getData(List<String> list, boolean z2, Continuation<? super Pair<? extends Map<String, ? extends JsonElement>, ? extends Flow<Unit>>> continuation);

    Object putData(Map<String, ? extends JsonElement> map, Continuation<? super Unit> continuation);

    Object removeData(List<String> list, Continuation<? super Unit> continuation);
}
