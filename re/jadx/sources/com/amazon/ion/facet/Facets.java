package com.amazon.ion.facet;

/* JADX INFO: loaded from: classes24.dex */
public class Facets {
    public static <T> T asFacet(Class<T> cls, Faceted faceted) {
        if (faceted == null) {
            return null;
        }
        return (T) faceted.asFacet(cls);
    }

    public static <T> T asFacet(Class<T> cls, Object obj) {
        if (obj instanceof Faceted) {
            return (T) ((Faceted) obj).asFacet(cls);
        }
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        return null;
    }

    public static <T> T assumeFacet(Class<T> cls, Faceted faceted) {
        T t2;
        if (faceted == null || (t2 = (T) faceted.asFacet(cls)) == null) {
            throw new UnsupportedFacetException(cls, faceted);
        }
        return t2;
    }

    public static <T> T assumeFacet(Class<T> cls, Object obj) {
        if (obj instanceof Faceted) {
            T t2 = (T) ((Faceted) obj).asFacet(cls);
            if (t2 != null) {
                return t2;
            }
        } else if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        throw new UnsupportedFacetException(cls, obj);
    }
}
