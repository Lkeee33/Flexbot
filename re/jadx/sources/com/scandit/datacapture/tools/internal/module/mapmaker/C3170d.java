package com.scandit.datacapture.tools.internal.module.mapmaker;

import java.io.Serializable;

/* JADX INFO: renamed from: com.scandit.datacapture.tools.internal.module.mapmaker.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3170d extends AbstractC3171e implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3170d f7607a = new C3170d();

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.AbstractC3171e
    public final int a(Object obj) {
        return System.identityHashCode(obj);
    }

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.AbstractC3171e
    public final boolean a(Object obj, Object obj2) {
        return false;
    }
}
