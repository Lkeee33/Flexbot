package com.bugsnag.android.performance.internal.plugins;

import androidx.annotation.RestrictTo;
import com.bugsnag.android.performance.Plugin;
import com.bugsnag.android.performance.internal.processing.TimeoutExecutor;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginManager.kt */
/* JADX INFO: loaded from: classes27.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class PluginManager {
    public PluginContextImpl completeContext;
    public final ArrayList<Plugin> installedPlugins;
    public final Collection<Plugin> plugins;

    public PluginManager(ArrayList plugins, TimeoutExecutor timeoutExecutor) {
        Intrinsics.checkNotNullParameter(plugins, "plugins");
        Intrinsics.checkNotNullParameter(timeoutExecutor, "timeoutExecutor");
        this.plugins = plugins;
        this.installedPlugins = new ArrayList<>();
    }
}
