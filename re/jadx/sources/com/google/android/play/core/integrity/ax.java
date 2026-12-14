package com.google.android.play.core.integrity;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.VisibleForTesting;
import com.amazon.mobile.attestation.HeaderName;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.ac;
import com.google.android.play.integrity.internal.d;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class ax {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    public final ac f3251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.play.integrity.internal.q f3252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TaskCompletionSource f3254d;

    public ax(Context context, com.google.android.play.integrity.internal.q qVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f3254d = taskCompletionSource;
        this.f3253c = context.getPackageName();
        this.f3252b = qVar;
        ac acVar = new ac(context, qVar, "ExpressIntegrityService", ay.f3255a, new com.google.android.play.integrity.internal.x() { // from class: com.google.android.play.core.integrity.ap
            @Override // com.google.android.play.integrity.internal.x
            public final Object a(IBinder iBinder) {
                return com.google.android.play.integrity.internal.h.b(iBinder);
            }
        });
        this.f3251a = acVar;
        acVar.c().post(new aq(this, taskCompletionSource, context));
    }

    public static /* bridge */ /* synthetic */ Bundle a(ax axVar, String str, long j2, long j3) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", axVar.f3253c);
        bundle.putLong("cloud.prj", j2);
        bundle.putString(HeaderName.NONCE_PARAM, str);
        bundle.putLong("warm.up.sid", j3);
        ArrayList arrayList = new ArrayList();
        d.b(5, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(d.a(arrayList)));
        return bundle;
    }

    public static /* bridge */ /* synthetic */ Bundle b(ax axVar, long j2) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", axVar.f3253c);
        bundle.putLong("cloud.prj", j2);
        ArrayList arrayList = new ArrayList();
        d.b(4, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(d.a(arrayList)));
        return bundle;
    }

    public static boolean g(ax axVar) {
        return axVar.f3254d.zza.isSuccessful() && !((Boolean) axVar.f3254d.zza.getResult()).booleanValue();
    }
}
