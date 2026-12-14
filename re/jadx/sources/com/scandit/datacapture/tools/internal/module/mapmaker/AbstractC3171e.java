package com.scandit.datacapture.tools.internal.module.mapmaker;

/* JADX INFO: renamed from: com.scandit.datacapture.tools.internal.module.mapmaker.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public abstract class AbstractC3171e {
    public abstract int a(Object obj);

    public abstract boolean a(Object obj, Object obj2);

    public final boolean b(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return a(obj, obj2);
    }
}
