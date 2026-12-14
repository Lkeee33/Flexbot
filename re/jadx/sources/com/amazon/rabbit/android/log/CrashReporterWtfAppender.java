package com.amazon.rabbit.android.log;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.amazon.rabbit.android.log.crash.CrashReporter;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.unsigned.UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: CrashReporterWtfAppender.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/log/CrashReporterWtfAppender;", "Lcom/amazon/rabbit/android/log/Appender;", "crashReporter", "Lcom/amazon/rabbit/android/log/crash/CrashReporter;", "<init>", "(Lcom/amazon/rabbit/android/log/crash/CrashReporter;)V", "log", "", "tag", "", NotificationCompat.CATEGORY_MESSAGE, "tr", "", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CrashReporterWtfAppender implements Appender {
    private static final int UNWANTED_CALLSTACK_DEPTH = 2;
    private final CrashReporter crashReporter;
    public static final int $stable = 8;

    public CrashReporterWtfAppender(CrashReporter crashReporter) {
        Intrinsics.checkNotNullParameter(crashReporter, "crashReporter");
        this.crashReporter = crashReporter;
    }

    @Override // com.amazon.rabbit.android.log.Appender
    public void log(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        IllegalStateException illegalStateException = new IllegalStateException(UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2.m(new Object[]{tag, msg}, 2, Locale.US, "Tag: '%s', Message: '%s'", "format(...)"));
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        if (stackTrace.length > 2) {
            illegalStateException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, 2, stackTrace.length - 1));
            this.crashReporter.logException(illegalStateException);
        }
    }

    @Override // com.amazon.rabbit.android.log.Appender
    public void log(String tag, String msg, Throwable tr) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (tr != null) {
            this.crashReporter.logException(tr);
        }
    }

    @Override // com.amazon.rabbit.android.log.Appender
    public void log(String tag, Throwable tr) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (tr != null) {
            this.crashReporter.logException(tr);
        }
    }
}
