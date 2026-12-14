package com.amazonaws.auth;

/* JADX INFO: loaded from: classes18.dex */
public interface AWSCredentialsProvider {
    AWSCredentials getCredentials();

    void refresh();
}
