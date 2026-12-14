package com.amazon.rabbit.android.accessinformation.ftux;

import android.view.View;
import com.amazon.rabbit.android.itinerary.routesequencedialog.RouteSequenceDialogHelper;
import com.amazon.rds.modal.RDSModal;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class SecureAccessFtuxModalFactory$$ExternalSyntheticLambda5 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ Function0 f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ SecureAccessFtuxModalFactory$$ExternalSyntheticLambda5(RouteSequenceDialogHelper routeSequenceDialogHelper, Function0 function0) {
        this.f$1 = routeSequenceDialogHelper;
        this.f$0 = function0;
    }

    public /* synthetic */ SecureAccessFtuxModalFactory$$ExternalSyntheticLambda5(Function0 function0, RDSModal rDSModal) {
        this.f$0 = function0;
        this.f$1 = rDSModal;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                SecureAccessFtuxModalFactory.getButtonLayout$lambda$0$2(this.f$0, (RDSModal) this.f$1, view);
                break;
            default:
                RouteSequenceDialogHelper.createButtonLayout$lambda$0$0((RouteSequenceDialogHelper) this.f$1, this.f$0, view);
                break;
        }
    }
}
