package com.amplifyframework.storage.result;

import androidx.annotation.NonNull;
import androidx.core.util.ObjectsCompat;
import com.amplifyframework.annotations.InternalAmplifyApi;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public final class StorageUploadFileResult extends StorageUploadResult {
    @InternalAmplifyApi
    public StorageUploadFileResult(@NonNull String str, @NonNull String str2) {
        super(str, str2);
    }

    @NonNull
    @Deprecated
    public static StorageUploadFileResult fromKey(@NonNull String str) {
        Objects.requireNonNull(str);
        return new StorageUploadFileResult(str, str);
    }

    @Override // com.amplifyframework.storage.result.StorageUploadResult
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && StorageUploadFileResult.class == obj.getClass()) {
            StorageUploadFileResult storageUploadFileResult = (StorageUploadFileResult) obj;
            if (ObjectsCompat.equals(super.getKey(), storageUploadFileResult.getKey()) && ObjectsCompat.equals(super.getPath(), storageUploadFileResult.getPath())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.amplifyframework.storage.result.StorageUploadResult
    public int hashCode() {
        return super.hashCode();
    }
}
