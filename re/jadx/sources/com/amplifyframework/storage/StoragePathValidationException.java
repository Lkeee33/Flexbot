package com.amplifyframework.storage;

import com.amplifyframework.AmplifyException;
import com.amplifyframework.annotations.InternalAmplifyApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StoragePathValidationException.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/amplifyframework/storage/StoragePathValidationException;", "Lcom/amplifyframework/AmplifyException;", "message", "", "recoverySuggestion", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Companion", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StoragePathValidationException extends AmplifyException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @InternalAmplifyApi
    public StoragePathValidationException(String message, String recoverySuggestion) {
        super(message, recoverySuggestion);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(recoverySuggestion, "recoverySuggestion");
    }
}
