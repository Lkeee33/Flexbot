package com.withpersona.sdk2.inquiry.ui;

import android.view.View;
import com.amazon.flex.scheduling.reservations.transfers.TransferReservationView;
import com.amazon.rabbit.android.onroad.presentation.feedback.addbusinesshours.AddBusinessHoursView;
import com.amazon.rabbit.android.onroad.presentation.feedback.addbusinesshours.AddBusinessHoursView$$ExternalSyntheticLambda6;
import com.amazon.rabbit.android.thirdpartylockers.presentation.slotaccess.SlotAccessView;
import com.amazon.rds.modal.RDSModal;
import com.withpersona.sdk2.inquiry.steps.ui.ComponentView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class UiScreenRunner$$ExternalSyntheticLambda24 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ UiScreenRunner$$ExternalSyntheticLambda24(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                UiScreenRunner.updateSheet$lambda$32$lambda$31$lambda$30((Function1) this.f$0, (ComponentView) this.f$1, view);
                break;
            case 1:
                TransferReservationView.showConfirmationDialog$lambda$1$1((TransferReservationView) this.f$0, (RDSModal) this.f$1, view);
                break;
            case 2:
                AddBusinessHoursView.setTimePicker$lambda$1((AddBusinessHoursView) this.f$0, (AddBusinessHoursView$$ExternalSyntheticLambda6) this.f$1, view);
                break;
            default:
                SlotAccessView.displayConfirmationModal$lambda$4((SlotAccessView) this.f$0, (RDSModal) this.f$1, view);
                break;
        }
    }
}
