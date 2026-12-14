package com.scandit.datacapture.barcode.internal.module.spark.internal;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends ObservableProperty {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f5204a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Object obj, b bVar) {
        super(obj);
        this.f5204a = bVar;
    }

    @Override // kotlin.properties.ObservableProperty
    public final void afterChange(KProperty property, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(property, "property");
        if (Intrinsics.areEqual(obj2, obj)) {
            return;
        }
        b bVar = this.f5204a;
        Iterator it = bVar.f5207b.iterator();
        while (it.hasNext()) {
            ((x) it.next()).a(bVar.f5206a.getValue(bVar, b.f5205c[0]));
        }
    }
}
