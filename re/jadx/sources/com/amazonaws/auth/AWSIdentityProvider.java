package com.amazonaws.auth;

/* JADX INFO: loaded from: classes18.dex */
public interface AWSIdentityProvider {
    String getToken();

    String refresh();
}
