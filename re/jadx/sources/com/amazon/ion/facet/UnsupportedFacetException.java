package com.amazon.ion.facet;

import com.amazon.geostudiogam.model.AccessAttributeData$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes24.dex */
public class UnsupportedFacetException extends UnsupportedOperationException {
    private static final long serialVersionUID = 1;
    private Class<?> myFacetType;
    private Object mySubject;

    public UnsupportedFacetException(Class<?> cls, Object obj) {
        this.myFacetType = cls;
        this.mySubject = obj;
    }

    public Class<?> getFacetType() {
        return this.myFacetType;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder("Facet ");
        AccessAttributeData$$ExternalSyntheticOutline0.m(this.myFacetType, sb, " is not supported by ");
        sb.append(this.mySubject);
        return sb.toString();
    }

    public Object getSubject() {
        return this.mySubject;
    }
}
