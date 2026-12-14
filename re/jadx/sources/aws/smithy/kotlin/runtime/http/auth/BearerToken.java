package aws.smithy.kotlin.runtime.http.auth;

import aws.smithy.kotlin.runtime.identity.Identity;

/* JADX INFO: compiled from: BearerTokenProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface BearerToken extends Identity {
    String getToken();
}
