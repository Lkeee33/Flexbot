package com.amplifyframework.predictions.models;

import androidx.annotation.NonNull;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public final class BinaryFeature extends Feature<Boolean> {
    private final String type;

    public static final class Builder extends Feature.Builder<Builder, BinaryFeature, Boolean> {
        private String type;

        @Override // com.amplifyframework.predictions.models.Feature.Builder
        @NonNull
        public BinaryFeature build() {
            return new BinaryFeature(this, 0);
        }

        @NonNull
        public String getType() {
            String str = this.type;
            Objects.requireNonNull(str);
            return str;
        }

        @NonNull
        public Builder type(@NonNull String str) {
            Objects.requireNonNull(str);
            this.type = str;
            return this;
        }
    }

    private BinaryFeature(Builder builder) {
        super(builder);
        this.type = builder.getType();
    }

    public /* synthetic */ BinaryFeature(Builder builder, int i2) {
        this(builder);
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }

    @Override // com.amplifyframework.predictions.models.Feature
    @NonNull
    public String getTypeAlias() {
        return this.type;
    }
}
