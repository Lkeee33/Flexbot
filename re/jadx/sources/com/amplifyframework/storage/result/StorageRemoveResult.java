package com.amplifyframework.storage.result;

import androidx.annotation.NonNull;
import androidx.core.util.ObjectsCompat;
import com.amplifyframework.annotations.InternalAmplifyApi;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public final class StorageRemoveResult {
    private final String key;
    private final String path;

    @InternalAmplifyApi
    public StorageRemoveResult(String str, String str2) {
        this.path = str;
        this.key = str2;
    }

    @NonNull
    @Deprecated
    public static StorageRemoveResult fromKey(@NonNull String str) {
        Objects.requireNonNull(str);
        return new StorageRemoveResult(str, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && StorageRemoveResult.class == obj.getClass()) {
            StorageRemoveResult storageRemoveResult = (StorageRemoveResult) obj;
            if (ObjectsCompat.equals(this.path, storageRemoveResult.path) && ObjectsCompat.equals(this.key, storageRemoveResult.key)) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    @Deprecated
    public String getKey() {
        return this.key;
    }

    @NonNull
    public String getPath() {
        return this.path;
    }

    public int hashCode() {
        return Objects.hash(this.path, this.key);
    }
}
