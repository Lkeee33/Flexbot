package com.amazon.rabbit.android.onroad.core.stops;

import android.content.Intent;
import android.os.Bundle;
import com.amazon.rabbit.android.onroad.core.extras.OnRoadExtras;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import com.amazon.rabbit.android.presentation.util.FragmentAttributes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopKeysAndSubstopKeysExtensions.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0001\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0007\u001a\u0012\u0010\b\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0001\"\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\n¨\u0006\u000b"}, d2 = {"getStopKeysAndSubstopKeys", "Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "Landroid/os/Bundle;", "putStopKeysAndSubstopKeys", "", LaunchSecureDeliveryWorkflowStateMachineActivity.STOP_KEYS_EXTRA, "getStopKeysAndSubstopKeysExtra", "Landroid/content/Intent;", "putStopKeysAndSubstopKeysExtra", "Lcom/amazon/rabbit/android/presentation/util/FragmentAttributes;", "(Lcom/amazon/rabbit/android/presentation/util/FragmentAttributes;)Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "RabbitAndroidOnRoadCore_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class StopKeysAndSubstopKeysExtensionsKt {
    public static final StopKeysAndSubstopKeys getStopKeysAndSubstopKeys(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return new StopKeysAndSubstopKeys(bundle.getString("com.amazon.rabbit.intent.extra.STOP_ID"), bundle.getStringArrayList(OnRoadExtras.STOP_KEYS), bundle.getStringArrayList(OnRoadExtras.SUBSTOP_KEYS));
    }

    public static final StopKeysAndSubstopKeys getStopKeysAndSubstopKeys(FragmentAttributes fragmentAttributes) {
        Intrinsics.checkNotNullParameter(fragmentAttributes, "<this>");
        return getStopKeysAndSubstopKeys(fragmentAttributes.getArgs());
    }

    public static final StopKeysAndSubstopKeys getStopKeysAndSubstopKeysExtra(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        return new StopKeysAndSubstopKeys(intent.getStringExtra("com.amazon.rabbit.intent.extra.STOP_ID"), intent.getStringArrayListExtra(OnRoadExtras.STOP_KEYS), intent.getStringArrayListExtra(OnRoadExtras.SUBSTOP_KEYS));
    }

    public static final void putStopKeysAndSubstopKeys(Bundle bundle, StopKeysAndSubstopKeys stopKeysAndSubstopKeys) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
        bundle.putString("com.amazon.rabbit.intent.extra.STOP_ID", stopKeysAndSubstopKeys.primaryStopKey);
        bundle.putStringArrayList(OnRoadExtras.STOP_KEYS, stopKeysAndSubstopKeys.stopKeys);
        bundle.putStringArrayList(OnRoadExtras.SUBSTOP_KEYS, stopKeysAndSubstopKeys.substopKeys);
    }

    public static final void putStopKeysAndSubstopKeysExtra(Intent intent, StopKeysAndSubstopKeys stopKeysAndSubstopKeys) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
        intent.putExtra("com.amazon.rabbit.intent.extra.STOP_ID", stopKeysAndSubstopKeys.primaryStopKey);
        intent.putExtra(OnRoadExtras.STOP_KEYS, stopKeysAndSubstopKeys.stopKeys);
        intent.putExtra(OnRoadExtras.SUBSTOP_KEYS, stopKeysAndSubstopKeys.substopKeys);
    }
}
