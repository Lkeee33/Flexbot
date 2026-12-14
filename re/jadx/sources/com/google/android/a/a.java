package com.google.android.a;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: BaseProxy.java */
/* JADX INFO: loaded from: classes5.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f3211a;

    public a(IBinder iBinder) {
        this.f3211a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3211a;
    }
}
