package com.amazon.rabbit.android.business.safety;

import com.amazon.rabbit.instruction.client.kotlin.SafetyNotificationContent;
import kotlin.Metadata;

/* JADX INFO: compiled from: SafetyNotificationConfigProvider.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/safety/SafetyNotificationConfigProvider;", "", "isEnabled", "", "getConfig", "Lcom/amazon/rabbit/instruction/client/kotlin/SafetyNotificationContent;", "syncConfig", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SafetyNotificationConfigProvider {
    SafetyNotificationContent getConfig();

    boolean isEnabled();

    void syncConfig();
}
