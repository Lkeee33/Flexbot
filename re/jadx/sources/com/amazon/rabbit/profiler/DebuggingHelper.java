package com.amazon.rabbit.profiler;

import android.os.Looper;
import android.util.Log;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import com.amazon.mobile.attestation.AttestationMetricFlag;
import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazon.rabbit.android.util.TimeLoggerUtils;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DebuggingHelper.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0003J\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0003J\u0014\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/profiler/DebuggingHelper;", "", AttestationMetricFlag.CALLER, "", "<init>", "(Ljava/lang/String;)V", Extras.INSTANT_OFFER_START_TIME, "", "previousTime", "startMemory", "lastMemory", "measureTime", "tag", "finalTime", "isMainThread", "", "getMemoryUsage", "", "getMemory", "Lkotlin/Pair;", "Companion", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DebuggingHelper {
    private static final long BYTES_TO_MB_RATIO = 1048576;
    private static final String TAG = "DebuggingHelper";
    private final String caller;
    private long lastMemory;
    private long previousTime;
    private long startMemory;
    private final long startTime;
    public static final int $stable = 8;

    public DebuggingHelper(String caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        this.caller = caller;
        this.startTime = System.currentTimeMillis();
        this.previousTime = System.currentTimeMillis();
        long jLongValue = getMemory().first.longValue();
        this.startMemory = jLongValue;
        this.lastMemory = jLongValue;
    }

    private final Pair<Long, Long> getMemory() {
        Runtime runtime = Runtime.getRuntime();
        return new Pair<>(Long.valueOf((runtime.totalMemory() - runtime.freeMemory()) / 1048576), Long.valueOf(runtime.maxMemory() / 1048576));
    }

    public final long finalTime() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = jCurrentTimeMillis - this.startTime;
        String time = TimeLoggerUtils.INSTANCE.formatTime(j2);
        Log.i(TAG, this.caller + " completed in " + time);
        this.previousTime = jCurrentTimeMillis;
        return j2;
    }

    public final int getMemoryUsage(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Pair<Long, Long> memory = getMemory();
        long jLongValue = memory.first.longValue();
        long jLongValue2 = memory.second.longValue();
        long j2 = jLongValue - this.startMemory;
        long j3 = jLongValue - this.lastMemory;
        this.lastMemory = jLongValue;
        String str = this.caller;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(":");
        sb.append(tag);
        sb.append(" Current: ");
        sb.append(jLongValue);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j2, "MB. Start delta ", "MB/Last step delta ", sb);
        sb.append(j3);
        FloatFloatMap$$ExternalSyntheticOutline1.m(jLongValue2 - jLongValue, "MB. Heap ", "MB/", sb);
        sb.append(jLongValue2);
        sb.append("MB");
        Log.i(TAG, sb.toString());
        return (int) jLongValue;
    }

    public final void isMainThread(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            Log.i(TAG, this.caller + ":" + tag + " is on main thread");
            return;
        }
        Log.i(TAG, this.caller + ":" + tag + " is running in background");
    }

    public final long measureTime(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = jCurrentTimeMillis - this.startTime;
        TimeLoggerUtils timeLoggerUtils = TimeLoggerUtils.INSTANCE;
        String time = timeLoggerUtils.formatTime(j2);
        StringBuilder sbM = FontRequest$$ExternalSyntheticOutline0.m(this.caller, ":", tag, " took ", timeLoggerUtils.formatTime(jCurrentTimeMillis - this.previousTime));
        sbM.append(". Total since start: ");
        sbM.append(time);
        Log.i(TAG, sbM.toString());
        this.previousTime = jCurrentTimeMillis;
        return j2;
    }
}
