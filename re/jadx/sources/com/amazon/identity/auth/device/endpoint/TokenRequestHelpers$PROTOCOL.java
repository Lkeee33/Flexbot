package com.amazon.identity.auth.device.endpoint;

import java.util.Locale;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public enum TokenRequestHelpers$PROTOCOL {
    HTTPS;

    @Override // java.lang.Enum
    public String toString() {
        return super.toString().toLowerCase(Locale.US) + "://";
    }
}
