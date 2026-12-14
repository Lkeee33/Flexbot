package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static s f3227a;

    public static synchronized s a(Context context) {
        try {
            if (f3227a == null) {
                q qVar = new q();
                Context contextA = com.google.android.play.integrity.internal.ae.a(context);
                contextA.getClass();
                qVar.f3273a = contextA;
                com.google.android.play.integrity.internal.ak.a(contextA, Context.class);
                f3227a = new s(qVar.f3273a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3227a;
    }
}
