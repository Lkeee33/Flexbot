package com.amazon.rabbit.android.presentation.returntostation;

import android.content.Context;
import android.view.View;
import com.amazon.rabbit.android.accessinformation.accessdialog.modal.UnlockGuardrailRdsModalFactoryImpl;
import com.amazon.rabbit.android.accessinformation.accessdialog.unlock.UnlockGuardrailContract;
import com.amazon.rabbit.android.accessinformation.accessdialog.unlock.UnlockGuardrailRdsModalButtonsClickListener;
import com.amazon.rabbit.android.presentation.itinerary.delegate.PackageAdapterDelegateImpl;
import com.amazon.rds.modal.RDSModal;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class EndBlockReturnControllerImpl$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ EndBlockReturnControllerImpl$$ExternalSyntheticLambda1(Object obj, Object obj2, int i2, Object obj3) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$2 = obj2;
        this.f$1 = obj3;
    }

    public /* synthetic */ EndBlockReturnControllerImpl$$ExternalSyntheticLambda1(Function0 function0, RDSModal rDSModal, Function0 function1) {
        this.$r8$classId = 0;
        this.f$0 = function0;
        this.f$1 = rDSModal;
        this.f$2 = function1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                EndBlockReturnControllerImpl.buildDialog$lambda$2$1((Function0) this.f$0, (RDSModal) this.f$1, (Function0) this.f$2, view);
                break;
            case 1:
                UnlockGuardrailRdsModalFactoryImpl.getButtonLayout$lambda$0$0((UnlockGuardrailRdsModalButtonsClickListener) this.f$0, (UnlockGuardrailContract) this.f$2, (RDSModal) this.f$1, view);
                break;
            default:
                ((PackageAdapterDelegateImpl) this.f$0).lambda$handleWithCareManager$0((Context) this.f$2, (String) this.f$1, view);
                break;
        }
    }
}
