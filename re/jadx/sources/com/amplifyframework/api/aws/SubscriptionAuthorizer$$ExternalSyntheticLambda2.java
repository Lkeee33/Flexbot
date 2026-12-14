package com.amplifyframework.api.aws;

import com.amplifyframework.api.aws.sigv4.FunctionAuthProvider;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class SubscriptionAuthorizer$$ExternalSyntheticLambda2 implements FunctionAuthProvider {
    @Override // com.amplifyframework.api.aws.sigv4.AuthProvider
    public final String getLatestAuthToken() {
        return SubscriptionAuthorizer.lambda$createHeaders$1();
    }
}
