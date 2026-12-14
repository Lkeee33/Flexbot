package com.google.android.play.integrity.internal;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f3278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3279b;

    public a(IBinder iBinder, String str) {
        this.f3278a = iBinder;
        this.f3279b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3278a;
    }
}
