package com.amplifyframework.predictions.models;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes18.dex */
public final class Emotion extends Feature<EmotionType> {

    public static final class Builder extends Feature.Builder<Builder, Emotion, EmotionType> {
        @Override // com.amplifyframework.predictions.models.Feature.Builder
        @NonNull
        public Emotion build() {
            return new Emotion(this, 0);
        }
    }

    private Emotion(Builder builder) {
        super(builder);
    }

    public /* synthetic */ Emotion(Builder builder, int i2) {
        this(builder);
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }

    @Override // com.amplifyframework.predictions.models.Feature
    @NonNull
    public String getTypeAlias() {
        return FeatureType.EMOTION.getAlias();
    }
}
