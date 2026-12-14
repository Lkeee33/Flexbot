package com.amplifyframework.core.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.ObjectsCompat;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public final class CustomTypeField {
    private final boolean isArray;
    private final boolean isCustomType;
    private final boolean isEnum;
    private final boolean isRequired;
    private final Class<?> javaClassForValue;
    private final String name;
    private final String targetType;

    public static class CustomTypeFieldBuilder {
        private Class<?> javaClassForValue;
        private String name;
        private String targetType;
        private boolean isRequired = false;
        private boolean isArray = false;
        private boolean isEnum = false;
        private boolean isCustomType = false;

        public CustomTypeField build() {
            return new CustomTypeField(this, 0);
        }

        public CustomTypeFieldBuilder isArray(boolean z2) {
            this.isArray = z2;
            return this;
        }

        public CustomTypeFieldBuilder isCustomType(boolean z2) {
            this.isCustomType = z2;
            return this;
        }

        public CustomTypeFieldBuilder isEnum(boolean z2) {
            this.isEnum = z2;
            return this;
        }

        public CustomTypeFieldBuilder isRequired(boolean z2) {
            this.isRequired = z2;
            return this;
        }

        public CustomTypeFieldBuilder javaClassForValue(@Nullable Class<?> cls) {
            this.javaClassForValue = cls;
            return this;
        }

        public CustomTypeFieldBuilder name(String str) {
            this.name = str;
            return this;
        }

        public CustomTypeFieldBuilder targetType(String str) {
            this.targetType = str;
            return this;
        }
    }

    private CustomTypeField(@NonNull CustomTypeFieldBuilder customTypeFieldBuilder) {
        this.name = customTypeFieldBuilder.name;
        this.javaClassForValue = customTypeFieldBuilder.javaClassForValue;
        this.targetType = customTypeFieldBuilder.targetType;
        this.isRequired = customTypeFieldBuilder.isRequired;
        this.isArray = customTypeFieldBuilder.isArray;
        this.isEnum = customTypeFieldBuilder.isEnum;
        this.isCustomType = customTypeFieldBuilder.isCustomType;
    }

    public /* synthetic */ CustomTypeField(CustomTypeFieldBuilder customTypeFieldBuilder, int i2) {
        this(customTypeFieldBuilder);
    }

    public static CustomTypeFieldBuilder builder() {
        return new CustomTypeFieldBuilder();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CustomTypeField.class != obj.getClass()) {
            return false;
        }
        CustomTypeField customTypeField = (CustomTypeField) obj;
        if (this.isRequired == customTypeField.isRequired && this.isArray == customTypeField.isArray && this.isEnum == customTypeField.isEnum && this.isCustomType == customTypeField.isCustomType && ObjectsCompat.equals(this.name, customTypeField.name) && ObjectsCompat.equals(this.javaClassForValue, customTypeField.javaClassForValue)) {
            return ObjectsCompat.equals(this.targetType, customTypeField.targetType);
        }
        return false;
    }

    @Nullable
    public Class<?> getJavaClassForValue() {
        return this.javaClassForValue;
    }

    public String getName() {
        return this.name;
    }

    public String getTargetType() {
        return this.targetType;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Class<?> cls = this.javaClassForValue;
        int iHashCode2 = (iHashCode + (cls != null ? cls.hashCode() : 0)) * 31;
        String str2 = this.targetType;
        return ((((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.isRequired ? 1 : 0)) * 31) + (this.isArray ? 1 : 0)) * 31) + (this.isEnum ? 1 : 0)) * 31) + (this.isCustomType ? 1 : 0);
    }

    public boolean isArray() {
        return this.isArray;
    }

    public boolean isCustomType() {
        return this.isCustomType;
    }

    public boolean isEnum() {
        return this.isEnum;
    }

    public boolean isRequired() {
        return this.isRequired;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CustomTypeField{name='");
        sb.append(this.name);
        sb.append("', javaClassForValue='");
        sb.append(this.javaClassForValue);
        sb.append("', targetType='");
        sb.append(this.targetType);
        sb.append("', isRequired=");
        sb.append(this.isRequired);
        sb.append(", isArray=");
        sb.append(this.isArray);
        sb.append(", isEnum=");
        sb.append(this.isEnum);
        sb.append(", isCustomType=");
        return DefaultGainProvider$$ExternalSyntheticLambda0.m(AbstractJsonLexerKt.END_OBJ, sb, this.isCustomType);
    }
}
