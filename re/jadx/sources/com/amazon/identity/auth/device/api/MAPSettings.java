package com.amazon.identity.auth.device.api;

import android.content.Context;
import com.amazon.identity.auth.device.y6;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public class MAPSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y6 f1272a;

    /* JADX INFO: compiled from: DCP */
    public enum StorageKeys {
        DOMAIN
    }

    public MAPSettings(Context context) {
        this.f1272a = y6.a(context, "map_shared_context_storage");
    }

    public String getDomain() {
        return this.f1272a.d(StorageKeys.DOMAIN.name());
    }

    public void setDomain(String str) {
        this.f1272a.a(StorageKeys.DOMAIN.name(), str);
    }
}
