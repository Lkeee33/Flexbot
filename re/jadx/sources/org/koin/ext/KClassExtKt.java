package org.koin.ext;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: KClassExt.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class KClassExtKt {
    private static final Map<KClass<?>, String> classNames;

    static {
        KoinPlatformTools.INSTANCE.getClass();
        classNames = new ConcurrentHashMap();
    }

    public static final String getFullName(KClass<?> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        String str = classNames.get(kClass);
        return str == null ? saveCache(kClass) : str;
    }

    public static final String saveCache(KClass<?> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        KoinPlatformTools.INSTANCE.getClass();
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        String name = JvmClassMappingKt.getJavaClass((KClass) kClass).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        classNames.put(kClass, name);
        return name;
    }
}
