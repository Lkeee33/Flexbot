package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static o f3275a;

    public static synchronized o a(Context context) {
        try {
            if (f3275a == null) {
                m mVar = new m();
                Context contextA = com.google.android.play.integrity.internal.ae.a(context);
                contextA.getClass();
                mVar.f3269a = contextA;
                com.google.android.play.integrity.internal.ak.a(contextA, Context.class);
                f3275a = new o(mVar.f3269a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3275a;
    }
}
