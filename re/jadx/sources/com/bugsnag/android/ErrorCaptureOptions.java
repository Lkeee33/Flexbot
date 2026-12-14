package com.bugsnag.android;

import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: ErrorOptions.kt */
/* JADX INFO: loaded from: classes27.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/bugsnag/android/ErrorCaptureOptions;", "", "<init>", "()V", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ErrorCaptureOptions {
    public static final int CAPTURE_ALL = 31;
    public static final int CAPTURE_BREADCRUMBS = 2;
    public static final int CAPTURE_FEATURE_FLAGS = 4;
    public static final int CAPTURE_STACKTRACE = 1;
    public static final int CAPTURE_THREADS = 8;
    public static final int CAPTURE_USER = 16;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public final boolean breadcrumbs;
    public final boolean featureFlags;
    public final Set<String> metadata;
    public final boolean stacktrace;
    public final boolean threads;
    public final boolean user;

    /* JADX INFO: compiled from: ErrorOptions.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/bugsnag/android/ErrorCaptureOptions$Companion;", "", "<init>", "()V", "", "CAPTURE_ALL", "I", "CAPTURE_BREADCRUMBS", "CAPTURE_FEATURE_FLAGS", "CAPTURE_STACKTRACE", "CAPTURE_THREADS", "CAPTURE_USER", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        @JvmStatic
        public static ErrorCaptureOptions captureOnly(int i2, Set set) {
            return new ErrorCaptureOptions((i2 & 2) != 0, (i2 & 4) != 0, (i2 & 1) != 0, (i2 & 8) != 0, (i2 & 16) != 0, set);
        }

        public static /* synthetic */ ErrorCaptureOptions captureOnly$default(Companion companion, int i2, Set set, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                set = null;
            }
            companion.getClass();
            return captureOnly(i2, set);
        }
    }

    public ErrorCaptureOptions() {
        this(true, true, true, true, true, null);
    }

    public ErrorCaptureOptions(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Set<String> set) {
        this.breadcrumbs = z2;
        this.featureFlags = z3;
        this.stacktrace = z4;
        this.threads = z5;
        this.user = z6;
        this.metadata = set;
    }

    @JvmStatic
    public static final ErrorCaptureOptions captureNothing() {
        INSTANCE.getClass();
        return Companion.captureOnly(0, SetsKt__SetsKt.emptySet());
    }

    @JvmStatic
    public static final ErrorCaptureOptions captureOnly(int i2) {
        Companion companion = INSTANCE;
        companion.getClass();
        return Companion.captureOnly$default(companion, i2, null, 2, null);
    }

    @JvmStatic
    public static final ErrorCaptureOptions captureOnly(int i2, Set<String> set) {
        INSTANCE.getClass();
        return Companion.captureOnly(i2, set);
    }
}
