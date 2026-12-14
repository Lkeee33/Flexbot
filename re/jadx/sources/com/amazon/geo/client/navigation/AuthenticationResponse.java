package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class AuthenticationResponse {
    final String mToken;

    public AuthenticationResponse(String str) {
        this.mToken = str;
    }

    public String getToken() {
        return this.mToken;
    }

    public String toString() {
        return G$$ExternalSyntheticOutline0.m(new StringBuilder("AuthenticationResponse{mToken="), this.mToken, VectorFormat.DEFAULT_SUFFIX);
    }
}
