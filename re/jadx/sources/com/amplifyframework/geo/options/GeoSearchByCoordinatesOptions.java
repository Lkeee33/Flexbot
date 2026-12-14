package com.amplifyframework.geo.options;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes18.dex */
public class GeoSearchByCoordinatesOptions {
    private final int maxResults;

    public static class Builder {
        private static final int DEFAULT_MAX_RESULTS_LIMIT = 50;
        private int maxResults = 50;

        @NonNull
        public GeoSearchByCoordinatesOptions build() {
            return new GeoSearchByCoordinatesOptions(this);
        }

        @NonNull
        public Builder maxResults(int i2) {
            this.maxResults = i2;
            return this;
        }
    }

    public GeoSearchByCoordinatesOptions(Builder builder) {
        this.maxResults = builder.maxResults;
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }

    @NonNull
    public static GeoSearchByCoordinatesOptions defaults() {
        return builder().build();
    }

    public int getMaxResults() {
        return this.maxResults;
    }
}
