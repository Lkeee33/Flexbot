package com.amazon.rabbit.android.accessinformation.accessdialog.modal;

import android.content.Context;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.accessinformation.R;
import com.amazon.rabbit.android.accessinformation.accessdialog.unlock.UnlockGuardrailContract;
import com.amazon.rabbit.android.accessinformation.accessdialog.unlock.UnlockGuardrailRdsModalButtonsClickListener;
import com.amazon.rabbit.android.accessinformation.accessdialog.unlock.UnlockGuardrailRdsModalFactory;
import com.amazon.rabbit.android.presentation.returntostation.EndBlockReturnControllerImpl$$ExternalSyntheticLambda1;
import com.amazon.rds.buttonlayout.RDSButtonLayout;
import com.amazon.rds.modal.RDSModal;
import com.amazon.rds.modal.RDSModalContentView;
import com.amazon.rds.modal.RDSModalFooterView;
import com.withpersona.sdk2.inquiry.ui.UiWorkflow$$ExternalSyntheticLambda36;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnlockGuardrailRdsModalFactoryImpl.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J(\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J(\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/modal/UnlockGuardrailRdsModalFactoryImpl;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/UnlockGuardrailRdsModalFactory;", "<init>", "()V", "create", "Lcom/amazon/rds/modal/RDSModal;", "context", "Landroid/content/Context;", "contract", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/UnlockGuardrailContract;", "listener", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/UnlockGuardrailRdsModalButtonsClickListener;", "getContentView", "Lcom/amazon/rds/modal/RDSModalContentView;", "getFooterView", "Lcom/amazon/rds/modal/RDSModalFooterView;", "modal", "getButtonLayout", "Lcom/amazon/rds/buttonlayout/RDSButtonLayout;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UnlockGuardrailRdsModalFactoryImpl implements UnlockGuardrailRdsModalFactory {
    public static final int $stable = 0;

    @Inject
    public UnlockGuardrailRdsModalFactoryImpl() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit create$lambda$0$0(UnlockGuardrailRdsModalButtonsClickListener unlockGuardrailRdsModalButtonsClickListener, UnlockGuardrailContract unlockGuardrailContract) {
        unlockGuardrailRdsModalButtonsClickListener.onDismiss(unlockGuardrailContract.getAccessPointType());
        return Unit.INSTANCE;
    }

    private final RDSButtonLayout getButtonLayout(Context context, RDSModal modal, UnlockGuardrailContract contract, UnlockGuardrailRdsModalButtonsClickListener listener) {
        RDSButtonLayout rDSButtonLayout = new RDSButtonLayout(context, null, 0, false, false, null, null, false, null, 510, null);
        String string = context.getString(R.string.secure_access_distance_guardrail_unlock_button_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        rDSButtonLayout.setPrimaryButtonText(string);
        rDSButtonLayout.setPrimaryButtonOnClickListener(new EndBlockReturnControllerImpl$$ExternalSyntheticLambda1(listener, contract, 1, modal));
        String string2 = context.getString(R.string.general_use_cancel);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        rDSButtonLayout.showSecondaryButton(string2);
        rDSButtonLayout.setSecondaryButtonOnClickListener(new UnlockGuardrailRdsModalFactoryImpl$$ExternalSyntheticLambda2(listener, contract, 0, modal));
        return rDSButtonLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getButtonLayout$lambda$0$0(UnlockGuardrailRdsModalButtonsClickListener unlockGuardrailRdsModalButtonsClickListener, UnlockGuardrailContract unlockGuardrailContract, RDSModal rDSModal, View view) {
        unlockGuardrailRdsModalButtonsClickListener.onPrimaryButtonClick(unlockGuardrailContract);
        rDSModal.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getButtonLayout$lambda$0$1(UnlockGuardrailRdsModalButtonsClickListener unlockGuardrailRdsModalButtonsClickListener, UnlockGuardrailContract unlockGuardrailContract, RDSModal rDSModal, View view) {
        unlockGuardrailRdsModalButtonsClickListener.onSecondaryButtonClick(unlockGuardrailContract.getAccessPointType());
        rDSModal.dismiss();
    }

    private final RDSModalContentView getContentView(Context context) {
        RDSModalContentView rDSModalContentView = new RDSModalContentView(context);
        AppLaunchChecker$$ExternalSyntheticOutline0.m(context, R.string.secure_access_distance_guardrail_modal_title, "getString(...)", rDSModalContentView);
        String string = context.getString(R.string.secure_access_distance_guardrail_modal_content);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        rDSModalContentView.setBody(string);
        return rDSModalContentView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final RDSModalFooterView getFooterView(Context context, RDSModal modal, UnlockGuardrailContract contract, UnlockGuardrailRdsModalButtonsClickListener listener) {
        RDSModalFooterView rDSModalFooterView = new RDSModalFooterView(context, null, 2, 0 == true ? 1 : 0);
        rDSModalFooterView.setButtonLayout(getButtonLayout(context, modal, contract, listener));
        return rDSModalFooterView;
    }

    @Override // com.amazon.rabbit.android.accessinformation.accessdialog.unlock.UnlockGuardrailRdsModalFactory
    public RDSModal create(Context context, UnlockGuardrailContract contract, UnlockGuardrailRdsModalButtonsClickListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(listener, "listener");
        RDSModal rDSModal = new RDSModal(context);
        rDSModal.setType(RDSModal.Type.BASE);
        rDSModal.showCloseButton(true);
        rDSModal.showFooter(true);
        rDSModal.setOnDismissDelegate(new UiWorkflow$$ExternalSyntheticLambda36(1, listener, contract));
        rDSModal.setContentView(getContentView(context));
        rDSModal.setFooterView(getFooterView(context, rDSModal, contract, listener));
        return rDSModal;
    }
}
