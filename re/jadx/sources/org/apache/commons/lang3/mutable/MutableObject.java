package org.apache.commons.lang3.mutable;

import java.io.Serializable;

/* JADX INFO: loaded from: classes20.dex */
public class MutableObject<T> implements Serializable {
    private static final long serialVersionUID = 86241875189L;
    public Class value;

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (getClass() == obj.getClass()) {
            return this.value.equals(((MutableObject) obj).value);
        }
        return false;
    }

    public final int hashCode() {
        Class cls = this.value;
        if (cls == null) {
            return 0;
        }
        return cls.hashCode();
    }

    public final String toString() {
        Class cls = this.value;
        return cls == null ? "null" : cls.toString();
    }
}
