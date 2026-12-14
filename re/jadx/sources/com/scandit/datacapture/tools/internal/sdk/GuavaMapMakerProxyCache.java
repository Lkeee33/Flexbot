package com.scandit.datacapture.tools.internal.sdk;

import com.scandit.datacapture.tools.internal.module.mapmaker.C3172f;
import com.scandit.datacapture.tools.internal.module.mapmaker.C3173g;
import com.scandit.datacapture.tools.internal.module.mapmaker.C3184s;
import com.scandit.datacapture.tools.internal.module.mapmaker.D;
import com.scandit.datacapture.tools.internal.module.mapmaker.G;
import com.scandit.datacapture.tools.internal.module.mapmaker.N;
import com.scandit.datacapture.tools.internal.module.mapmaker.P;
import com.scandit.datacapture.tools.internal.module.mapmaker.S;
import com.scandit.datacapture.tools.internal.module.mapmaker.t;
import com.scandit.datacapture.tools.internal.module.mapmaker.u;
import com.scandit.datacapture.tools.internal.module.mapmaker.v;
import com.scandit.datacapture.tools.internal.module.mapmaker.y;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/tools/internal/sdk/GuavaMapMakerProxyCache;", "", "<init>", "()V", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class GuavaMapMakerProxyCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f7639a = new LinkedHashMap();

    public GuavaMapMakerProxyCache() {
        new LinkedHashMap();
    }

    private static N a() {
        N n2;
        C3172f c3172f = new C3172f();
        t tVar = u.f7633b;
        t tVar2 = c3172f.f7608a;
        S.a(tVar2 == null, "Key strength was already set to %s", tVar2);
        c3172f.f7608a = tVar;
        t tVar3 = c3172f.f7609b;
        S.a(tVar3 == null, "Value strength was already set to %s", tVar3);
        c3172f.f7609b = tVar;
        C3173g c3173g = N.f7592j;
        t tVar4 = c3172f.f7608a;
        C3184s c3184s = u.f7632a;
        if (((u) P.a(tVar4, c3184s)) == c3184s && ((u) P.a(c3172f.f7609b, c3184s)) == c3184s) {
            n2 = new N(c3172f, v.f7635a);
        } else if (((u) P.a(c3172f.f7608a, c3184s)) == c3184s && ((u) P.a(c3172f.f7609b, c3184s)) == tVar) {
            n2 = new N(c3172f, y.f7637a);
        } else if (((u) P.a(c3172f.f7608a, c3184s)) == tVar && ((u) P.a(c3172f.f7609b, c3184s)) == c3184s) {
            n2 = new N(c3172f, D.f7581a);
        } else {
            if (((u) P.a(c3172f.f7608a, c3184s)) != tVar || ((u) P.a(c3172f.f7609b, c3184s)) != tVar) {
                throw new AssertionError();
            }
            n2 = new N(c3172f, G.f7584a);
        }
        Intrinsics.checkNotNullExpressionValue(n2, "makeMap(...)");
        return n2;
    }

    public final synchronized ConcurrentMap a(KClass kClass) {
        Object objA;
        try {
            LinkedHashMap linkedHashMap = this.f7639a;
            objA = linkedHashMap.get(kClass);
            if (objA == null) {
                objA = a();
                linkedHashMap.put(kClass, objA);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (ConcurrentMap) objA;
    }

    public final Object getOrPut(KClass keyClass, Object key, Function0 defaultValue) {
        Object objPutIfAbsent;
        Intrinsics.checkNotNullParameter(keyClass, "keyClass");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        ConcurrentMap concurrentMapA = a(keyClass);
        Object objInvoke = concurrentMapA.get(key);
        if (objInvoke == null && (objPutIfAbsent = concurrentMapA.putIfAbsent(key, (objInvoke = defaultValue.invoke()))) != null) {
            objInvoke = objPutIfAbsent;
        }
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type V of com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache.getOrPut");
        return objInvoke;
    }

    public final void put(KClass keyClass, Object key, Object value) {
        Intrinsics.checkNotNullParameter(keyClass, "keyClass");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        a(keyClass).put(key, value);
    }

    public final Object require(KClass keyClass, Object key) {
        Intrinsics.checkNotNullParameter(keyClass, "keyClass");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = a(keyClass).get(key);
        if (obj != null) {
            return obj;
        }
        throw new IllegalArgumentException("Cache for class " + keyClass + " contains no key " + key);
    }
}
