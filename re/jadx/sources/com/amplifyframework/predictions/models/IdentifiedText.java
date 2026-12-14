package com.amplifyframework.predictions.models;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public final class IdentifiedText extends ImageFeature<String> {
    private final int page;

    public static final class Builder extends ImageFeature.Builder<Builder, IdentifiedText, String> {
        private int page;

        @Override // com.amplifyframework.predictions.models.ImageFeature.Builder
        @NonNull
        public /* bridge */ /* synthetic */ ImageFeature.Builder box(@Nullable RectF rectF) {
            return super.box(rectF);
        }

        @Override // com.amplifyframework.predictions.models.Feature.Builder
        @NonNull
        public IdentifiedText build() {
            return new IdentifiedText(this, 0);
        }

        public int getPage() {
            return this.page;
        }

        @NonNull
        public Builder page(int i2) {
            this.page = i2;
            return this;
        }

        @Override // com.amplifyframework.predictions.models.ImageFeature.Builder
        @NonNull
        public /* bridge */ /* synthetic */ ImageFeature.Builder polygon(@Nullable Polygon polygon) {
            return super.polygon(polygon);
        }

        @NonNull
        public Builder text(@NonNull String str) {
            Objects.requireNonNull(str);
            return (Builder) super.value(str);
        }
    }

    private IdentifiedText(Builder builder) {
        super(builder);
        this.page = builder.getPage();
    }

    public /* synthetic */ IdentifiedText(Builder builder, int i2) {
        this(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public int getPage() {
        return this.page;
    }

    @NonNull
    public String getText() {
        return getValue();
    }

    @Override // com.amplifyframework.predictions.models.Feature
    @NonNull
    public String getTypeAlias() {
        return FeatureType.IDENTIFIED_TEXT.getAlias();
    }
}
