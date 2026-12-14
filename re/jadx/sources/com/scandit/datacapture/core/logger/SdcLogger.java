package com.scandit.datacapture.core.logger;

import androidx.annotation.VisibleForTesting;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0002\u0004\u0005B\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/scandit/datacapture/core/logger/SdcLogger;", "", "<init>", "()V", "Companion", "Listener", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class SdcLogger {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Lazy f7337c = LazyKt.lazy(a.f7343a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Listener f7339b;

    public static final class Companion {
        @JvmStatic
        public static SdcLogger get() {
            return (SdcLogger) SdcLogger.f7337c.getValue();
        }
    }

    public interface Listener {
        void onEvent(Event event);
    }

    @VisibleForTesting(otherwise = 2)
    public SdcLogger() {
    }

    @JvmStatic
    public static final SdcLogger get() {
        INSTANCE.getClass();
        return Companion.get();
    }

    public final synchronized void onEvent$scandit_capture_core(Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Listener listener = this.f7339b;
        if (listener != null && this.f7338a) {
            listener.onEvent(event);
        }
    }
}
