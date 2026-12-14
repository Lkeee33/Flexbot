package com.scandit.datacapture.tools.internal.module.mapmaker;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.scandit.datacapture.tools.internal.module.mapmaker.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3176j extends AbstractC3178l {
    @Override // java.util.Iterator
    public final Object next() {
        try {
            if (!hasNext()) {
                throw Q.f7605a;
            }
            this.f7622g = this.f7621f;
            a();
            return this.f7622g;
        } catch (Q unused) {
            throw new NoSuchElementException();
        }
    }
}
