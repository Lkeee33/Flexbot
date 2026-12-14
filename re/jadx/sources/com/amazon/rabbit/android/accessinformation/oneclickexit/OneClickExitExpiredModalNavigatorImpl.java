package com.amazon.rabbit.android.accessinformation.oneclickexit;

import android.app.Activity;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.maps.engagement.widget.MediaWidget$$ExternalSyntheticLambda3;
import com.amazon.rabbit.android.accessinformation.R;
import com.amazon.rabbit.android.accessinformation.api.oneclickexit.OneClickExitExpiredModalNavigator;
import com.amazon.rabbit.android.keyforbusiness.common.utils.ExcludeFromCoverageGenerated;
import com.amazon.rds.buttonlayout.RDSButtonLayout;
import com.amazon.rds.modal.RDSModal;
import com.amazon.rds.modal.RDSModalContentView;
import com.amazon.rds.modal.RDSModalFooterView;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneClickExitExpiredModalNavigatorImpl.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/oneclickexit/OneClickExitExpiredModalNavigatorImpl;", "Lcom/amazon/rabbit/android/accessinformation/api/oneclickexit/OneClickExitExpiredModalNavigator;", "<init>", "()V", "showModal", "", "activity", "Landroid/app/Activity;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@ExcludeFromCoverageGenerated
public final class OneClickExitExpiredModalNavigatorImpl implements OneClickExitExpiredModalNavigator {
    public static final int $stable = 0;

    @Inject
    public OneClickExitExpiredModalNavigatorImpl() {
    }

    @Override // com.amazon.rabbit.android.accessinformation.api.oneclickexit.OneClickExitExpiredModalNavigator
    public void showModal(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        RDSModal rDSModal = new RDSModal(activity);
        RDSModalContentView rDSModalContentView = new RDSModalContentView(activity);
        String string = activity.getString(R.string.access_information_one_click_exit_expired_dialog_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        rDSModalContentView.setHeader(string);
        String string2 = activity.getString(R.string.access_information_one_click_exit_expired_dialog_description);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        rDSModalContentView.setBody(string2);
        rDSModal.setContentView(rDSModalContentView);
        RDSModalFooterView rDSModalFooterView = new RDSModalFooterView(activity, RDSModalFooterView.FooterViewType.BUTTON_LAYOUT);
        RDSButtonLayout rDSButtonLayout = new RDSButtonLayout(activity, null, 0, false, false, null, null, false, null, 508, null);
        rDSButtonLayout.enablePrimaryButton(true);
        rDSButtonLayout.setPrimaryButtonOnClickListener(new MediaWidget$$ExternalSyntheticLambda3(rDSModal, 1));
        String string3 = activity.getString(android.R.string.ok);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        rDSButtonLayout.setPrimaryButtonText(string3);
        rDSModalFooterView.setButtonLayout(rDSButtonLayout);
        rDSModal.setFooterView(rDSModalFooterView);
        rDSModal.show();
    }
}
