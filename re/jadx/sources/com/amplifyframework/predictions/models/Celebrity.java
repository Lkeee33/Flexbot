package com.amplifyframework.predictions.models;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes18.dex */
public final class Celebrity extends Feature<String> {

    public static final class Builder extends Feature.Builder<Builder, Celebrity, String> {
        @Override // com.amplifyframework.predictions.models.Feature.Builder
        @NonNull
        public Celebrity build() {
            return new Celebrity(this, 0);
        }

        @NonNull
        public Builder name(@NonNull String str) {
            return (Builder) super.value(str);
        }
    }

    private Celebrity(Builder builder) {
        super(builder);
    }

    public /* synthetic */ Celebrity(Builder builder, int i2) {
        this(builder);
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }

    @NonNull
    public String getName() {
        return getValue();
    }

    @Override // com.amplifyframework.predictions.models.Feature
    @NonNull
    public String getTypeAlias() {
        return FeatureType.CELEBRITY.getAlias();
    }
}
