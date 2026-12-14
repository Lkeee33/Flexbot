package com.amazon.rabbit.android.auth.loginv2;

import android.view.View;
import com.amazon.rabbit.android.onroad.wasteservices.notification.WasteNotificationView;
import com.amazon.rabbit.android.presentation.alert.notification.PickupExceptionDialog;
import com.amazon.rabbit.android.presentation.surveys.SurveyWelcomePageFragment;
import com.amazon.rabbit.blockextension.taskhandlers.extensionoffermodal.ExtensionOfferModalView;
import com.amazon.rabbit.pickup.commingle.grocerypickupinstruction.GroceryPickupInstructionView;
import com.amazon.rabbit.returns.business.revy.adolselection.ADOLSelectionView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class LoginView$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ LoginView$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                LoginView.setupDebugButtons$lambda$1((LoginView) obj, view);
                break;
            case 1:
                WasteNotificationView._init_$lambda$1((WasteNotificationView) obj, view);
                break;
            case 2:
                PickupExceptionDialog.onCreateView$lambda$5$0((PickupExceptionDialog) obj, view);
                break;
            case 3:
                ((SurveyWelcomePageFragment) obj).onStartButtonClicked();
                break;
            case 4:
                ExtensionOfferModalView.secondaryButtonClick$lambda$0((ExtensionOfferModalView) obj, view);
                break;
            case 5:
                GroceryPickupInstructionView.setUpContinueButtonClick$lambda$0((GroceryPickupInstructionView) obj, view);
                break;
            default:
                ADOLSelectionView.renderLocationRows$lambda$0((ADOLSelectionView) obj, view);
                break;
        }
    }
}
