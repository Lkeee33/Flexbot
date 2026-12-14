package com.scandit.datacapture.core.internal.sdk.data;

import com.scandit.datacapture.core.internal.module.gl.e;
import com.scandit.datacapture.core.internal.module.gl.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class DisposableResource<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f7014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f7015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f7017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f7018e;

    public DisposableResource(e factory, f tearDown) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(tearDown, "tearDown");
        this.f7014a = factory;
        this.f7015b = tearDown;
        this.f7018e = new Object();
    }

    public final a start() {
        synchronized (this.f7018e) {
            try {
                int i2 = this.f7016c + 1;
                this.f7016c = i2;
                if (i2 == 1) {
                    this.f7017d = this.f7014a.invoke();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return new a(this);
    }
}
