package com.amazon.driversafety.rabbit.enforcement;

import android.os.Build;
import kotlin.Metadata;

/* JADX INFO: compiled from: RabbitSafetyEnforcementIntegrationManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/AppBuildConfig;", "", "<init>", "()V", "getVersionSDKInt", "", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppBuildConfig {
    public static final AppBuildConfig INSTANCE = new AppBuildConfig();

    private AppBuildConfig() {
    }

    public final int getVersionSDKInt() {
        return Build.VERSION.SDK_INT;
    }
}
