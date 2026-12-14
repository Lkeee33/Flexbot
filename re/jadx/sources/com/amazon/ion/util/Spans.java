package com.amazon.ion.util;

import com.amazon.ion.Span;
import com.amazon.ion.SpanProvider;
import com.amazon.ion.facet.Faceted;
import com.amazon.ion.facet.Facets;

/* JADX INFO: loaded from: classes24.dex */
public final class Spans {
    public static Span currentSpan(Object obj) {
        SpanProvider spanProvider = (SpanProvider) Facets.asFacet(SpanProvider.class, obj);
        if (spanProvider == null) {
            return null;
        }
        return spanProvider.currentSpan();
    }

    public static <T> T currentSpan(Class<T> cls, Object obj) {
        return (T) Facets.asFacet((Class) cls, (Faceted) currentSpan(obj));
    }
}
