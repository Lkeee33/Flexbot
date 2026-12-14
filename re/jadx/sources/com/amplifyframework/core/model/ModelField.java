package com.amplifyframework.core.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.ObjectsCompat;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public final class ModelField {
    private final List<AuthRule> authRules;
    private final boolean isArray;
    private final boolean isCustomType;
    private final boolean isEnum;
    private final boolean isModel;
    private final boolean isModelList;
    private final boolean isModelReference;
    private final boolean isReadOnly;
    private final boolean isRequired;
    private final Class<?> javaClassForValue;
    private final String name;
    private final String targetType;

    public static class ModelFieldBuilder {
        private Class<?> javaClassForValue;
        private String name;
        private String targetType;
        private boolean isReadOnly = false;
        private boolean isRequired = false;
        private boolean isArray = false;
        private boolean isEnum = false;
        private boolean isModel = false;
        private boolean isModelReference = false;
        private boolean isModelList = false;
        private boolean isCustomType = false;
        private List<AuthRule> authRules = new ArrayList();

        public ModelFieldBuilder authRules(List<AuthRule> list) {
            this.authRules = list;
            return this;
        }

        public ModelField build() {
            return new ModelField(this, 0);
        }

        public ModelFieldBuilder isArray(boolean z2) {
            this.isArray = z2;
            return this;
        }

        public ModelFieldBuilder isCustomType(boolean z2) {
            this.isCustomType = z2;
            return this;
        }

        public ModelFieldBuilder isEnum(boolean z2) {
            this.isEnum = z2;
            return this;
        }

        public ModelFieldBuilder isModel(boolean z2) {
            this.isModel = z2;
            return this;
        }

        public ModelFieldBuilder isModelList(boolean z2) {
            this.isModelList = z2;
            return this;
        }

        public ModelFieldBuilder isModelReference(boolean z2) {
            this.isModelReference = z2;
            return this;
        }

        public ModelFieldBuilder isReadOnly(boolean z2) {
            this.isReadOnly = z2;
            return this;
        }

        public ModelFieldBuilder isRequired(boolean z2) {
            this.isRequired = z2;
            return this;
        }

        public ModelFieldBuilder javaClassForValue(@Nullable Class<?> cls) {
            this.javaClassForValue = cls;
            return this;
        }

        public ModelFieldBuilder name(String str) {
            this.name = str;
            return this;
        }

        public ModelFieldBuilder targetType(String str) {
            this.targetType = str;
            return this;
        }
    }

    private ModelField(@NonNull ModelFieldBuilder modelFieldBuilder) {
        this.name = modelFieldBuilder.name;
        this.javaClassForValue = modelFieldBuilder.javaClassForValue;
        this.targetType = modelFieldBuilder.targetType;
        this.isReadOnly = modelFieldBuilder.isReadOnly;
        this.isRequired = modelFieldBuilder.isRequired;
        this.isArray = modelFieldBuilder.isArray;
        this.isEnum = modelFieldBuilder.isEnum;
        this.isModel = modelFieldBuilder.isModel;
        this.isModelReference = modelFieldBuilder.isModelReference;
        this.isModelList = modelFieldBuilder.isModelList;
        this.isCustomType = modelFieldBuilder.isCustomType;
        this.authRules = modelFieldBuilder.authRules;
    }

    public /* synthetic */ ModelField(ModelFieldBuilder modelFieldBuilder, int i2) {
        this(modelFieldBuilder);
    }

    public static ModelFieldBuilder builder() {
        return new ModelFieldBuilder();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ModelField.class != obj.getClass()) {
            return false;
        }
        ModelField modelField = (ModelField) obj;
        if (this.isReadOnly == modelField.isReadOnly && this.isRequired == modelField.isRequired && this.isArray == modelField.isArray && this.isEnum == modelField.isEnum && this.isModel == modelField.isModel && this.isModelReference == modelField.isModelReference && this.isModelList == modelField.isModelList && this.isCustomType == modelField.isCustomType && ObjectsCompat.equals(this.name, modelField.name) && ObjectsCompat.equals(this.javaClassForValue, modelField.javaClassForValue)) {
            return ObjectsCompat.equals(this.targetType, modelField.targetType);
        }
        return false;
    }

    public List<AuthRule> getAuthRules() {
        return this.authRules;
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
        return ((((((((((((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.isReadOnly ? 1 : 0)) * 31) + (this.isRequired ? 1 : 0)) * 31) + (this.isArray ? 1 : 0)) * 31) + (this.isEnum ? 1 : 0)) * 31) + (this.isModel ? 1 : 0)) * 31) + (this.isModelReference ? 1 : 0)) * 31) + (this.isModelList ? 1 : 0)) * 31) + (this.isCustomType ? 1 : 0);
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

    public boolean isModel() {
        return this.isModel;
    }

    public boolean isModelList() {
        return this.isModelList;
    }

    public boolean isModelReference() {
        return this.isModelReference;
    }

    public boolean isReadOnly() {
        return this.isReadOnly;
    }

    public boolean isRequired() {
        return this.isRequired;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ModelField{name='");
        sb.append(this.name);
        sb.append("', javaClassForValue='");
        sb.append(this.javaClassForValue);
        sb.append("', targetType='");
        sb.append(this.targetType);
        sb.append("', isReadOnly=");
        sb.append(this.isReadOnly);
        sb.append(", isRequired=");
        sb.append(this.isRequired);
        sb.append(", isArray=");
        sb.append(this.isArray);
        sb.append(", isEnum=");
        sb.append(this.isEnum);
        sb.append(", isModel=");
        sb.append(this.isModel);
        sb.append(", isModelReference=");
        sb.append(this.isModelReference);
        sb.append(", isModelList=");
        sb.append(this.isModelList);
        sb.append(", isCustomType=");
        return DefaultGainProvider$$ExternalSyntheticLambda0.m(AbstractJsonLexerKt.END_OBJ, sb, this.isCustomType);
    }
}
