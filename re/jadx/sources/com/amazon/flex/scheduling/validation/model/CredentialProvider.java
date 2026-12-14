package com.amazon.flex.scheduling.validation.model;

import com.amplifyframework.auth.AWSCredentials;
import com.amplifyframework.auth.AWSCredentialsProvider;
import com.amplifyframework.auth.AuthException;
import com.amplifyframework.core.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CredentialProvider.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/validation/model/CredentialProvider;", "Lcom/amplifyframework/auth/AWSCredentialsProvider;", "Lcom/amplifyframework/auth/AWSCredentials;", "accessKeyId", "", "secretAccessKey", "sessionToken", "expiration", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "fetchAWSCredentials", "", "onSuccess", "Lcom/amplifyframework/core/Consumer;", "onError", "Lcom/amplifyframework/auth/AuthException;", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CredentialProvider implements AWSCredentialsProvider<AWSCredentials> {
    private final String accessKeyId;
    private final long expiration;
    private final String secretAccessKey;
    private final String sessionToken;

    public CredentialProvider(String accessKeyId, String secretAccessKey, String sessionToken, long j2) {
        Intrinsics.checkNotNullParameter(accessKeyId, "accessKeyId");
        Intrinsics.checkNotNullParameter(secretAccessKey, "secretAccessKey");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        this.accessKeyId = accessKeyId;
        this.secretAccessKey = secretAccessKey;
        this.sessionToken = sessionToken;
        this.expiration = j2;
    }

    @Override // com.amplifyframework.auth.AWSCredentialsProvider
    public void fetchAWSCredentials(Consumer<AWSCredentials> onSuccess, Consumer<AuthException> onError) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        AWSCredentials aWSCredentialsCreateAWSCredentials = AWSCredentials.INSTANCE.createAWSCredentials(this.accessKeyId, this.secretAccessKey, this.sessionToken, Long.valueOf(this.expiration));
        Intrinsics.checkNotNull(aWSCredentialsCreateAWSCredentials);
        onSuccess.accept(aWSCredentialsCreateAWSCredentials);
    }
}
