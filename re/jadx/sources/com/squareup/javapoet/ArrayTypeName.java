package com.squareup.javapoet;

import java.io.IOException;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.lang.model.element.TypeParameterElement;
import javax.lang.model.type.ArrayType;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes19.dex */
public final class ArrayTypeName extends TypeName {
    public final TypeName componentType;

    public ArrayTypeName(TypeName typeName) {
        super(null, new ArrayList());
        this.componentType = (TypeName) Util.checkNotNull(typeName, "rawType == null", new Object[0]);
    }

    public static ArrayTypeName get(GenericArrayType genericArrayType) {
        return get(genericArrayType, (Map<Type, TypeVariableName>) new LinkedHashMap());
    }

    public static ArrayTypeName get(GenericArrayType genericArrayType, Map<Type, TypeVariableName> map) {
        return of(TypeName.get(genericArrayType.getGenericComponentType(), map));
    }

    public static ArrayTypeName get(ArrayType arrayType) {
        return get(arrayType, new LinkedHashMap());
    }

    public static ArrayTypeName get(ArrayType arrayType, Map<TypeParameterElement, TypeVariableName> map) {
        return new ArrayTypeName(TypeName.get(arrayType.getComponentType(), map));
    }

    public static ArrayTypeName of(TypeName typeName) {
        return new ArrayTypeName(typeName);
    }

    public static ArrayTypeName of(Type type) {
        return of(TypeName.get(type));
    }

    @Override // com.squareup.javapoet.TypeName
    public final CodeWriter emit(CodeWriter codeWriter) throws IOException {
        return emit(codeWriter, false);
    }

    public final CodeWriter emit(CodeWriter codeWriter, boolean z2) throws IOException {
        emitLeafType(codeWriter);
        return emitBrackets(codeWriter, z2);
    }

    public final CodeWriter emitBrackets(CodeWriter codeWriter, boolean z2) throws IOException {
        if (isAnnotated()) {
            codeWriter.emitAndIndent(" ");
            emitAnnotations(codeWriter);
        }
        TypeName typeName = this.componentType;
        ArrayTypeName arrayTypeNameAsArray = TypeName.asArray(typeName);
        String str = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        if (arrayTypeNameAsArray != null) {
            codeWriter.emitAndIndent(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return TypeName.asArray(typeName).emitBrackets(codeWriter, z2);
        }
        if (z2) {
            str = "...";
        }
        codeWriter.emitAndIndent(str);
        return codeWriter;
    }

    public final CodeWriter emitLeafType(CodeWriter codeWriter) throws IOException {
        TypeName typeName = this.componentType;
        return TypeName.asArray(typeName) != null ? TypeName.asArray(typeName).emitLeafType(codeWriter) : typeName.emit(codeWriter);
    }
}
