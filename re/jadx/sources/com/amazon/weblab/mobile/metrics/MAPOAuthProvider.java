package com.amazon.weblab.mobile.metrics;

import com.amazon.minerva.client.common.transport.OAuthProvider;

/* JADX INFO: loaded from: classes18.dex */
public class MAPOAuthProvider implements OAuthProvider {
    @Override // com.amazon.minerva.client.common.transport.OAuthProvider
    public String getAccessToken() throws Exception {
        throw new Exception("WEBLAB: use unauthenticated endpoint");
    }
}
