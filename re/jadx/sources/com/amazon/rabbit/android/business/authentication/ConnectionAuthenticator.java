package com.amazon.rabbit.android.business.authentication;

import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes28.dex */
public interface ConnectionAuthenticator {
    HttpURLConnection getAuthenticatedConnection(HttpURLConnection httpURLConnection) throws AuthenticatorException;
}
