package com.scandit.datacapture.tools.internal.module.mapmaker;

import java.util.Iterator;

/* JADX INFO: renamed from: com.scandit.datacapture.tools.internal.module.mapmaker.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3182p extends AbstractC3183q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N f7624a;

    public C3182p(N n2) {
        this.f7624a = n2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f7624a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f7624a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f7624a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C3181o(this.f7624a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        return this.f7624a.remove(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f7624a.size();
    }
}
