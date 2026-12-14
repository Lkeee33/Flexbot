package com.amazon.visualnav.internal.ui;

import android.view.View;
import com.amazon.rabbit.android.presentation.account.DspAccountHomeFragment;
import com.amazon.rabbit.android.presentation.stops.lockers.LockersQRCodeActivity;
import com.google.android.material.textfield.DropdownMenuEndIconDelegate;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class NavigationViewV2$$ExternalSyntheticLambda44 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ NavigationViewV2$$ExternalSyntheticLambda44(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((NavigationViewV2) obj).onCancelNavClicked();
                break;
            case 1:
                ((Function0) obj).invoke();
                break;
            case 2:
                DspAccountHomeFragment.onViewCreated$lambda$3((DspAccountHomeFragment) obj, view);
                break;
            case 3:
                ((LockersQRCodeActivity) obj).lambda$onCreate$0(view);
                break;
            default:
                ((DropdownMenuEndIconDelegate) obj).showHideDropdown();
                break;
        }
    }
}
