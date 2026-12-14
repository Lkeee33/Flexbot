package com.amazon.rabbit.android.presentation.smartpackage;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.onroad.core.stops.StopKeysAndSubstopKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import com.amazon.rabbit.smartpackage.api.SmartPackageIntentWrapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SmartPackageIntentWrapperImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/presentation/smartpackage/SmartPackageIntentWrapperImpl;", "Lcom/amazon/rabbit/smartpackage/api/SmartPackageIntentWrapper;", "<init>", "()V", "wrapWithSmartPackage", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "intent", LaunchSecureDeliveryWorkflowStateMachineActivity.STOP_KEYS_EXTRA, "Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "requestCode", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SmartPackageIntentWrapperImpl implements SmartPackageIntentWrapper {
    public static final int $stable = 0;

    @Inject
    public SmartPackageIntentWrapperImpl() {
    }

    @Override // com.amazon.rabbit.smartpackage.api.SmartPackageIntentWrapper
    public Intent wrapWithSmartPackage(Context context, Intent intent, StopKeysAndSubstopKeys stopKeysAndSubstopKeys, int requestCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
        return SmartPackageActivity.INSTANCE.getIntent(context, stopKeysAndSubstopKeys, intent, Integer.valueOf(requestCode));
    }
}
