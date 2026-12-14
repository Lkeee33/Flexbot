package com.scandit.datacapture.core.internal.module.utils;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f6936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f6937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f6938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f6939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f6940e;

    public h() {
        d onDelayUpdated = d.f6929a;
        Intrinsics.checkNotNullParameter(onDelayUpdated, "onDelayUpdated");
        this.f6936a = onDelayUpdated;
        this.f6937b = new e();
        this.f6938c = new e();
        this.f6939d = new f();
    }

    public final void a() {
        synchronized (this) {
            try {
                e eVar = this.f6937b;
                if (eVar.f6932d) {
                    e eVar2 = this.f6938c;
                    if (eVar2.f6932d) {
                        f fVar = this.f6939d;
                        long j2 = ((long) eVar.f6931c) - ((long) eVar2.f6931c);
                        if (fVar.f6934c) {
                            fVar.f6933b = (0.050000000000000044d * j2) + (fVar.f6933b * 0.95d);
                        } else {
                            fVar.f6933b = j2;
                            fVar.f6934c = true;
                        }
                        long j3 = (long) fVar.f6933b;
                        if (this.f6940e != j3) {
                            this.f6940e = j3;
                            this.f6936a.invoke(Long.valueOf(j3));
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
