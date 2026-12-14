package com.amplifyframework.auth.result;

import java.time.Instant;
import kotlin.Metadata;

/* JADX INFO: compiled from: AuthListWebAuthnCredentialsResult.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amplifyframework/auth/result/AuthWebAuthnCredential;", "", "credentialId", "", "getCredentialId", "()Ljava/lang/String;", "friendlyName", "getFriendlyName", "relyingPartyId", "getRelyingPartyId", "createdAt", "Ljava/time/Instant;", "getCreatedAt", "()Ljava/time/Instant;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AuthWebAuthnCredential {
    Instant getCreatedAt();

    String getCredentialId();

    String getFriendlyName();

    String getRelyingPartyId();
}
