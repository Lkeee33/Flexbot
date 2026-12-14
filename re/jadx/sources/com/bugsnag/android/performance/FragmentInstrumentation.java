package com.bugsnag.android.performance;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: FragmentInstrumentation.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/bugsnag/android/performance/FragmentInstrumentation;", "", "()V", "enabled", "", "getEnabled$annotations", "getEnabled", "()Z", "setEnabled", "(Z)V", "bugsnag-android-performance-appcompat_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FragmentInstrumentation {
    public static final FragmentInstrumentation INSTANCE = new FragmentInstrumentation();
    private static boolean enabled = true;

    private FragmentInstrumentation() {
    }

    public static final boolean getEnabled() {
        return enabled;
    }

    @JvmStatic
    public static /* synthetic */ void getEnabled$annotations() {
    }

    public static final void setEnabled(boolean z2) {
        enabled = z2;
    }
}
