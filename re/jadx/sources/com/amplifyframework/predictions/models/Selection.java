package com.amplifyframework.predictions.models;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes18.dex */
public final class Selection {
    private final RectF box;
    private final Polygon polygon;
    private final boolean selected;

    public static final class Builder {
        private RectF box;
        private Polygon polygon;
        private boolean selected;

        @NonNull
        public Builder box(@Nullable RectF rectF) {
            this.box = rectF;
            return this;
        }

        public Selection build() {
            return new Selection(this.box, this.polygon, this.selected, 0);
        }

        @Nullable
        public RectF getBox() {
            return this.box;
        }

        @Nullable
        public Polygon getPolygon() {
            return this.polygon;
        }

        public boolean isSelected() {
            return this.selected;
        }

        @NonNull
        public Builder polygon(@Nullable Polygon polygon) {
            this.polygon = polygon;
            return this;
        }

        @NonNull
        public Builder selected(boolean z2) {
            this.selected = z2;
            return this;
        }
    }

    private Selection(RectF rectF, Polygon polygon, boolean z2) {
        this.box = rectF;
        this.polygon = polygon;
        this.selected = z2;
    }

    public /* synthetic */ Selection(RectF rectF, Polygon polygon, boolean z2, int i2) {
        this(rectF, polygon, z2);
    }

    public static Builder builder() {
        return new Builder();
    }

    @Nullable
    public RectF getBox() {
        return this.box;
    }

    @Nullable
    public Polygon getPolygon() {
        return this.polygon;
    }

    public boolean isSelected() {
        return this.selected;
    }
}
