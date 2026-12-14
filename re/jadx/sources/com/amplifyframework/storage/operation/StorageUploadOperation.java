package com.amplifyframework.storage.operation;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amplifyframework.core.Consumer;
import com.amplifyframework.storage.StorageException;
import com.amplifyframework.storage.result.StorageTransferProgress;
import com.amplifyframework.storage.result.StorageUploadResult;
import java.util.UUID;

/* JADX INFO: loaded from: classes18.dex */
public abstract class StorageUploadOperation<R, T extends StorageUploadResult> extends StorageTransferOperation<R, T> {
    public StorageUploadOperation(@Nullable R r2) {
        this(r2, UUID.randomUUID().toString(), null, null, null);
    }

    public StorageUploadOperation(@Nullable R r2, @NonNull String str, @Nullable Consumer<StorageTransferProgress> consumer, @Nullable Consumer<T> consumer2, @Nullable Consumer<StorageException> consumer3) {
        super(r2, str, consumer, consumer2, consumer3);
    }

    @Override // com.amplifyframework.core.async.AmplifyOperation
    @Nullable
    public R getRequest() {
        return (R) super.getRequest();
    }

    @Override // com.amplifyframework.storage.operation.StorageTransferOperation
    public void setOnSuccess(@Nullable Consumer<T> consumer) {
        super.setOnSuccess(consumer);
    }
}
