package aws.smithy.kotlin.runtime.auth.awscredentials;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: CredentialsProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class CredentialsProviderKt {
    public static final String getSimpleClassName(CredentialsProvider credentialsProvider) {
        Intrinsics.checkNotNullParameter(credentialsProvider, "<this>");
        String simpleName = Reflection.getOrCreateKotlinClass(credentialsProvider.getClass()).getSimpleName();
        return simpleName == null ? "AnonymousCredentialsProvider" : simpleName;
    }
}
