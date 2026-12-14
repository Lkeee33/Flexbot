package com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator;

import com.swmansion.gesturehandler.core.HoverGestureHandler$$ExternalSyntheticLambda0;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public abstract class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f4321a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ExecutorService f4322b = Executors.newSingleThreadExecutor();

    public static void a() {
        f4322b.execute(new O$$ExternalSyntheticLambda1());
    }

    public static void a(final int i2) {
        f4322b.execute(new Runnable() { // from class: com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator.O$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                O.b(i2);
            }
        });
    }

    public static void a(LinkedHashMap items) {
        Intrinsics.checkNotNullParameter(items, "items");
        f4322b.execute(new HoverGestureHandler$$ExternalSyntheticLambda0(items, 2));
    }

    public static final void a(Map items) {
        Intrinsics.checkNotNullParameter(items, "$items");
        LinkedHashMap linkedHashMap = f4321a;
        linkedHashMap.clear();
        linkedHashMap.putAll(items);
    }

    public static final void b() {
        f4321a.clear();
    }

    public static final void b(int i2) {
        com.scandit.datacapture.barcode.internal.module.count.ui.status.e eVar;
        Integer num;
        for (Map.Entry entry : f4321a.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            com.scandit.datacapture.barcode.internal.module.count.ui.status.b bVar = (com.scandit.datacapture.barcode.internal.module.count.ui.status.b) entry.getValue();
            if ((bVar instanceof com.scandit.datacapture.barcode.internal.module.count.ui.status.e) && (num = (eVar = (com.scandit.datacapture.barcode.internal.module.count.ui.status.e) bVar).f4678b) != null && num.intValue() == i2) {
                f4321a.put(Integer.valueOf(iIntValue), new com.scandit.datacapture.barcode.internal.module.count.ui.status.e(eVar.f4677a, null));
            }
        }
    }

    public static Map c() throws ExecutionException, InterruptedException {
        Object obj = f4322b.submit(new O$$ExternalSyntheticLambda4()).get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (Map) obj;
    }

    public static final Map d() {
        return MapsKt__MapsKt.toMap(f4321a);
    }

    public static boolean e() throws ExecutionException, InterruptedException {
        Object obj = f4322b.submit(new O$$ExternalSyntheticLambda2()).get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return ((Boolean) obj).booleanValue();
    }

    public static final Boolean f() {
        return Boolean.valueOf(!f4321a.isEmpty());
    }
}
