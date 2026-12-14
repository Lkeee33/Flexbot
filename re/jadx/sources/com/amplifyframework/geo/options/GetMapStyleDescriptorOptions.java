package com.amplifyframework.geo.options;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public final class GetMapStyleDescriptorOptions {
    private final String mapName;

    public static final class Builder {
        private String mapName;

        private Builder() {
        }

        public /* synthetic */ Builder(int i2) {
            this();
        }

        @NonNull
        public GetMapStyleDescriptorOptions build() {
            return new GetMapStyleDescriptorOptions(this, 0);
        }

        @NonNull
        public Builder mapName(@NonNull String str) {
            Objects.requireNonNull(str);
            this.mapName = str;
            return this;
        }
    }

    private GetMapStyleDescriptorOptions(Builder builder) {
        this.mapName = builder.mapName;
    }

    public /* synthetic */ GetMapStyleDescriptorOptions(Builder builder, int i2) {
        this(builder);
    }

    @NonNull
    public static Builder builder() {
        return new Builder(0);
    }

    @NonNull
    public static GetMapStyleDescriptorOptions defaults() {
        return builder().build();
    }

    @Nullable
    public String getMapName() {
        return this.mapName;
    }
}
