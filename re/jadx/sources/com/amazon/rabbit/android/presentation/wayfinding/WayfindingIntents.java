package com.amazon.rabbit.android.presentation.wayfinding;

import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.onroad.core.extras.OnRoadExtras;
import com.amazon.rabbit.android.onroad.core.securedelivery.DeliveryMethod;
import com.amazon.rabbit.android.onroad.core.stops.StopKeysAndSubstopKeys;
import com.amazon.rabbit.android.onroad.core.stops.StopKeysAndSubstopKeysExtensionsKt;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WayfindingIntents.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b'\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/android/presentation/wayfinding/WayfindingIntents;", "", "<init>", "()V", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WayfindingIntents {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String INTENT_ACTION_LHY_SCAN = "com.amazon.flex.rabbit.android.lasthundredyards.LHY_SCAN";
    private static final String INTENT_ACTION_WAYFINDING_GATHER = "com.amazon.flex.rabbit.android.lasthundredyards.WAYFINDING_GATHER";
    private static final String INTENT_ACTION_WAYFINDING_OVERVIEW = "com.amazon.flex.rabbit.android.lasthundredyards.WAYFINDING_OVERVIEW";
    private static final String INTENT_ACTION_WAYFINDING_SCAN = "com.amazon.flex.rabbit.android.lasthundredyards.WAYFINDING_SCAN";
    private static final String INTENT_ACTION_WAYFINDING_SELECTION = "com.amazon.flex.rabbit.android.lasthundredyards.WAYFINDING_SELECTION";
    public static final String IS_RAINIER_ELIGIBLE = "is_rainier_eligible";

    /* JADX INFO: compiled from: WayfindingIntents.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0007J\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0007J(\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0018\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0007J\u0018\u0010\u0017\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0007J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/presentation/wayfinding/WayfindingIntents$Companion;", "", "<init>", "()V", "INTENT_ACTION_WAYFINDING_OVERVIEW", "", "INTENT_ACTION_WAYFINDING_SCAN", "INTENT_ACTION_WAYFINDING_SELECTION", "INTENT_ACTION_WAYFINDING_GATHER", "INTENT_ACTION_LHY_SCAN", "IS_RAINIER_ELIGIBLE", "getOverviewIntent", "Landroid/content/Intent;", LaunchSecureDeliveryWorkflowStateMachineActivity.STOP_KEYS_EXTRA, "Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "packageName", "getScanIntent", "getSelectionIntent", "deliveryMethod", "Lcom/amazon/rabbit/android/onroad/core/securedelivery/DeliveryMethod;", "isRainierEligible", "", "getGatherEaseIntent", "getLHYScanIntent", "getSelectionBackNavigationIntent", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Intent getGatherEaseIntent(StopKeysAndSubstopKeys stopKeysAndSubstopKeys, String packageName) {
            Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intent intent = new Intent(WayfindingIntents.INTENT_ACTION_WAYFINDING_GATHER);
            StopKeysAndSubstopKeysExtensionsKt.putStopKeysAndSubstopKeysExtra(intent, stopKeysAndSubstopKeys);
            intent.setPackage(packageName);
            return intent;
        }

        @JvmStatic
        public final Intent getLHYScanIntent(StopKeysAndSubstopKeys stopKeysAndSubstopKeys, String packageName) {
            Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intent intent = new Intent(WayfindingIntents.INTENT_ACTION_LHY_SCAN);
            StopKeysAndSubstopKeysExtensionsKt.putStopKeysAndSubstopKeysExtra(intent, stopKeysAndSubstopKeys);
            intent.setPackage(packageName);
            return intent;
        }

        @JvmStatic
        public final Intent getOverviewIntent(StopKeysAndSubstopKeys stopKeysAndSubstopKeys, String packageName) {
            Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intent intent = new Intent(WayfindingIntents.INTENT_ACTION_WAYFINDING_OVERVIEW);
            StopKeysAndSubstopKeysExtensionsKt.putStopKeysAndSubstopKeysExtra(intent, stopKeysAndSubstopKeys);
            intent.setPackage(packageName);
            return intent;
        }

        @JvmStatic
        public final Intent getScanIntent(StopKeysAndSubstopKeys stopKeysAndSubstopKeys, String packageName) {
            Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intent intent = new Intent(WayfindingIntents.INTENT_ACTION_WAYFINDING_SCAN);
            StopKeysAndSubstopKeysExtensionsKt.putStopKeysAndSubstopKeysExtra(intent, stopKeysAndSubstopKeys);
            intent.setPackage(packageName);
            return intent;
        }

        @JvmStatic
        public final Intent getSelectionBackNavigationIntent(String packageName) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intent intent = new Intent(WayfindingIntents.INTENT_ACTION_WAYFINDING_SELECTION);
            intent.setPackage(packageName);
            intent.addFlags(603979776);
            return intent;
        }

        @JvmStatic
        public final Intent getSelectionIntent(StopKeysAndSubstopKeys stopKeysAndSubstopKeys, DeliveryMethod deliveryMethod, String packageName, boolean isRainierEligible) {
            Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
            Intrinsics.checkNotNullParameter(deliveryMethod, "deliveryMethod");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intent intent = new Intent(WayfindingIntents.INTENT_ACTION_WAYFINDING_SELECTION);
            StopKeysAndSubstopKeysExtensionsKt.putStopKeysAndSubstopKeysExtra(intent, stopKeysAndSubstopKeys);
            intent.putExtra(OnRoadExtras.NAVIGATION_DELIVERY_METHOD, deliveryMethod.name());
            intent.setPackage(packageName);
            intent.putExtra(WayfindingIntents.IS_RAINIER_ELIGIBLE, isRainierEligible);
            return intent;
        }
    }

    @JvmStatic
    public static final Intent getGatherEaseIntent(StopKeysAndSubstopKeys stopKeysAndSubstopKeys, String str) {
        return INSTANCE.getGatherEaseIntent(stopKeysAndSubstopKeys, str);
    }

    @JvmStatic
    public static final Intent getLHYScanIntent(StopKeysAndSubstopKeys stopKeysAndSubstopKeys, String str) {
        return INSTANCE.getLHYScanIntent(stopKeysAndSubstopKeys, str);
    }

    @JvmStatic
    public static final Intent getOverviewIntent(StopKeysAndSubstopKeys stopKeysAndSubstopKeys, String str) {
        return INSTANCE.getOverviewIntent(stopKeysAndSubstopKeys, str);
    }

    @JvmStatic
    public static final Intent getScanIntent(StopKeysAndSubstopKeys stopKeysAndSubstopKeys, String str) {
        return INSTANCE.getScanIntent(stopKeysAndSubstopKeys, str);
    }

    @JvmStatic
    public static final Intent getSelectionBackNavigationIntent(String str) {
        return INSTANCE.getSelectionBackNavigationIntent(str);
    }

    @JvmStatic
    public static final Intent getSelectionIntent(StopKeysAndSubstopKeys stopKeysAndSubstopKeys, DeliveryMethod deliveryMethod, String str, boolean z2) {
        return INSTANCE.getSelectionIntent(stopKeysAndSubstopKeys, deliveryMethod, str, z2);
    }
}
