package com.amazon.rabbit.android.presentation.reactnative.perf;

import com.amazon.rabbit.android.presentation.reactnative.SandboxScenarioBroadcastReceiver;
import kotlin.Metadata;

/* JADX INFO: compiled from: HostDestroyedEmitter.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JK\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH&¢\u0006\u0002\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/perf/HostDestroyedEmitterApi;", "", "emit", "", "reason", "", "surfaceLive", "", "isInternal", SandboxScenarioBroadcastReceiver.EXTRA_MODULE, "surfaceCount", "", "msSinceStart", "", "msSinceResume", "(Ljava/lang/String;ZZLjava/lang/String;ILjava/lang/Long;Ljava/lang/Long;)V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HostDestroyedEmitterApi {
    void emit(String reason, boolean surfaceLive, boolean isInternal, String module, int surfaceCount, Long msSinceStart, Long msSinceResume);
}
