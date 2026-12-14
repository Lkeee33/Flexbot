package com.amplifyframework.predictions.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes18.dex */
public abstract class Feature<T> implements Comparable<Feature<T>> {
    private final float confidence;
    private final String id;
    private final T value;

    public static abstract class Builder<B extends Builder<B, R, T>, R extends Feature<T>, T> {
        private float confidence;
        private String id = UUID.randomUUID().toString();
        private T value;

        @NonNull
        public abstract R build();

        public B confidence(float f2) {
            this.confidence = f2;
            return this;
        }

        public final float getConfidence() {
            return this.confidence;
        }

        @NonNull
        public final String getId() {
            String str = this.id;
            Objects.requireNonNull(str);
            return str;
        }

        @NonNull
        public final T getValue() {
            T t2 = this.value;
            Objects.requireNonNull(t2);
            return t2;
        }

        @NonNull
        public B id(@NonNull String str) {
            Objects.requireNonNull(str);
            this.id = str;
            return this;
        }

        @NonNull
        public B value(@NonNull T t2) {
            Objects.requireNonNull(t2);
            this.value = t2;
            return this;
        }
    }

    public Feature(Builder<?, ? extends Feature<T>, T> builder) {
        this.id = builder.getId();
        this.value = builder.getValue();
        this.confidence = builder.getConfidence();
    }

    @Override // java.lang.Comparable
    public int compareTo(@Nullable Feature<T> feature) {
        if (feature == null) {
            return -1;
        }
        int iCompareToIgnoreCase = getTypeAlias().compareToIgnoreCase(feature.getTypeAlias());
        return iCompareToIgnoreCase != 0 ? iCompareToIgnoreCase : (int) Math.signum(getConfidence() - feature.getConfidence());
    }

    public final float getConfidence() {
        return this.confidence;
    }

    @NonNull
    public final String getId() {
        return this.id;
    }

    @NonNull
    public abstract String getTypeAlias();

    @NonNull
    public final T getValue() {
        return this.value;
    }
}
