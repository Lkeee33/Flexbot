package com.amazon.rabbit.android.thirdpartylockers.presentation.guidednonamazonlocker;

import android.content.Intent;
import androidx.annotation.StringRes;
import com.amazon.rabbit.android.onroad.core.stops.StopKeysAndSubstopKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import com.amazon.rabbit.android.presentation.alert.notification.RabbitNotificationType;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: GuidedNonAmazonLockerShimHost.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\b\u0001\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\u001a\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\fH&J\u001e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0016H&J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H&¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/GuidedNonAmazonLockerShimHost;", "", "setToolbar", "", "spec", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/ToolbarSpec;", "showProgress", "messageResId", "", "hideProgress", "completeAndAdvance", LaunchSecureDeliveryWorkflowStateMachineActivity.STOP_KEYS_EXTRA, "Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "notificationType", "Lcom/amazon/rabbit/android/presentation/alert/notification/RabbitNotificationType;", "createManualBarcodeEntryIntent", "Landroid/content/Intent;", "stopId", "", "createRejectReasonIntent", "createReturnReasonIntent", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", "createUnpickupableIntent", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GuidedNonAmazonLockerShimHost {
    void completeAndAdvance(StopKeysAndSubstopKeys stopKeysAndSubstopKeys, RabbitNotificationType notificationType);

    Intent createManualBarcodeEntryIntent(String stopId);

    Intent createRejectReasonIntent(StopKeysAndSubstopKeys stopKeysAndSubstopKeys);

    Intent createReturnReasonIntent(StopKeysAndSubstopKeys stopKeysAndSubstopKeys, List<String> trIds);

    Intent createUnpickupableIntent(String stopId);

    void hideProgress();

    void setToolbar(ToolbarSpec spec);

    void showProgress(@StringRes int messageResId);
}
