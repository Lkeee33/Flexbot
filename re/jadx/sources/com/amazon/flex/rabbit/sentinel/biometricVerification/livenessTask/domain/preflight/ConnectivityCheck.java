package com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.domain.preflight;

import android.annotation.SuppressLint;
import android.net.ConnectivityManager;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model.LivenessRequest;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectivityCheck.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0097@¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/domain/preflight/ConnectivityCheck;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/domain/preflight/PreflightCheck;", "connectivityManager", "Landroid/net/ConnectivityManager;", "<init>", "(Landroid/net/ConnectivityManager;)V", "validate", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ConnectivityCheck implements PreflightCheck {
    public static final int $stable = 8;
    private final ConnectivityManager connectivityManager;

    public ConnectivityCheck(ConnectivityManager connectivityManager) {
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        this.connectivityManager = connectivityManager;
    }

    @Override // com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.domain.preflight.PreflightCheck
    public /* bridge */ LivenessRequest getReportableError() {
        return super.getReportableError();
    }

    @Override // com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.domain.preflight.PreflightCheck
    @SuppressLint({"MissingPermission"})
    public Object validate(Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(this.connectivityManager.getActiveNetwork() != null);
    }
}
