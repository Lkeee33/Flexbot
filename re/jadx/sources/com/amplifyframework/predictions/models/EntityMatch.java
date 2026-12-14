package com.amplifyframework.predictions.models;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public final class EntityMatch extends ImageFeature<String> {

    public static final class Builder extends ImageFeature.Builder<Builder, EntityMatch, String> {
        @Override // com.amplifyframework.predictions.models.ImageFeature.Builder
        @NonNull
        public /* bridge */ /* synthetic */ ImageFeature.Builder box(@Nullable RectF rectF) {
            return super.box(rectF);
        }

        @Override // com.amplifyframework.predictions.models.Feature.Builder
        @NonNull
        public EntityMatch build() {
            return new EntityMatch(this, 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NonNull
        public Builder externalImageId(@NonNull String str) {
            Objects.requireNonNull(str);
            return (Builder) value(str);
        }

        @Override // com.amplifyframework.predictions.models.ImageFeature.Builder
        @NonNull
        public /* bridge */ /* synthetic */ ImageFeature.Builder polygon(@Nullable Polygon polygon) {
            return super.polygon(polygon);
        }
    }

    private EntityMatch(Builder builder) {
        super(builder);
    }

    public /* synthetic */ EntityMatch(Builder builder, int i2) {
        this(builder);
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }

    @NonNull
    public String getExternalImageId() {
        return getValue();
    }

    @Override // com.amplifyframework.predictions.models.Feature
    @NonNull
    public String getTypeAlias() {
        return FeatureType.ENTITY_MATCH.getAlias();
    }
}
