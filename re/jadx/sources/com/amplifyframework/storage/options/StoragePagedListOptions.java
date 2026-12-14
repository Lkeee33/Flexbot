package com.amplifyframework.storage.options;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes18.dex */
public class StoragePagedListOptions extends StorageOptions {
    private String nextToken;
    private int pageSize;
    private SubpathStrategy subpathStrategy;

    public static class Builder<B extends Builder<B>> extends StorageOptions.Builder<B, StoragePagedListOptions> {
        private String nextToken;
        private int pageSize;
        private SubpathStrategy subpathStrategy;

        @Override // com.amplifyframework.storage.options.StorageOptions.Builder
        @NonNull
        @SuppressLint({"SyntheticAccessor"})
        public StoragePagedListOptions build() {
            return new StoragePagedListOptions(this);
        }

        public B setNextToken(String str) {
            this.nextToken = str;
            return this;
        }

        public B setPageSize(int i2) {
            this.pageSize = i2;
            return this;
        }

        public B setSubpathStrategy(SubpathStrategy subpathStrategy) {
            this.subpathStrategy = subpathStrategy;
            return this;
        }
    }

    public StoragePagedListOptions(Builder<?> builder) {
        super(builder.getAccessLevel(), builder.getTargetIdentityId(), builder.getBucket());
        this.pageSize = ((Builder) builder).pageSize;
        this.nextToken = ((Builder) builder).nextToken;
        this.subpathStrategy = ((Builder) builder).subpathStrategy;
    }

    public static Builder<?> builder() {
        return new Builder<>();
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public SubpathStrategy getSubpathStrategy() {
        return this.subpathStrategy;
    }
}
