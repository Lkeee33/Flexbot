package com.scandit.datacapture.core.internal.sdk.data;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class a implements Subscription {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f7020a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DisposableResource f7021b;

    public a(DisposableResource disposableResource) {
        this.f7021b = disposableResource;
    }

    public final void dispose() {
        if (this.f7020a.compareAndSet(false, true)) {
            Object obj = this.f7021b.f7018e;
            DisposableResource disposableResource = this.f7021b;
            synchronized (obj) {
                try {
                    disposableResource.f7016c--;
                    if (disposableResource.f7016c == 0) {
                        Object obj2 = disposableResource.f7017d;
                        if (obj2 != null) {
                            disposableResource.f7015b.invoke(obj2);
                        }
                        disposableResource.f7017d = null;
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void use(Function1 action) {
        Object obj;
        Intrinsics.checkNotNullParameter(action, "action");
        if (this.f7020a.get()) {
            return;
        }
        Object obj2 = this.f7021b.f7018e;
        DisposableResource disposableResource = this.f7021b;
        synchronized (obj2) {
            try {
                if (!this.f7020a.get() && (obj = disposableResource.f7017d) != null) {
                    action.invoke(obj);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
