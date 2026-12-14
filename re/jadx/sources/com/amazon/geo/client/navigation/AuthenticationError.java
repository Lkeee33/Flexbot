package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class AuthenticationError {
    final String mMessage;

    public AuthenticationError(String str) {
        this.mMessage = str;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public String toString() {
        return G$$ExternalSyntheticOutline0.m(new StringBuilder("AuthenticationError{mMessage="), this.mMessage, VectorFormat.DEFAULT_SUFFIX);
    }
}
