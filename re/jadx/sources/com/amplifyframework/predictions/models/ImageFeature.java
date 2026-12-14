package com.amplifyframework.predictions.models;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes18.dex */
public abstract class ImageFeature<T> extends Feature<T> {
    private final RectF box;
    private final Polygon polygon;

    public static abstract class Builder<B extends Builder<B, R, T>, R extends ImageFeature<T>, T> extends Feature.Builder<B, R, T> {
        private RectF box;
        private Polygon polygon;

        @NonNull
        public B box(@Nullable RectF rectF) {
            this.box = rectF;
            return this;
        }

        @Nullable
        public RectF getBox() {
            return this.box;
        }

        @Nullable
        public Polygon getPolygon() {
            return this.polygon;
        }

        @NonNull
        public B polygon(@Nullable Polygon polygon) {
            this.polygon = polygon;
            return this;
        }
    }

    public ImageFeature(Builder<?, ? extends ImageFeature<T>, T> builder) {
        super(builder);
        this.box = builder.getBox();
        this.polygon = builder.getPolygon();
    }

    @Nullable
    public RectF getBox() {
        return this.box;
    }

    @Nullable
    public Polygon getPolygon() {
        return this.polygon;
    }
}
