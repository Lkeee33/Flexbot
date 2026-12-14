package com.amazon.rabbit.returns.business.revy.adolselection;

import android.view.View;
import com.amazon.rabbit.android.presentation.alert.notification.WeighStationCheckInDialogHelper;
import com.amazon.rabbit.android.presentation.delivery.autoreasonselection.AutoReasonSelectionCallback;
import com.amazon.rabbit.android.presentation.delivery.autoreasonselection.AutoReasonSelectionContract;
import com.amazon.rabbit.android.presentation.delivery.autoreasonselection.AutoReasonSelectionManager;
import com.amazon.rds.modal.RDSModal;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes17.dex */
public final /* synthetic */ class RevyADOLConnectivityModalKt$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ RevyADOLConnectivityModalKt$$ExternalSyntheticLambda1(Object obj, Object obj2, int i2, Object obj3) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                RevyADOLConnectivityModalKt.buildRevyADOLConnectivityModal$lambda$2$0((Ref$BooleanRef) this.f$0, (RDSModal) this.f$1, (ConnectivityRetryHandler) this.f$2, view);
                break;
            case 1:
                WeighStationCheckInDialogHelper.handleWeightStationCheckInDialog$lambda$1$0((WeighStationCheckInDialogHelper) this.f$0, (RDSModal) this.f$1, (WeighStationCheckInDialogHelper.WeighStationDialogCallBack) this.f$2, view);
                break;
            default:
                AutoReasonSelectionManager.setupView$lambda$0((AutoReasonSelectionManager) this.f$0, (AutoReasonSelectionContract) this.f$1, (AutoReasonSelectionCallback) this.f$2, view);
                break;
        }
    }
}
