package com.google.inject.name;

import com.google.common.base.Preconditions;
import com.google.inject.internal.Annotations;
import java.io.Serializable;
import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes15.dex */
public final class NamedImpl implements Named, Serializable {
    private static final long serialVersionUID = 0;
    public final String value;

    public NamedImpl(String str) {
        this.value = (String) Preconditions.checkNotNull(str, "name");
    }

    @Override // java.lang.annotation.Annotation
    public final Class<? extends Annotation> annotationType() {
        return Named.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (!(obj instanceof Named)) {
            return false;
        }
        return this.value.equals(((NamedImpl) ((Named) obj)).value);
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return this.value.hashCode() ^ 1335633679;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@" + Named.class.getName() + '(' + Annotations.memberValueString("value", this.value) + ')';
    }
}
