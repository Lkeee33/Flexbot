package io.ktor.utils.io.utils;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* JADX INFO: compiled from: Atomic.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class AtomicKt {
    public static final int getIOIntProperty(String name, int i2) {
        String property;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            property = System.getProperty("io.ktor.utils.io." + name);
        } catch (SecurityException unused) {
            property = null;
        }
        return (property == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(property)) == null) ? i2 : intOrNull.intValue();
    }

    public static final /* synthetic */ <Owner> AtomicLongFieldUpdater<Owner> longUpdater(KProperty1<Owner, Long> p2) {
        Intrinsics.checkNotNullParameter(p2, "p");
        Intrinsics.reifiedOperationMarker(4, "Owner");
        AtomicLongFieldUpdater<Owner> atomicLongFieldUpdaterNewUpdater = AtomicLongFieldUpdater.newUpdater(Object.class, p2.getName());
        Intrinsics.checkNotNullExpressionValue(atomicLongFieldUpdaterNewUpdater, "newUpdater(Owner::class.java, p.name)");
        return atomicLongFieldUpdaterNewUpdater;
    }
}
