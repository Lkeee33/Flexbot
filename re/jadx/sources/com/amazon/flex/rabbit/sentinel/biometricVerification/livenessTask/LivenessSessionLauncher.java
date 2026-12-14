package com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask;

import com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model.SessionInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: LivenessSessionLauncher.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b`\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/LivenessSessionLauncher;", "", "launch", "", "sessionInfo", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/SessionInfo;", "onResult", "Lkotlin/Function1;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/LivenessSessionResult;", "remove", "removeOrphanedFragment", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LivenessSessionLauncher {
    void launch(SessionInfo sessionInfo, Function1<? super LivenessSessionResult, Unit> onResult);

    void remove();

    boolean removeOrphanedFragment();
}
