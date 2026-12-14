package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.gms.tasks.zzw;
import com.google.android.play.integrity.internal.ac;
import com.google.android.play.integrity.internal.u;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class al implements StandardIntegrityManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ax f3230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bd f3231b;

    public al(ax axVar, bd bdVar) {
        this.f3230a = axVar;
        this.f3231b = bdVar;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager
    public final Task<StandardIntegrityManager.StandardIntegrityTokenProvider> prepareIntegrityToken(final StandardIntegrityManager.PrepareIntegrityTokenRequest prepareIntegrityTokenRequest) {
        long jA = prepareIntegrityTokenRequest.a();
        ax axVar = this.f3230a;
        axVar.f3252b.c("warmUpIntegrityToken(%s)", Long.valueOf(jA));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ac acVar = axVar.f3251a;
        ar arVar = new ar(axVar, taskCompletionSource, jA, taskCompletionSource);
        acVar.getClass();
        acVar.c().post(new u(acVar, taskCompletionSource, taskCompletionSource, arVar));
        return taskCompletionSource.zza.onSuccessTask(new SuccessContinuation() { // from class: com.google.android.play.core.integrity.ak
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                final bd bdVar = this.f3228a.f3231b;
                final long jA2 = prepareIntegrityTokenRequest.a();
                final long jLongValue = ((Long) obj).longValue();
                return Tasks.forResult(new StandardIntegrityManager.StandardIntegrityTokenProvider() { // from class: com.google.android.play.core.integrity.bc
                    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityTokenProvider
                    public final zzw request(StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest) {
                        ax axVar2 = bdVar.f3262a;
                        String strA = standardIntegrityTokenRequest.a();
                        com.google.android.play.integrity.internal.q qVar = axVar2.f3252b;
                        long j2 = jLongValue;
                        qVar.c("requestExpressIntegrityToken(%s)", Long.valueOf(j2));
                        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                        ac acVar2 = axVar2.f3251a;
                        as asVar = new as(axVar2, taskCompletionSource2, strA, jA2, j2, taskCompletionSource2);
                        acVar2.getClass();
                        acVar2.c().post(new u(acVar2, taskCompletionSource2, taskCompletionSource2, asVar));
                        return taskCompletionSource2.zza;
                    }
                });
            }
        });
    }
}
