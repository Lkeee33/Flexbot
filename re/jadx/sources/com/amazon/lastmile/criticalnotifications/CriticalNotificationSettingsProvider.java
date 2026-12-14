package com.amazon.lastmile.criticalnotifications;

import com.russhwolf.settings.NoArgKt;
import com.russhwolf.settings.Settings;
import kotlin.Metadata;

/* JADX INFO: compiled from: CriticalNotificationSettingsProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0017¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/criticalnotifications/CriticalNotificationSettingsProvider;", "", "provideCriticalNotificationSettings", "Lcom/russhwolf/settings/Settings;", "critical-notifications-repository-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CriticalNotificationSettingsProvider {

    /* JADX INFO: compiled from: CriticalNotificationSettingsProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Settings provideCriticalNotificationSettings(CriticalNotificationSettingsProvider criticalNotificationSettingsProvider) {
            return CriticalNotificationSettingsProvider.super.provideCriticalNotificationSettings();
        }
    }

    default Settings provideCriticalNotificationSettings() {
        return NoArgKt.Settings();
    }
}
