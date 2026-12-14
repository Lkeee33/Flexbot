package com.amplifyframework.predictions.models;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes18.dex */
public final class Gender extends Feature<GenderBinaryType> {

    public static final class Builder extends Feature.Builder<Builder, Gender, GenderBinaryType> {
        @Override // com.amplifyframework.predictions.models.Feature.Builder
        @NonNull
        public Gender build() {
            return new Gender(this, 0);
        }
    }

    private Gender(Builder builder) {
        super(builder);
    }

    public /* synthetic */ Gender(Builder builder, int i2) {
        this(builder);
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }

    @Override // com.amplifyframework.predictions.models.Feature
    @NonNull
    public String getTypeAlias() {
        return FeatureType.GENDER.getAlias();
    }
}
