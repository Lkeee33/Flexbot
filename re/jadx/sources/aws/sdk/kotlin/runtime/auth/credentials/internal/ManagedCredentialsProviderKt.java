package aws.sdk.kotlin.runtime.auth.credentials.internal;

import aws.smithy.kotlin.runtime.auth.awscredentials.CloseableCredentialsProvider;
import aws.smithy.kotlin.runtime.auth.awscredentials.CredentialsProvider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManagedCredentialsProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ManagedCredentialsProviderKt {
    public static final CredentialsProvider manage(CloseableCredentialsProvider closeableCredentialsProvider) {
        Intrinsics.checkNotNullParameter(closeableCredentialsProvider, "<this>");
        return closeableCredentialsProvider instanceof ManagedCredentialsProvider ? closeableCredentialsProvider : new ManagedCredentialsProvider(closeableCredentialsProvider);
    }
}
