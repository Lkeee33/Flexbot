package com.amplifyframework.predictions.models;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes18.dex */
public final class KeyPhrase extends TextFeature<String> {

    public static final class Builder extends TextFeature.Builder<Builder, KeyPhrase, String> {
        @Override // com.amplifyframework.predictions.models.Feature.Builder
        @NonNull
        public KeyPhrase build() {
            return new KeyPhrase(this, 0);
        }
    }

    private KeyPhrase(Builder builder) {
        super(builder);
    }

    public /* synthetic */ KeyPhrase(Builder builder, int i2) {
        this(builder);
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }

    @Override // com.amplifyframework.predictions.models.Feature
    @NonNull
    public String getTypeAlias() {
        return FeatureType.KEY_PHRASE.getAlias();
    }
}
