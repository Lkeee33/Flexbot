package com.google.android.play.core.appupdate.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.withpersona.sdk2.inquiry.steps.ui.components.Option;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: com.google.android.play:app-update@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class zzo implements OnCompleteListener {
    public final Object zza;
    public final Object zzb;

    public /* synthetic */ zzo(zzx zzxVar, TaskCompletionSource taskCompletionSource) {
        this.zza = zzxVar;
        this.zzb = taskCompletionSource;
    }

    public zzo(Option option) {
        this(option == null ? CollectionsKt__CollectionsKt.emptyList() : CollectionsKt__CollectionsJVMKt.listOf(option));
    }

    public zzo(List initialValue) {
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(initialValue);
        this.zza = MutableStateFlow;
        this.zzb = FlowKt.drop(MutableStateFlow, 1);
    }

    public List getValue() {
        return (List) ((MutableStateFlow) this.zza).getValue();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        zzx zzxVar = (zzx) this.zza;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.zzb;
        synchronized (zzxVar.zzg) {
            zzxVar.zzf.remove(taskCompletionSource);
        }
    }

    public void setValue(List value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ((MutableStateFlow) this.zza).setValue(value);
    }
}
