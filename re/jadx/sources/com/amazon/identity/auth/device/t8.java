package com.amazon.identity.auth.device;

import android.text.TextUtils;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class t8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2605c;

    public t8(String str, String str2, String str3) {
        this.f2603a = TextUtils.isEmpty(str) ? "Unrecognized" : str;
        this.f2604b = TextUtils.isEmpty(str2) ? "Unrecognized" : str2;
        this.f2605c = TextUtils.isEmpty(str3) ? "No error index" : str3;
    }
}
