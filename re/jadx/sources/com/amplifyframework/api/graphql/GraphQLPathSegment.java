package com.amplifyframework.api.graphql;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.AutoValue_Config_Option$$ExternalSyntheticOutline0;
import androidx.core.util.ObjectsCompat;

/* JADX INFO: loaded from: classes18.dex */
public final class GraphQLPathSegment {
    private final Object value;

    public GraphQLPathSegment(int i2) {
        this.value = Integer.valueOf(i2);
    }

    public GraphQLPathSegment(@NonNull String str) {
        this.value = str;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && GraphQLPathSegment.class == obj.getClass()) {
            GraphQLPathSegment graphQLPathSegment = (GraphQLPathSegment) obj;
            if (isString() && graphQLPathSegment.isString()) {
                return ObjectsCompat.equals(getAsString(), graphQLPathSegment.getAsString());
            }
            if (isInteger() && graphQLPathSegment.isInteger()) {
                return ObjectsCompat.equals(Integer.valueOf(getAsInt()), Integer.valueOf(graphQLPathSegment.getAsInt()));
            }
        }
        return false;
    }

    public int getAsInt() {
        if (isInteger()) {
            return ((Integer) this.value).intValue();
        }
        throw new ClassCastException("Not an int: ".concat(this.value.getClass().getSimpleName()));
    }

    @NonNull
    public String getAsString() {
        if (isString()) {
            return (String) this.value;
        }
        throw new ClassCastException("Not a String: ".concat(this.value.getClass().getSimpleName()));
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    public boolean isInteger() {
        return this.value instanceof Integer;
    }

    public boolean isString() {
        return this.value instanceof String;
    }

    @NonNull
    public String toString() {
        return AutoValue_Config_Option$$ExternalSyntheticOutline0.m(new StringBuilder("GraphQLPathSegment{value='"), this.value, "'}");
    }
}
