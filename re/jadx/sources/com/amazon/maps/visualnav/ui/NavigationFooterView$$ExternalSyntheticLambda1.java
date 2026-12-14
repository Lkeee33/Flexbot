package com.amazon.maps.visualnav.ui;

import android.view.View;
import com.amazon.rabbit.android.onroad.presentation.gotolocation.GoToLocationView;
import com.amazon.rabbit.android.shared.requirepinvalidation.RequirePINValidationView;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class NavigationFooterView$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ NavigationFooterView$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((NavigationFooterView) obj).cancelNavButtonClicked();
                break;
            case 1:
                GoToLocationView._init_$lambda$1((GoToLocationView) obj, view);
                break;
            case 2:
                ((RequirePINValidationView) obj).toggleDropdown();
                break;
            default:
                ((RDSModal) obj).dismiss();
                break;
        }
    }
}
