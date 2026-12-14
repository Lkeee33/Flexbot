package com.fasterxml.jackson.databind.jsontype;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.geostudiogam.model.AccessAttributeData$$ExternalSyntheticOutline0;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public final class NamedType implements Serializable {
    private static final long serialVersionUID = 1;
    protected final Class<?> _class;
    protected final int _hashCode;
    protected String _name;

    public NamedType(Class<?> cls) {
        this(cls, null);
    }

    public NamedType(Class<?> cls, String str) {
        this._class = cls;
        this._hashCode = cls.getName().hashCode();
        setName(str);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && obj.getClass() == NamedType.class && this._class == ((NamedType) obj)._class;
    }

    public String getName() {
        return this._name;
    }

    public Class<?> getType() {
        return this._class;
    }

    public boolean hasName() {
        return this._name != null;
    }

    public int hashCode() {
        return this._hashCode;
    }

    public void setName(String str) {
        if (str == null || str.length() == 0) {
            str = null;
        }
        this._name = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[NamedType, class ");
        AccessAttributeData$$ExternalSyntheticOutline0.m(this._class, sb, ", name: ");
        return G$$ExternalSyntheticOutline0.m(sb, this._name == null ? "null" : G$$ExternalSyntheticOutline0.m(new StringBuilder("'"), this._name, "'"), "]");
    }
}
