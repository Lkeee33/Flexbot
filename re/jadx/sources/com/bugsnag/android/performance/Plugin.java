package com.bugsnag.android.performance;

import com.bugsnag.android.performance.internal.plugins.PluginContextImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Plugin.kt */
/* JADX INFO: loaded from: classes27.dex */
public interface Plugin {

    /* JADX INFO: compiled from: Plugin.kt */
    public static final class DefaultImpls {
        public static void install(Plugin plugin, PluginContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
        }

        public static void start(Plugin plugin) {
        }
    }

    void install(PluginContextImpl pluginContextImpl);

    void start();
}
