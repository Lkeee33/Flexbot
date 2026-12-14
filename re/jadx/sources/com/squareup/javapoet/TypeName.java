package com.squareup.javapoet;

import androidx.camera.core.impl.utils.ExifAttribute$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.lang.model.element.TypeParameterElement;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.SimpleTypeVisitor8;

/* JADX INFO: loaded from: classes19.dex */
public class TypeName {
    public final List<AnnotationSpec> annotations;
    public String cachedString;
    public final String keyword;
    public static final TypeName VOID = new TypeName("void");
    public static final TypeName BOOLEAN = new TypeName("boolean");
    public static final TypeName BYTE = new TypeName("byte");
    public static final TypeName SHORT = new TypeName("short");
    public static final TypeName INT = new TypeName("int");
    public static final TypeName LONG = new TypeName("long");
    public static final TypeName CHAR = new TypeName("char");
    public static final TypeName FLOAT = new TypeName("float");
    public static final TypeName DOUBLE = new TypeName("double");
    public static final ClassName OBJECT = ClassName.get("java.lang", "Object", new String[0]);
    private static final ClassName BOXED_VOID = ClassName.get("java.lang", "Void", new String[0]);
    private static final ClassName BOXED_BOOLEAN = ClassName.get("java.lang", "Boolean", new String[0]);
    private static final ClassName BOXED_BYTE = ClassName.get("java.lang", "Byte", new String[0]);
    private static final ClassName BOXED_SHORT = ClassName.get("java.lang", "Short", new String[0]);
    private static final ClassName BOXED_INT = ClassName.get("java.lang", "Integer", new String[0]);
    private static final ClassName BOXED_LONG = ClassName.get("java.lang", "Long", new String[0]);
    private static final ClassName BOXED_CHAR = ClassName.get("java.lang", "Character", new String[0]);
    private static final ClassName BOXED_FLOAT = ClassName.get("java.lang", "Float", new String[0]);
    private static final ClassName BOXED_DOUBLE = ClassName.get("java.lang", "Double", new String[0]);

    public TypeName() {
        throw null;
    }

    public TypeName(String str) {
        this(str, new ArrayList());
    }

    public TypeName(String str, List<AnnotationSpec> list) {
        this.keyword = str;
        this.annotations = Util.immutableList(list);
    }

    public static TypeName arrayComponent(TypeName typeName) {
        if (typeName instanceof ArrayTypeName) {
            return ((ArrayTypeName) typeName).componentType;
        }
        return null;
    }

    public static ArrayTypeName asArray(TypeName typeName) {
        if (typeName instanceof ArrayTypeName) {
            return (ArrayTypeName) typeName;
        }
        return null;
    }

    public static TypeName get(Type type) {
        return get(type, new LinkedHashMap());
    }

    public static TypeName get(Type type, Map<Type, TypeVariableName> map) {
        if (!(type instanceof Class)) {
            if (type instanceof ParameterizedType) {
                return ParameterizedTypeName.get((ParameterizedType) type, map);
            }
            if (type instanceof WildcardType) {
                return WildcardTypeName.get((WildcardType) type, map);
            }
            if (type instanceof TypeVariable) {
                return TypeVariableName.get((TypeVariable<?>) type, map);
            }
            if (type instanceof GenericArrayType) {
                return ArrayTypeName.get((GenericArrayType) type, map);
            }
            throw new IllegalArgumentException(ExifAttribute$$ExternalSyntheticOutline0.m("unexpected type: ", type));
        }
        Class cls = (Class) type;
        if (type == Void.TYPE) {
            return VOID;
        }
        if (type == Boolean.TYPE) {
            return BOOLEAN;
        }
        if (type == Byte.TYPE) {
            return BYTE;
        }
        if (type == Short.TYPE) {
            return SHORT;
        }
        if (type == Integer.TYPE) {
            return INT;
        }
        if (type == Long.TYPE) {
            return LONG;
        }
        if (type == Character.TYPE) {
            return CHAR;
        }
        if (type == Float.TYPE) {
            return FLOAT;
        }
        if (type == Double.TYPE) {
            return DOUBLE;
        }
        return cls.isArray() ? ArrayTypeName.of(get(cls.getComponentType(), map)) : ClassName.get((Class<?>) cls);
    }

    public static TypeName get(TypeMirror typeMirror) {
        return get(typeMirror, new LinkedHashMap());
    }

    public static TypeName get(TypeMirror typeMirror, final Map<TypeParameterElement, TypeVariableName> map) {
        return (TypeName) typeMirror.accept(new SimpleTypeVisitor8<TypeName, Void>() { // from class: com.squareup.javapoet.TypeName.1
        }, (Object) null);
    }

    public static List<TypeName> list(Type[] typeArr) {
        return list(typeArr, new LinkedHashMap());
    }

    public static List<TypeName> list(Type[] typeArr, Map<Type, TypeVariableName> map) {
        ArrayList arrayList = new ArrayList(typeArr.length);
        for (Type type : typeArr) {
            arrayList.add(get(type, map));
        }
        return arrayList;
    }

    public CodeWriter emit(CodeWriter codeWriter) throws IOException {
        String str = this.keyword;
        if (str == null) {
            throw new AssertionError();
        }
        if (isAnnotated()) {
            codeWriter.emitAndIndent("");
            emitAnnotations(codeWriter);
        }
        codeWriter.emitAndIndent(str);
        return codeWriter;
    }

    public final void emitAnnotations(CodeWriter codeWriter) throws IOException {
        Iterator<AnnotationSpec> it = this.annotations.iterator();
        while (it.hasNext()) {
            it.next().emit(codeWriter, true);
            codeWriter.emitAndIndent(" ");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return toString().equals(obj.toString());
        }
        return false;
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public boolean isAnnotated() {
        return !this.annotations.isEmpty();
    }

    public final String toString() {
        String str = this.cachedString;
        if (str != null) {
            return str;
        }
        try {
            StringBuilder sb = new StringBuilder();
            emit(new CodeWriter(sb));
            String string = sb.toString();
            this.cachedString = string;
            return string;
        } catch (IOException unused) {
            throw new AssertionError();
        }
    }
}
