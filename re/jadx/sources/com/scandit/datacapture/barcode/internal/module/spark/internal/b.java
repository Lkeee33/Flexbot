package com.scandit.datacapture.barcode.internal.module.spark.internal;

import java.util.ArrayList;
import kotlin.properties.Delegates;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes19.dex */
public final class b implements x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ KProperty[] f5205c = {com.scandit.datacapture.barcode.ar.ui.annotations.a.a(b.class, "value", "getValue()Ljava/lang/Object;", 0)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f5206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5207b;

    public b(Object obj) {
        Delegates delegates = Delegates.INSTANCE;
        this.f5206a = new a(obj, this);
        this.f5207b = new ArrayList();
    }

    @Override // com.scandit.datacapture.barcode.internal.module.spark.internal.x
    public final void a(Object obj) {
        this.f5206a.setValue(this, f5205c[0], obj);
    }
}
