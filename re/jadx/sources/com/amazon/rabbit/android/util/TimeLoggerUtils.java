package com.amazon.rabbit.android.util;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazonaws.services.s3.model.InstructionFileId;
import kotlin.Metadata;

/* JADX INFO: compiled from: TimeLoggerUtils.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/util/TimeLoggerUtils;", "", "<init>", "()V", "MILLISECONDS_IN_A_MINUTE", "", "formatTime", "", "milliseconds", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeLoggerUtils {
    public static final int $stable = 0;
    public static final TimeLoggerUtils INSTANCE = new TimeLoggerUtils();
    private static final int MILLISECONDS_IN_A_MINUTE = 60000;

    private TimeLoggerUtils() {
    }

    public final String formatTime(long milliseconds) {
        long j2 = 60000;
        long j3 = milliseconds / j2;
        long j4 = 1000;
        long j5 = (milliseconds % j2) / j4;
        long j6 = milliseconds % j4;
        if (j3 > 0 && j5 > 0) {
            return j3 + "m " + j5 + "s";
        }
        if (j3 > 0) {
            return j3 + "m";
        }
        if (j5 > 0 && j6 > 0) {
            return j5 + InstructionFileId.DOT + (j6 / ((long) 100)) + "s";
        }
        if (j5 > 0) {
            return j5 + "s";
        }
        return j6 + "ms";
    }
}
