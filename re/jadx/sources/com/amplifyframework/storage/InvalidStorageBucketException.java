package com.amplifyframework.storage;

import com.amplifyframework.AmplifyException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvalidStorageBucketException.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/amplifyframework/storage/InvalidStorageBucketException;", "Lcom/amplifyframework/AmplifyException;", "message", "", "recoverySuggestion", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InvalidStorageBucketException extends AmplifyException {
    /* JADX WARN: Multi-variable type inference failed */
    public InvalidStorageBucketException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidStorageBucketException(String message, String recoverySuggestion) {
        super(message, recoverySuggestion);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(recoverySuggestion, "recoverySuggestion");
    }

    public /* synthetic */ InvalidStorageBucketException(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "Unable to find bucket from name in Amplify Outputs." : str, (i2 & 2) != 0 ? "Ensure the bucket name used is available in Amplify Outputs." : str2);
    }
}
