package com.scandit.datacapture.tools.internal.module.mapmaker;

import java.util.Map;

/* JADX INFO: renamed from: com.scandit.datacapture.tools.internal.module.mapmaker.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public abstract class AbstractC3167a implements Map.Entry {
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        M m2 = (M) this;
        sb.append(m2.f7589a);
        sb.append("=");
        sb.append(m2.f7590b);
        return sb.toString();
    }
}
