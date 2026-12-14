package com.amazon.rabbit.android.presentation.alert.dialog;

import android.view.View;
import com.amazon.rabbit.android.presentation.debug.sreconoverrides.EditSreconOverridesFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class CallCustomerDialog$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ CallCustomerDialog$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((CallCustomerDialog) obj).lambda$onCreateView$1(view);
                break;
            case 1:
                ((Function0) obj).invoke();
                break;
            default:
                EditSreconOverridesFragment.onCreateView$lambda$0$2((EditSreconOverridesFragment) obj, view);
                break;
        }
    }
}
