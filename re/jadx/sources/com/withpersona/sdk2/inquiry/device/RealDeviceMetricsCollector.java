package com.withpersona.sdk2.inquiry.device;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceMetricsCollector.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/device/RealDeviceMetricsCollector;", "Lcom/withpersona/sdk2/inquiry/device/DeviceMetricsCollector;", "Landroid/content/Context;", "context", "Lcom/withpersona/sdk2/inquiry/device/PhoneCallMonitor;", "phoneCallMonitor", "<init>", "(Landroid/content/Context;Lcom/withpersona/sdk2/inquiry/device/PhoneCallMonitor;)V", "device_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RealDeviceMetricsCollector implements DeviceMetricsCollector {
    public final Context context;
    public final PhoneCallMonitor phoneCallMonitor;

    @Inject
    public RealDeviceMetricsCollector(Context context, PhoneCallMonitor phoneCallMonitor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(phoneCallMonitor, "phoneCallMonitor");
        this.context = context;
        this.phoneCallMonitor = phoneCallMonitor;
    }

    @Override // com.withpersona.sdk2.inquiry.device.DeviceMetricsCollector
    public final DeviceMetrics collect() {
        Object objM21538constructorimpl;
        Object objM21538constructorimpl2;
        Object objM21538constructorimpl3;
        Object objM21538constructorimpl4;
        try {
            Result.Companion companion = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(Long.valueOf(SystemClock.elapsedRealtime()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m21544isFailureimpl(objM21538constructorimpl)) {
            objM21538constructorimpl = null;
        }
        Long l2 = (Long) objM21538constructorimpl;
        try {
            Object systemService = this.context.getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
            objM21538constructorimpl2 = Result.m21538constructorimpl(Long.valueOf(memoryInfo.totalMem));
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            objM21538constructorimpl2 = Result.m21538constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m21544isFailureimpl(objM21538constructorimpl2)) {
            objM21538constructorimpl2 = null;
        }
        Long l3 = (Long) objM21538constructorimpl2;
        try {
            objM21538constructorimpl3 = Result.m21538constructorimpl(Long.valueOf(new StatFs(Environment.getDataDirectory().getPath()).getAvailableBytes()));
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            objM21538constructorimpl3 = Result.m21538constructorimpl(ResultKt.createFailure(th3));
        }
        Long l4 = (Long) (Result.m21544isFailureimpl(objM21538constructorimpl3) ? null : objM21538constructorimpl3);
        try {
            objM21538constructorimpl4 = Result.m21538constructorimpl(this.phoneCallMonitor.getStatus());
        } catch (Throwable th4) {
            Result.Companion companion5 = Result.Companion;
            objM21538constructorimpl4 = Result.m21538constructorimpl(ResultKt.createFailure(th4));
        }
        PhoneCallStatus phoneCallStatus = PhoneCallStatus.UNAVAILABLE;
        if (Result.m21544isFailureimpl(objM21538constructorimpl4)) {
            objM21538constructorimpl4 = phoneCallStatus;
        }
        return new DeviceMetrics(l2, l3, l4, (PhoneCallStatus) objM21538constructorimpl4);
    }
}
