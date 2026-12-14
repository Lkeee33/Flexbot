package com.amazon.identity.auth.device;

import android.text.TextUtils;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class j extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f1938d;

    public j(String str, String str2) {
        this.f1938d = new b(str, str2);
    }

    @Override // com.amazon.identity.auth.device.h
    public final b a() {
        return this.f1938d;
    }

    @Override // com.amazon.identity.auth.device.h
    public final boolean d() {
        return TextUtils.isEmpty(this.f1938d.b()) || TextUtils.isEmpty(this.f1938d.a());
    }
}
