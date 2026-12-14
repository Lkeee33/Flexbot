package org.jetbrains.kotlinx.multik.api;

import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Engine.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class EngineKt {
    public static final Map<EngineType, Engine> enginesProvider() {
        ServiceLoader serviceLoaderLoad = ServiceLoader.load(Engine.class);
        Intrinsics.checkNotNullExpressionValue(serviceLoaderLoad, "load(...)");
        List list = CollectionsKt___CollectionsKt.toList(serviceLoaderLoad);
        if (list.isEmpty()) {
            throw new IllegalStateException("Fail to find engine. Consider to add one of the following dependencies: \n - multik-default\n - multik-kotlin\n - multik-openblas");
        }
        List list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AesCmacKeyManager$$ExternalSyntheticLambda0.m(list2, 10, 16));
        Iterator it = list2.iterator();
        if (!it.hasNext()) {
            return new ConcurrentHashMap(linkedHashMap);
        }
        ((Engine) it.next()).getType();
        throw null;
    }
}
