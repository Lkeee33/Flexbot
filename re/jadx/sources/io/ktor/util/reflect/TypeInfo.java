package io.ktor.util.reflect;

import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: Type.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class TypeInfo {
    public final KType kotlinType;
    public final Type reifiedType;
    public final KClass<?> type;

    public TypeInfo(Type reifiedType, KClass type, KType kType) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reifiedType, "reifiedType");
        this.type = type;
        this.reifiedType = reifiedType;
        this.kotlinType = kType;
    }

    public static TypeInfo copy$default(TypeInfo typeInfo, KClass type, Type reifiedType, KType kType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            type = typeInfo.type;
        }
        if ((i2 & 2) != 0) {
            reifiedType = typeInfo.reifiedType;
        }
        if ((i2 & 4) != 0) {
            kType = typeInfo.kotlinType;
        }
        typeInfo.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reifiedType, "reifiedType");
        return new TypeInfo(reifiedType, type, kType);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TypeInfo)) {
            return false;
        }
        TypeInfo typeInfo = (TypeInfo) obj;
        return Intrinsics.areEqual(this.type, typeInfo.type) && Intrinsics.areEqual(this.reifiedType, typeInfo.reifiedType) && Intrinsics.areEqual(this.kotlinType, typeInfo.kotlinType);
    }

    public final int hashCode() {
        int iHashCode = (this.reifiedType.hashCode() + (this.type.hashCode() * 31)) * 31;
        KType kType = this.kotlinType;
        return iHashCode + (kType == null ? 0 : kType.hashCode());
    }

    public final String toString() {
        return "TypeInfo(type=" + this.type + ", reifiedType=" + this.reifiedType + ", kotlinType=" + this.kotlinType + ')';
    }
}
