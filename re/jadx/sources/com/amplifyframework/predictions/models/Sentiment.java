package com.amplifyframework.predictions.models;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes18.dex */
public final class Sentiment extends Feature<SentimentType> {

    public static final class Builder extends Feature.Builder<Builder, Sentiment, SentimentType> {
        @Override // com.amplifyframework.predictions.models.Feature.Builder
        @NonNull
        public Sentiment build() {
            return new Sentiment(this, 0);
        }
    }

    private Sentiment(Builder builder) {
        super(builder);
    }

    public /* synthetic */ Sentiment(Builder builder, int i2) {
        this(builder);
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }

    @Override // com.amplifyframework.predictions.models.Feature
    @NonNull
    public String getTypeAlias() {
        return FeatureType.SENTIMENT.getAlias();
    }
}
