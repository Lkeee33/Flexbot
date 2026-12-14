package com.amazon.ironhide.presentation.unpair;

import android.view.View;
import com.amazon.rabbit.android.presentation.account.CspAccountHomeFragment;
import com.withpersona.sdk2.inquiry.internal.modal.PersonaModalFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class IronhideDriverUnpairView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ IronhideDriverUnpairView$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                IronhideDriverUnpairView._init_$lambda$1((IronhideDriverUnpairView) obj, view);
                break;
            case 1:
                ((CspAccountHomeFragment) obj).onClick(view);
                break;
            default:
                PersonaModalFragment.onViewCreated$lambda$11$lambda$8((PersonaModalFragment) obj, view);
                break;
        }
    }
}
