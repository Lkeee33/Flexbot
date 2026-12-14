package com.amazon.rabbit.android.inappreporting.host;

import com.amazon.rabbit.android.inappreporting.api.host.ReportingLogger;
import com.amazon.rabbit.android.log.RLog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultHostPorts.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001a\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/host/RLogReportingLogger;", "Lcom/amazon/rabbit/android/inappreporting/api/host/ReportingLogger;", "<init>", "()V", "info", "", "message", "", "error", "throwable", "", "Companion", "RabbitAndroidInAppReporting-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RLogReportingLogger implements ReportingLogger {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String TAG = "InAppReporting";

    /* JADX INFO: compiled from: DefaultHostPorts.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/host/RLogReportingLogger$Companion;", "", "<init>", "()V", "TAG", "", "RabbitAndroidInAppReporting-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.amazon.rabbit.android.inappreporting.api.host.ReportingLogger
    public void error(String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (throwable == null) {
            RLog.e(TAG, message);
        } else {
            RLog.e(TAG, message, throwable);
        }
    }

    @Override // com.amazon.rabbit.android.inappreporting.api.host.ReportingLogger
    public void info(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        RLog.i(TAG, message);
    }
}
