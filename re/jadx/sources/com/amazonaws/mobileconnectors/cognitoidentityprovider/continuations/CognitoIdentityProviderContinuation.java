package com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations;

/* JADX INFO: loaded from: classes18.dex */
public interface CognitoIdentityProviderContinuation<T> {
    void continueTask();

    T getParameters();
}
