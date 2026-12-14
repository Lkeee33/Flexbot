package com.fasterxml.jackson.databind.util;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.geostudiogam.model.AccessAttributeData$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.JavaType;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes5.dex */
public class TypeKey {
    protected Class<?> _class;
    protected int _hashCode;
    protected boolean _isTyped;
    protected JavaType _type;

    public TypeKey() {
    }

    public TypeKey(JavaType javaType, boolean z2) {
        this._type = javaType;
        this._class = null;
        this._isTyped = z2;
        this._hashCode = z2 ? typedHash(javaType) : untypedHash(javaType);
    }

    public TypeKey(Class<?> cls, boolean z2) {
        this._class = cls;
        this._type = null;
        this._isTyped = z2;
        this._hashCode = z2 ? typedHash(cls) : untypedHash(cls);
    }

    public static final int typedHash(JavaType javaType) {
        return javaType.hashCode() - 2;
    }

    public static final int typedHash(Class<?> cls) {
        return cls.getName().hashCode() + 1;
    }

    public static final int untypedHash(JavaType javaType) {
        return javaType.hashCode() - 1;
    }

    public static final int untypedHash(Class<?> cls) {
        return cls.getName().hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != getClass()) {
            return false;
        }
        TypeKey typeKey = (TypeKey) obj;
        if (typeKey._isTyped != this._isTyped) {
            return false;
        }
        Class<?> cls = this._class;
        if (cls != null) {
            return typeKey._class == cls;
        }
        return this._type.equals(typeKey._type);
    }

    public Class<?> getRawType() {
        return this._class;
    }

    public JavaType getType() {
        return this._type;
    }

    public final int hashCode() {
        return this._hashCode;
    }

    public boolean isTyped() {
        return this._isTyped;
    }

    public final String toString() {
        if (this._class != null) {
            StringBuilder sb = new StringBuilder("{class: ");
            AccessAttributeData$$ExternalSyntheticOutline0.m(this._class, sb, ", typed? ");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this._isTyped, VectorFormat.DEFAULT_SUFFIX);
        }
        StringBuilder sb2 = new StringBuilder("{type: ");
        sb2.append(this._type);
        sb2.append(", typed? ");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb2, this._isTyped, VectorFormat.DEFAULT_SUFFIX);
    }
}
