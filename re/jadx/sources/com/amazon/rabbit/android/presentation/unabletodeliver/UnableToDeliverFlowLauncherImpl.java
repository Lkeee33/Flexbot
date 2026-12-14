package com.amazon.rabbit.android.presentation.unabletodeliver;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.onroad.core.stops.StopKeysAndSubstopKeys;
import com.amazon.rabbit.android.onroad.reasoncode.UnableToDeliverFlowLauncher;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnableToDeliverFlowLauncherImpl.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/unabletodeliver/UnableToDeliverFlowLauncherImpl;", "Lcom/amazon/rabbit/android/onroad/reasoncode/UnableToDeliverFlowLauncher;", "<init>", "()V", "launchUndeliverableFlow", "", "context", "Landroid/content/Context;", LaunchSecureDeliveryWorkflowStateMachineActivity.STOP_KEYS_EXTRA, "Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UnableToDeliverFlowLauncherImpl implements UnableToDeliverFlowLauncher {
    public static final int $stable = 0;

    @Inject
    public UnableToDeliverFlowLauncherImpl() {
    }

    @Override // com.amazon.rabbit.android.onroad.reasoncode.UnableToDeliverFlowLauncher
    public void launchUndeliverableFlow(Context context, StopKeysAndSubstopKeys stopKeysAndSubstopKeys) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
        UnableToDeliverReasonSelectionActivity.Companion companion = UnableToDeliverReasonSelectionActivity.INSTANCE;
        String primaryStopKey = stopKeysAndSubstopKeys.primaryStopKey;
        Intrinsics.checkNotNullExpressionValue(primaryStopKey, "primaryStopKey");
        ArrayList<String> substopKeys = stopKeysAndSubstopKeys.substopKeys;
        Intrinsics.checkNotNullExpressionValue(substopKeys, "substopKeys");
        context.startActivity(companion.newIntent(context, primaryStopKey, substopKeys));
    }
}
