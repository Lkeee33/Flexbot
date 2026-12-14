package com.google.inject;

import com.google.common.base.Preconditions;
import com.google.inject.internal.MoreTypes;
import com.google.inject.util.Types;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;

/* JADX INFO: loaded from: classes15.dex */
public class TypeLiteral<T> {
    public final int hashCode;
    public final Class<? super T> rawType;
    public final Type type;

    public TypeLiteral() {
        Type superclassTypeParameter = getSuperclassTypeParameter(getClass());
        this.type = superclassTypeParameter;
        this.rawType = (Class<? super T>) MoreTypes.getRawType(superclassTypeParameter);
        this.hashCode = superclassTypeParameter.hashCode();
    }

    public TypeLiteral(Type type) {
        Type typeCanonicalize = MoreTypes.canonicalize((Type) Preconditions.checkNotNull(type, "type"));
        this.type = typeCanonicalize;
        this.rawType = (Class<? super T>) MoreTypes.getRawType(typeCanonicalize);
        this.hashCode = typeCanonicalize.hashCode();
    }

    public static TypeLiteral<?> fromSuperclassTypeParameter(Class<?> cls) {
        return new TypeLiteral<>(getSuperclassTypeParameter(cls));
    }

    public static <T> TypeLiteral<T> get(Class<T> cls) {
        return new TypeLiteral<>(cls);
    }

    public static TypeLiteral<?> get(Type type) {
        return new TypeLiteral<>(type);
    }

    public static Type getSuperclassTypeParameter(Class<?> cls) {
        Type genericSuperclass = cls.getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new RuntimeException("Missing type parameter.");
        }
        return MoreTypes.canonicalize(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof TypeLiteral) {
            return MoreTypes.equals(this.type, ((TypeLiteral) obj).type);
        }
        return false;
    }

    public final TypeLiteral<?> getFieldType(Field field) {
        Preconditions.checkArgument(field.getDeclaringClass().isAssignableFrom(this.rawType), "%s is not defined by a supertype of %s", field, this.type);
        return get(resolveType(field.getGenericType()));
    }

    public final int hashCode() {
        return this.hashCode;
    }

    public final Type resolveType(Type type) {
        Type type2 = type;
        while (type2 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type2;
            Type typeResolveTypeVariable = MoreTypes.resolveTypeVariable(this.type, this.rawType, typeVariable);
            if (typeResolveTypeVariable == typeVariable) {
                return typeResolveTypeVariable;
            }
            type2 = typeResolveTypeVariable;
        }
        if (type2 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type2;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type typeResolveType = resolveType(genericComponentType);
            return genericComponentType == typeResolveType ? genericArrayType : Types.arrayOf(typeResolveType);
        }
        if (type2 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type2;
            Type ownerType = parameterizedType.getOwnerType();
            Type typeResolveType2 = resolveType(ownerType);
            boolean z2 = typeResolveType2 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i2 = 0; i2 < length; i2++) {
                Type typeResolveType3 = resolveType(actualTypeArguments[i2]);
                if (typeResolveType3 != actualTypeArguments[i2]) {
                    if (!z2) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z2 = true;
                    }
                    actualTypeArguments[i2] = typeResolveType3;
                }
            }
            return z2 ? Types.newParameterizedTypeWithOwner(typeResolveType2, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z3 = type2 instanceof WildcardType;
        Type type3 = type2;
        if (z3) {
            WildcardType wildcardType = (WildcardType) type2;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type typeResolveType4 = resolveType(lowerBounds[0]);
                type3 = wildcardType;
                if (typeResolveType4 != lowerBounds[0]) {
                    return Types.supertypeOf(typeResolveType4);
                }
            } else {
                type3 = wildcardType;
                if (upperBounds.length == 1) {
                    Type typeResolveType5 = resolveType(upperBounds[0]);
                    type3 = wildcardType;
                    if (typeResolveType5 != upperBounds[0]) {
                        return Types.subtypeOf(typeResolveType5);
                    }
                }
            }
        }
        return type3;
    }

    public final String toString() {
        return MoreTypes.typeToString(this.type);
    }
}
