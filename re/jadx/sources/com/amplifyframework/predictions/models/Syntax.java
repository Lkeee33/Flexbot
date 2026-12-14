package com.amplifyframework.predictions.models;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes18.dex */
public final class Syntax extends TextFeature<SpeechType> {

    public static final class Builder extends TextFeature.Builder<Builder, Syntax, SpeechType> {
        @Override // com.amplifyframework.predictions.models.Feature.Builder
        @NonNull
        public Syntax build() {
            return new Syntax(this, 0);
        }
    }

    private Syntax(Builder builder) {
        super(builder);
    }

    public /* synthetic */ Syntax(Builder builder, int i2) {
        this(builder);
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }

    @Override // com.amplifyframework.predictions.models.Feature
    @NonNull
    public String getTypeAlias() {
        return FeatureType.SYNTAX.getAlias();
    }
}
