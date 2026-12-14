package com.amplifyframework.storage.result;

import androidx.annotation.NonNull;
import androidx.core.util.ObjectsCompat;
import com.amplifyframework.annotations.InternalAmplifyApi;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public final class StorageUploadInputStreamResult extends StorageUploadResult {
    @InternalAmplifyApi
    public StorageUploadInputStreamResult(String str, String str2) {
        super(str, str2);
    }

    @NonNull
    @Deprecated
    public static StorageUploadInputStreamResult fromKey(@NonNull String str) {
        Objects.requireNonNull(str);
        return new StorageUploadInputStreamResult(str, str);
    }

    @Override // com.amplifyframework.storage.result.StorageUploadResult
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && StorageUploadInputStreamResult.class == obj.getClass() && ObjectsCompat.equals(super.getKey(), ((StorageUploadInputStreamResult) obj).getKey()) && ObjectsCompat.equals(super.getPath(), getPath());
    }

    @Override // com.amplifyframework.storage.result.StorageUploadResult
    public int hashCode() {
        return super.hashCode();
    }
}
