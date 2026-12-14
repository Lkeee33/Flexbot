package com.amazon.rabbit.android.accessinformation.accessdialog.unlock;

import com.amazon.keygatewayservice.constants.AccessPointType;
import com.swmansion.rnscreens.gamma.stack.screen.event.StackScreenDismissEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: UnlockGuardrailRdsModalButtonsClickListener.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/UnlockGuardrailRdsModalButtonsClickListener;", "", "onPrimaryButtonClick", "", "contract", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/UnlockGuardrailContract;", "onSecondaryButtonClick", "accessPointType", "Lcom/amazon/keygatewayservice/constants/AccessPointType;", StackScreenDismissEvent.EVENT_REGISTRATION_NAME, "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UnlockGuardrailRdsModalButtonsClickListener {
    void onDismiss(AccessPointType accessPointType);

    void onPrimaryButtonClick(UnlockGuardrailContract contract);

    void onSecondaryButtonClick(AccessPointType accessPointType);
}
