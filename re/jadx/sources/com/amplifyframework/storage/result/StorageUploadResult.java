package com.amplifyframework.storage.result;

import androidx.annotation.NonNull;
import androidx.core.util.ObjectsCompat;
import com.amplifyframework.annotations.InternalAmplifyApi;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public class StorageUploadResult extends StorageTransferResult {
    private final String key;
    private final String path;

    @InternalAmplifyApi
    public StorageUploadResult(String str, String str2) {
        this.path = str;
        this.key = str2;
    }

    @NonNull
    @Deprecated
    public static StorageUploadResult fromKey(@NonNull String str) {
        Objects.requireNonNull(str);
        return new StorageUploadResult(str, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            StorageUploadResult storageUploadResult = (StorageUploadResult) obj;
            if (ObjectsCompat.equals(this.key, storageUploadResult.key) && ObjectsCompat.equals(this.path, storageUploadResult.path)) {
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
        String str = this.key;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }
}
