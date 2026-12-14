package com.amazon.rabbitjjandroid.interfaces;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.amazon.rabbit.android.motivation.utils.QueryValidator;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: ConnectedDevicesController.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H&¢\u0006\u0004\b\u0010\u0010\bJ1\u0010\u0015\u001a\u00020\u00022 \u0010\u0014\u001a\u001c\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0013\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060 8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020$0 8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\"¨\u0006'À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesController;", "", "", "initialize", "()V", "tearDown", "", "shouldBypassGeofence", "()Z", "shouldBypassConfirmationDialog", "shouldDisableInstacheckEgregious", "shouldBypassMinVersionCheck", "shouldSuppressUpdate", "Landroidx/fragment/app/Fragment;", "getConnectedDevicesFragment", "()Landroidx/fragment/app/Fragment;", "shouldBypassInactivityTimeout", "Lkotlin/Function2;", "", "", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "setOnReconciliationComplete", "(Lkotlin/jvm/functions/Function2;)V", "consumePendingReconciledBarcodes", "()Ljava/lang/String;", "Landroid/content/Intent;", "deliveryIntent", QueryValidator.TR_ID_PARAM, "tagHandedOffDelivery", "(Landroid/content/Intent;Ljava/util/List;)V", "isHandedOffDelivery", "(Landroid/content/Intent;)Z", "Lkotlinx/coroutines/flow/StateFlow;", "getJackjackEnabled", "()Lkotlinx/coroutines/flow/StateFlow;", "jackjackEnabled", "Lcom/amazon/rabbitjjandroid/interfaces/HardwareStatus;", "getHardwareStatus", "hardwareStatus", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ConnectedDevicesController {

    /* JADX INFO: compiled from: ConnectedDevicesController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean isHandedOffDelivery(ConnectedDevicesController connectedDevicesController, Intent deliveryIntent) {
            Intrinsics.checkNotNullParameter(deliveryIntent, "deliveryIntent");
            return ConnectedDevicesController.super.isHandedOffDelivery(deliveryIntent);
        }

        @Deprecated
        public static void tagHandedOffDelivery(ConnectedDevicesController connectedDevicesController, Intent deliveryIntent, List<String> transportRequestIds) {
            Intrinsics.checkNotNullParameter(deliveryIntent, "deliveryIntent");
            Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
            ConnectedDevicesController.super.tagHandedOffDelivery(deliveryIntent, transportRequestIds);
        }
    }

    String consumePendingReconciledBarcodes();

    Fragment getConnectedDevicesFragment();

    StateFlow<HardwareStatus> getHardwareStatus();

    StateFlow<Boolean> getJackjackEnabled();

    void initialize();

    default boolean isHandedOffDelivery(Intent deliveryIntent) {
        Intrinsics.checkNotNullParameter(deliveryIntent, "deliveryIntent");
        return false;
    }

    void setOnReconciliationComplete(Function2<? super String, ? super List<String>, Unit> callback);

    boolean shouldBypassConfirmationDialog();

    boolean shouldBypassGeofence();

    boolean shouldBypassInactivityTimeout();

    boolean shouldBypassMinVersionCheck();

    boolean shouldDisableInstacheckEgregious();

    boolean shouldSuppressUpdate();

    default void tagHandedOffDelivery(Intent deliveryIntent, List<String> transportRequestIds) {
        Intrinsics.checkNotNullParameter(deliveryIntent, "deliveryIntent");
        Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
    }

    void tearDown();
}
