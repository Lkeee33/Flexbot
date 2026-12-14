package com.amplifyframework.predictions.models;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes18.dex */
public final class Language extends Feature<LanguageType> {

    public static final class Builder extends Feature.Builder<Builder, Language, LanguageType> {
        @Override // com.amplifyframework.predictions.models.Feature.Builder
        @NonNull
        public Language build() {
            return new Language(this, 0);
        }
    }

    private Language(Builder builder) {
        super(builder);
    }

    public /* synthetic */ Language(Builder builder, int i2) {
        this(builder);
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }

    @Override // com.amplifyframework.predictions.models.Feature
    @NonNull
    public String getTypeAlias() {
        return FeatureType.LANGUAGE.getAlias();
    }
}
