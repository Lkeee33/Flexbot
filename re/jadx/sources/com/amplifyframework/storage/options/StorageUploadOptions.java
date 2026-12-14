package com.amplifyframework.storage.options;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.ObjectsCompat;
import com.amplifyframework.util.Immutable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public abstract class StorageUploadOptions extends StorageOptions {
    private final String contentType;
    private final Map<String, String> metadata;

    public static abstract class Builder<B extends Builder<B, O>, O extends StorageOptions> extends StorageOptions.Builder<B, O> {
        private String contentType;
        private Map<String, String> metadata = new HashMap();

        @NonNull
        public final B contentType(@Nullable String str) {
            this.contentType = str;
            return this;
        }

        @Nullable
        public final String getContentType() {
            return this.contentType;
        }

        @NonNull
        public final Map<String, String> getMetadata() {
            return Immutable.of(this.metadata);
        }

        @NonNull
        public final B metadata(@NonNull Map<String, String> map) {
            Objects.requireNonNull(map);
            this.metadata = new HashMap(map);
            return this;
        }
    }

    public <B extends Builder<B, O>, O extends StorageUploadOptions> StorageUploadOptions(Builder<B, O> builder) {
        super(builder.getAccessLevel(), builder.getTargetIdentityId(), builder.getBucket());
        this.contentType = builder.getContentType();
        this.metadata = builder.getMetadata();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StorageUploadOptions)) {
            return false;
        }
        StorageUploadOptions storageUploadOptions = (StorageUploadOptions) obj;
        return ObjectsCompat.equals(getAccessLevel(), storageUploadOptions.getAccessLevel()) && ObjectsCompat.equals(getTargetIdentityId(), storageUploadOptions.getTargetIdentityId()) && ObjectsCompat.equals(getContentType(), storageUploadOptions.getContentType()) && ObjectsCompat.equals(getMetadata(), storageUploadOptions.getMetadata()) && ObjectsCompat.equals(getBucket(), storageUploadOptions.getBucket());
    }

    @Nullable
    public String getContentType() {
        return this.contentType;
    }

    @NonNull
    public Map<String, String> getMetadata() {
        return Immutable.of(this.metadata);
    }

    public int hashCode() {
        return ObjectsCompat.hash(getAccessLevel(), getTargetIdentityId(), getContentType(), getMetadata(), getBucket());
    }

    @NonNull
    public String toString() {
        return "StorageUploadOptions {accessLevel=" + getAccessLevel() + ", targetIdentityId=" + getTargetIdentityId() + ", contentType=" + getContentType() + ", metadata=" + getMetadata() + ", bucket=" + getBucket() + AbstractJsonLexerKt.END_OBJ;
    }
}
