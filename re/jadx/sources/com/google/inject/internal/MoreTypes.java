package com.google.inject.internal;

import com.amazon.coral.profiler.ProfilerCategory;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.inject.ConfigurationException;
import com.google.inject.Key;
import com.google.inject.TypeLiteral;
import com.google.inject.util.Types;
import com.withpersona.sdk2.inquiry.nfc.NfcUtils;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.NoSuchElementException;
import javax.inject.Provider;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes15.dex */
public class MoreTypes {
    public static final Type[] EMPTY_TYPE_ARRAY = new Type[0];
    private static final ImmutableMap<TypeLiteral<?>, TypeLiteral<?>> PRIMITIVE_TO_WRAPPER;

    public interface CompositeType {
        boolean isFullySpecified();
    }

    public static class GenericArrayTypeImpl implements GenericArrayType, Serializable, CompositeType {
        private static final long serialVersionUID = 0;
        public final Type componentType;

        public GenericArrayTypeImpl(Type type) {
            this.componentType = MoreTypes.canonicalize(type);
        }

        public final boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && MoreTypes.equals(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public final Type getGenericComponentType() {
            return this.componentType;
        }

        public final int hashCode() {
            return this.componentType.hashCode();
        }

        @Override // com.google.inject.internal.MoreTypes.CompositeType
        public final boolean isFullySpecified() {
            return MoreTypes.isFullySpecified(this.componentType);
        }

        public final String toString() {
            return MoreTypes.typeToString(this.componentType) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
    }

    public static class ParameterizedTypeImpl implements ParameterizedType, Serializable, CompositeType {
        private static final long serialVersionUID = 0;
        public final Type ownerType;
        public final Type rawType;
        public final Type[] typeArguments;

        public ParameterizedTypeImpl(Type type, Type type2, Type... typeArr) {
            ensureOwnerType(type, type2);
            this.ownerType = type == null ? null : MoreTypes.canonicalize(type);
            Type typeCanonicalize = MoreTypes.canonicalize(type2);
            this.rawType = typeCanonicalize;
            int length = typeArr.length;
            Type[] typeArr2 = (Type[]) typeArr.clone();
            if (typeCanonicalize instanceof Class) {
                Class cls = (Class) typeCanonicalize;
                int length2 = cls.getTypeParameters().length;
                if (length < length2) {
                    throw new IllegalArgumentException("Length of provided type arguments is less than length of required parameters for class:" + cls.getName() + " provided type argument length:" + length + " length of class parameters:" + length2);
                }
                if (length > length2) {
                    length = length2;
                }
            }
            this.typeArguments = new Type[length];
            for (int i2 = 0; i2 < length; i2++) {
                Preconditions.checkNotNull(typeArr2[i2], "type parameter");
                MoreTypes.checkNotPrimitive(typeArr2[i2], "type parameters");
                this.typeArguments[i2] = MoreTypes.canonicalize(typeArr2[i2]);
            }
        }

        private static void ensureOwnerType(Type type, Type type2) {
            if (type2 instanceof Class) {
                Class cls = (Class) type2;
                boolean z2 = true;
                Preconditions.checkArgument(type != null || cls.getEnclosingClass() == null, "No owner type for enclosed %s", type2);
                if (type != null && cls.getEnclosingClass() == null) {
                    z2 = false;
                }
                Preconditions.checkArgument(z2, "Owner type for unenclosed %s", type2);
            }
        }

        public final boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && MoreTypes.equals(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type[] getActualTypeArguments() {
            return (Type[]) this.typeArguments.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type getOwnerType() {
            return this.ownerType;
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type getRawType() {
            return this.rawType;
        }

        public final int hashCode() {
            return MoreTypes.hashCodeOrZero(this.ownerType) ^ (Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode());
        }

        @Override // com.google.inject.internal.MoreTypes.CompositeType
        public final boolean isFullySpecified() {
            Type type = this.ownerType;
            if ((type != null && !MoreTypes.isFullySpecified(type)) || !MoreTypes.isFullySpecified(this.rawType)) {
                return false;
            }
            for (Type type2 : this.typeArguments) {
                if (!MoreTypes.isFullySpecified(type2)) {
                    return false;
                }
            }
            return true;
        }

        public final String toString() {
            Type[] typeArr = this.typeArguments;
            StringBuilder sb = new StringBuilder((typeArr.length + 1) * 30);
            sb.append(MoreTypes.typeToString(this.rawType));
            if (typeArr.length == 0) {
                return sb.toString();
            }
            sb.append(NfcUtils.PASSPORT_KEY_FILLER_CHAR);
            sb.append(MoreTypes.typeToString(typeArr[0]));
            for (int i2 = 1; i2 < typeArr.length; i2++) {
                sb.append(", ");
                sb.append(MoreTypes.typeToString(typeArr[i2]));
            }
            sb.append('>');
            return sb.toString();
        }
    }

    public static class WildcardTypeImpl implements WildcardType, Serializable, CompositeType {
        private static final long serialVersionUID = 0;
        public final Type lowerBound;
        public final Type upperBound;

        public WildcardTypeImpl(Type[] typeArr, Type[] typeArr2) {
            Preconditions.checkArgument(typeArr2.length <= 1, "Must have at most one lower bound.");
            Preconditions.checkArgument(typeArr.length == 1, "Must have exactly one upper bound.");
            if (typeArr2.length != 1) {
                Preconditions.checkNotNull(typeArr[0], "upperBound");
                MoreTypes.checkNotPrimitive(typeArr[0], "wildcard bounds");
                this.lowerBound = null;
                this.upperBound = MoreTypes.canonicalize(typeArr[0]);
                return;
            }
            Preconditions.checkNotNull(typeArr2[0], "lowerBound");
            MoreTypes.checkNotPrimitive(typeArr2[0], "wildcard bounds");
            Preconditions.checkArgument(typeArr[0] == Object.class, "bounded both ways");
            this.lowerBound = MoreTypes.canonicalize(typeArr2[0]);
            this.upperBound = Object.class;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof WildcardType) && MoreTypes.equals(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public final Type[] getLowerBounds() {
            Type type = this.lowerBound;
            return type != null ? new Type[]{type} : MoreTypes.EMPTY_TYPE_ARRAY;
        }

        @Override // java.lang.reflect.WildcardType
        public final Type[] getUpperBounds() {
            return new Type[]{this.upperBound};
        }

        public final int hashCode() {
            Type type = this.lowerBound;
            return (this.upperBound.hashCode() + 31) ^ (type != null ? type.hashCode() + 31 : 1);
        }

        @Override // com.google.inject.internal.MoreTypes.CompositeType
        public final boolean isFullySpecified() {
            if (!MoreTypes.isFullySpecified(this.upperBound)) {
                return false;
            }
            Type type = this.lowerBound;
            return type == null || MoreTypes.isFullySpecified(type);
        }

        public final String toString() {
            Type type = this.lowerBound;
            if (type != null) {
                return "? super " + MoreTypes.typeToString(type);
            }
            Type type2 = this.upperBound;
            if (type2 == Object.class) {
                return ProfilerCategory.UNKNOWN;
            }
            return "? extends " + MoreTypes.typeToString(type2);
        }
    }

    static {
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        builder.put(TypeLiteral.get(Boolean.TYPE), TypeLiteral.get(Boolean.class));
        builder.put(TypeLiteral.get(Byte.TYPE), TypeLiteral.get(Byte.class));
        builder.put(TypeLiteral.get(Short.TYPE), TypeLiteral.get(Short.class));
        builder.put(TypeLiteral.get(Integer.TYPE), TypeLiteral.get(Integer.class));
        builder.put(TypeLiteral.get(Long.TYPE), TypeLiteral.get(Long.class));
        builder.put(TypeLiteral.get(Float.TYPE), TypeLiteral.get(Float.class));
        builder.put(TypeLiteral.get(Double.TYPE), TypeLiteral.get(Double.class));
        builder.put(TypeLiteral.get(Character.TYPE), TypeLiteral.get(Character.class));
        builder.put(TypeLiteral.get(Void.TYPE), TypeLiteral.get(Void.class));
        PRIMITIVE_TO_WRAPPER = builder.buildOrThrow();
    }

    private MoreTypes() {
    }

    public static Type canonicalize(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new GenericArrayTypeImpl(canonicalize(cls.getComponentType())) : cls;
        }
        if (!(type instanceof CompositeType)) {
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                return new ParameterizedTypeImpl(parameterizedType.getOwnerType(), parameterizedType.getRawType(), getSharedTypeArguments(parameterizedType));
            }
            if (type instanceof GenericArrayType) {
                return new GenericArrayTypeImpl(((GenericArrayType) type).getGenericComponentType());
            }
            if (type instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) type;
                return new WildcardTypeImpl(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
            }
        }
        return type;
    }

    public static <T> TypeLiteral<T> canonicalizeForKey(TypeLiteral<T> typeLiteral) {
        Type type = typeLiteral.type;
        if (!isFullySpecified(type)) {
            Errors errors = new Errors();
            errors.addMessage(ErrorId.KEY_NOT_FULLY_SPECIFIED, "%s cannot be used as a key; It is not fully specified.", typeLiteral);
            throw new ConfigurationException(errors.getMessages());
        }
        if (typeLiteral.rawType == Provider.class) {
            return (TypeLiteral<T>) TypeLiteral.get(Types.providerOf(getSharedTypeArguments((ParameterizedType) type)[0]));
        }
        TypeLiteral<T> typeLiteral2 = (TypeLiteral) PRIMITIVE_TO_WRAPPER.get(typeLiteral);
        if (typeLiteral2 != null) {
            return typeLiteral2;
        }
        return typeLiteral.getClass() == TypeLiteral.class ? typeLiteral : (TypeLiteral<T>) TypeLiteral.get(typeLiteral.type);
    }

    public static <T> Key<T> canonicalizeKey(Key<T> key) {
        return key.getClass() == Key.class ? key : new Key<>(key.typeLiteral, key.annotationStrategy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void checkNotPrimitive(Type type, String str) {
        Preconditions.checkArgument(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true, "Primitive types are not allowed in %s: %s", str, type);
    }

    private static Class<?> declaringClassOf(TypeVariable<?> typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    public static boolean equals(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return Objects.equal(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(getSharedTypeArguments(parameterizedType), getSharedTypeArguments(parameterizedType2));
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return equals(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration().equals(typeVariable2.getGenericDeclaration()) && typeVariable.getName().equals(typeVariable2.getName());
    }

    public static Type getGenericSupertype(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i2 = 0; i2 < length; i2++) {
                Class<?> cls3 = interfaces[i2];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i2];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return getGenericSupertype(cls.getGenericInterfaces()[i2], interfaces[i2], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<? super Object> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return getGenericSupertype(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static Class<?> getRawType(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            Preconditions.checkArgument(rawType instanceof Class, "Expected a Class, but <%s> is of type %s", type, type.getClass().getName());
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(getRawType(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
            return Object.class;
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + type.getClass().getName());
    }

    private static Type[] getSharedTypeArguments(ParameterizedType parameterizedType) {
        return parameterizedType instanceof ParameterizedTypeImpl ? ((ParameterizedTypeImpl) parameterizedType).typeArguments : parameterizedType.getActualTypeArguments();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int hashCodeOrZero(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    private static int indexOf(Object[] objArr, Object obj) {
        for (int i2 = 0; i2 < objArr.length; i2++) {
            if (obj.equals(objArr[i2])) {
                return i2;
            }
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isFullySpecified(Type type) {
        if (type instanceof Class) {
            return true;
        }
        if (type instanceof CompositeType) {
            return ((CompositeType) type).isFullySpecified();
        }
        if (type instanceof TypeVariable) {
            return false;
        }
        return ((CompositeType) canonicalize(type)).isFullySpecified();
    }

    public static Type resolveTypeVariable(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Class<?> clsDeclaringClassOf = declaringClassOf(typeVariable);
        if (clsDeclaringClassOf != null) {
            Type genericSupertype = getGenericSupertype(type, cls, clsDeclaringClassOf);
            if (genericSupertype instanceof ParameterizedType) {
                return getSharedTypeArguments((ParameterizedType) genericSupertype)[indexOf(clsDeclaringClassOf.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }

    public static String typeToString(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
