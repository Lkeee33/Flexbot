package com.amplifyframework.storage.operation;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amplifyframework.core.Consumer;
import com.amplifyframework.storage.StorageException;
import com.amplifyframework.storage.result.StorageTransferProgress;
import com.amplifyframework.storage.result.StorageUploadInputStreamResult;
import java.util.UUID;

/* JADX INFO: loaded from: classes18.dex */
public abstract class StorageUploadInputStreamOperation<R> extends StorageUploadOperation<R, StorageUploadInputStreamResult> {
    public StorageUploadInputStreamOperation(@Nullable R r2) {
        this(r2, UUID.randomUUID().toString(), null, null, null);
    }

    public StorageUploadInputStreamOperation(@Nullable R r2, @NonNull String str, @Nullable Consumer<StorageTransferProgress> consumer, @Nullable Consumer<StorageUploadInputStreamResult> consumer2, @Nullable Consumer<StorageException> consumer3) {
        super(r2, str, consumer, consumer2, consumer3);
    }

    @Override // com.amplifyframework.storage.operation.StorageUploadOperation, com.amplifyframework.storage.operation.StorageTransferOperation
    public void setOnSuccess(@Nullable Consumer<StorageUploadInputStreamResult> consumer) {
        super.setOnSuccess(consumer);
    }
}
