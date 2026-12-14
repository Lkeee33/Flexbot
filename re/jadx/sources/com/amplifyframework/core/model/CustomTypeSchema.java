package com.amplifyframework.core.model;

import a.F$$ExternalSyntheticOutline0;
import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.ObjectsCompat;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public final class CustomTypeSchema {
    private final Map<String, CustomTypeField> fields;
    private final String name;
    private final String pluralName;

    public static final class Builder {
        private final Map<String, CustomTypeField> fields = new TreeMap();
        private String name;
        private String pluralName;

        @NonNull
        @SuppressLint({"SyntheticAccessor"})
        public CustomTypeSchema build() {
            Objects.requireNonNull(this.name);
            return new CustomTypeSchema(this, 0);
        }

        @NonNull
        public Builder fields(@NonNull Map<String, CustomTypeField> map) {
            Objects.requireNonNull(map);
            this.fields.clear();
            this.fields.putAll(map);
            return this;
        }

        @NonNull
        public Builder name(@NonNull String str) {
            Objects.requireNonNull(str);
            this.name = str;
            return this;
        }

        @NonNull
        public Builder pluralName(@Nullable String str) {
            this.pluralName = str;
            return this;
        }
    }

    private CustomTypeSchema(Builder builder) {
        this.name = builder.name;
        this.pluralName = builder.pluralName;
        this.fields = builder.fields;
    }

    public /* synthetic */ CustomTypeSchema(Builder builder, int i2) {
        this(builder);
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && CustomTypeSchema.class == obj.getClass()) {
            CustomTypeSchema customTypeSchema = (CustomTypeSchema) obj;
            if (ObjectsCompat.equals(getName(), customTypeSchema.getName()) && ObjectsCompat.equals(getPluralName(), customTypeSchema.getPluralName()) && ObjectsCompat.equals(getFields(), customTypeSchema.getFields())) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public Map<String, CustomTypeField> getFields() {
        return this.fields;
    }

    @NonNull
    public String getName() {
        return this.name;
    }

    @Nullable
    public String getPluralName() {
        return this.pluralName;
    }

    public int hashCode() {
        return ObjectsCompat.hash(getName(), getPluralName(), getFields());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CustomTypeSchema{name='");
        sb.append(this.name);
        sb.append("', pluralName='");
        sb.append(this.pluralName);
        sb.append("', fields=");
        return F$$ExternalSyntheticOutline0.m(sb, this.fields, AbstractJsonLexerKt.END_OBJ);
    }
}
