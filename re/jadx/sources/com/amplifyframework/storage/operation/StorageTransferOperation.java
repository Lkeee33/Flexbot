package com.amplifyframework.storage.operation;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amplifyframework.core.Consumer;
import com.amplifyframework.core.async.AmplifyOperation;
import com.amplifyframework.core.async.Cancelable;
import com.amplifyframework.core.async.Resumable;
import com.amplifyframework.core.category.CategoryType;
import com.amplifyframework.storage.StorageException;
import com.amplifyframework.storage.TransferState;
import com.amplifyframework.storage.result.StorageTransferProgress;
import com.amplifyframework.storage.result.StorageTransferResult;

/* JADX INFO: loaded from: classes18.dex */
public abstract class StorageTransferOperation<R, T extends StorageTransferResult> extends AmplifyOperation<R> implements Resumable, Cancelable {

    @Nullable
    private StorageException error;

    @Nullable
    private Consumer<StorageException> internalOnError;

    @Nullable
    private Consumer<StorageTransferProgress> onProgress;

    @Nullable
    private Consumer<T> onSuccess;

    @NonNull
    private final String transferId;

    @NonNull
    private TransferState transferState;

    public class InternalOnError implements Consumer<StorageException> {
        private Consumer<StorageException> onError;

        public InternalOnError(Consumer<StorageException> consumer) {
            this.onError = consumer;
        }

        @Override // com.amplifyframework.core.Consumer
        public void accept(@NonNull StorageException storageException) {
            StorageTransferOperation.this.setError(storageException);
            Consumer<StorageException> consumer = this.onError;
            if (consumer != null) {
                consumer.accept(storageException);
            }
        }
    }

    public StorageTransferOperation(@Nullable R r2, @NonNull String str, @Nullable Consumer<StorageTransferProgress> consumer, @Nullable Consumer<T> consumer2, @Nullable Consumer<StorageException> consumer3) {
        super(CategoryType.STORAGE, r2);
        this.transferId = str;
        this.onProgress = consumer;
        this.onSuccess = consumer2;
        this.internalOnError = new InternalOnError(consumer3);
    }

    public void clearAllListeners() {
        this.onProgress = null;
        this.onSuccess = null;
        this.internalOnError = null;
    }

    @NonNull
    public StorageException getError() {
        return this.error;
    }

    public Consumer<StorageException> getOnError() {
        return this.internalOnError;
    }

    public Consumer<StorageTransferProgress> getOnProgress() {
        return this.onProgress;
    }

    public Consumer<T> getOnSuccess() {
        return this.onSuccess;
    }

    @NonNull
    public String getTransferId() {
        return this.transferId;
    }

    @NonNull
    public abstract TransferState getTransferState();

    public void setError(@NonNull StorageException storageException) {
        this.error = storageException;
    }

    public void setOnError(@Nullable Consumer<StorageException> consumer) {
        if (consumer == null) {
            this.internalOnError = null;
            return;
        }
        this.internalOnError = new InternalOnError(consumer);
        if (getTransferState() == TransferState.FAILED) {
            if (this.error == null) {
                this.error = new StorageException("Something went wrong with your AWS S3 Storage transfer operation", new UnknownError("Reason unknown"), "Please re-queue the operation");
            }
            this.internalOnError.accept(this.error);
        }
    }

    public void setOnProgress(@Nullable Consumer<StorageTransferProgress> consumer) {
        this.onProgress = consumer;
    }

    public void setOnSuccess(@Nullable Consumer<T> consumer) {
        this.onSuccess = consumer;
    }

    public void setTransferState(@NonNull TransferState transferState) {
        this.transferState = transferState;
    }
}
