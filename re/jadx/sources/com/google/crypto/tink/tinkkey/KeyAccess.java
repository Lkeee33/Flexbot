package com.google.crypto.tink.tinkkey;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class KeyAccess {
    public final boolean canAccessSecret;

    public KeyAccess(boolean z2) {
        this.canAccessSecret = z2;
    }

    public static KeyAccess publicAccess() {
        return new KeyAccess(false);
    }

    public static KeyAccess secretAccess() {
        return new KeyAccess(true);
    }
}
