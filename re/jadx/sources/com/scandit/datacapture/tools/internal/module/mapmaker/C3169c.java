package com.scandit.datacapture.tools.internal.module.mapmaker;

import java.io.Serializable;

/* JADX INFO: renamed from: com.scandit.datacapture.tools.internal.module.mapmaker.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3169c extends AbstractC3171e implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3169c f7606a = new C3169c();

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.AbstractC3171e
    public final int a(Object obj) {
        return obj.hashCode();
    }

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.AbstractC3171e
    public final boolean a(Object obj, Object obj2) {
        return obj.equals(obj2);
    }
}
