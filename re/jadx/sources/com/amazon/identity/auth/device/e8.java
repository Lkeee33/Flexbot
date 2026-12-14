package com.amazon.identity.auth.device;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class e8 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final xc f1533a;

    public e8(String str) {
        this.f1533a = new xc(Executors.newCachedThreadPool(new f8(str)));
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f1533a.execute(runnable);
    }
}
