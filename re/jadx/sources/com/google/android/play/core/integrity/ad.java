package com.google.android.play.core.integrity;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import com.amazon.mobile.attestation.HeaderName;
import com.google.android.play.integrity.internal.ac;
import com.google.android.play.integrity.internal.ag;
import com.google.android.play.integrity.internal.d;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class ad {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.play.integrity.internal.q f3222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3223c;

    public ad(Context context, com.google.android.play.integrity.internal.q qVar) {
        this.f3223c = context.getPackageName();
        this.f3222b = qVar;
        if (ag.a(context)) {
            new ac(context, qVar, "IntegrityService", ae.f3224a, new com.google.android.play.integrity.internal.x() { // from class: com.google.android.play.core.integrity.aa
                @Override // com.google.android.play.integrity.internal.x
                public final Object a(IBinder iBinder) {
                    return com.google.android.play.integrity.internal.m.b(iBinder);
                }
            });
        } else {
            qVar.a(new Object[0]);
        }
    }

    public static /* bridge */ /* synthetic */ Bundle a(ad adVar, byte[] bArr, Long l2, Parcelable parcelable) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", adVar.f3223c);
        bundle.putByteArray(HeaderName.NONCE_PARAM, bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 2);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l2 != null) {
            bundle.putLong("cloud.prj", l2.longValue());
        }
        ArrayList arrayList = new ArrayList();
        d.b(3, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(d.a(arrayList)));
        return bundle;
    }
}
