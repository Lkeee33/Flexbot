package com.amplifyframework.api.graphql.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes18.dex */
public final class ModelPagination {
    private static final int DEFAULT_LIMIT = 1000;
    private int limit;

    private ModelPagination(int i2) {
        this.limit = i2;
    }

    @NonNull
    public static ModelPagination firstPage() {
        return limit(1000);
    }

    @NonNull
    public static ModelPagination limit(@Nullable int i2) {
        return new ModelPagination(i2);
    }

    public int getLimit() {
        return this.limit;
    }

    @NonNull
    public ModelPagination withLimit(int i2) {
        this.limit = i2;
        return this;
    }
}
