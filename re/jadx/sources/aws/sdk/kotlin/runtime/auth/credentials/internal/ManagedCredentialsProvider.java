package aws.sdk.kotlin.runtime.auth.credentials.internal;

import aws.smithy.kotlin.runtime.auth.awscredentials.CloseableCredentialsProvider;
import aws.smithy.kotlin.runtime.auth.awscredentials.Credentials;
import aws.smithy.kotlin.runtime.collections.Attributes;
import aws.smithy.kotlin.runtime.io.SdkManagedCloseable;
import java.io.IOException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManagedCredentialsProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ManagedCredentialsProvider extends SdkManagedCloseable implements CloseableCredentialsProvider {
    public final CloseableCredentialsProvider delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManagedCredentialsProvider(CloseableCredentialsProvider delegate) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.delegate.close();
    }

    @Override // aws.smithy.kotlin.runtime.identity.IdentityProvider
    public final Object resolve(Attributes attributes, Continuation<? super Credentials> continuation) {
        return this.delegate.resolve(attributes, continuation);
    }
}
