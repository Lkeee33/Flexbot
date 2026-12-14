package com.amazon.ion.impl;

import com.amazon.ion.facet.Faceted;

/* JADX INFO: loaded from: classes24.dex */
abstract class DowncastingFaceted implements Faceted {
    @Override // com.amazon.ion.facet.Faceted
    public final <T> T asFacet(Class<T> cls) {
        if (cls.isInstance(this)) {
            return cls.cast(this);
        }
        return null;
    }
}
