package com.amazon.rabbit.smartpackage.api;

import android.content.Context;
import android.content.Intent;
import com.amazon.rabbit.android.onroad.core.stops.StopKeysAndSubstopKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartPackageIntentWrapper.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/smartpackage/api/SmartPackageIntentWrapper;", "", "wrapWithSmartPackage", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "intent", LaunchSecureDeliveryWorkflowStateMachineActivity.STOP_KEYS_EXTRA, "Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "requestCode", "", "RabbitAndroidSmartPackageApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SmartPackageIntentWrapper {
    Intent wrapWithSmartPackage(Context context, Intent intent, StopKeysAndSubstopKeys stopKeysAndSubstopKeys, int requestCode);
}
