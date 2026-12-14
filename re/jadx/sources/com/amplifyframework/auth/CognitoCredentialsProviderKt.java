package com.amplifyframework.auth;

import kotlin.Metadata;

/* JADX INFO: compiled from: CognitoCredentialsProvider.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"toAWSAuthSession", "Lcom/amplifyframework/auth/AWSAuthSessionBehavior;", "Lcom/amplifyframework/auth/AuthSession;", "aws-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CognitoCredentialsProviderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final AWSAuthSessionBehavior<?> toAWSAuthSession(AuthSession authSession) {
        if (authSession instanceof AWSAuthSessionBehavior) {
            return (AWSAuthSessionBehavior) authSession;
        }
        return null;
    }
}
