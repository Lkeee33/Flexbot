package com.scandit.datacapture.tools.internal.module.mapmaker;

import java.util.AbstractSet;
import java.util.Collection;

/* JADX INFO: renamed from: com.scandit.datacapture.tools.internal.module.mapmaker.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public abstract class AbstractC3183q extends AbstractSet {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return N.a((Collection) this).toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        return N.a((Collection) this).toArray(objArr);
    }
}
