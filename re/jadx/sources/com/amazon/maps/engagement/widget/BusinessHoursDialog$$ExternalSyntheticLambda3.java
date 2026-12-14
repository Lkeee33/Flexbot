package com.amazon.maps.engagement.widget;

import android.view.View;
import com.amazon.rabbit.android.dvic.presentation.vsagrounding.VsaGroundingView;
import com.amazon.rabbit.android.onroad.presentation.wayfinding.UnscanPackagesDialog;
import com.amazon.rabbit.android.presentation.checkin.partner.HelperCheckinReminderDialog;
import com.amazon.rabbit.returns.business.packagingreturn.PackagingReturnView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class BusinessHoursDialog$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ BusinessHoursDialog$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                BusinessHoursDialog.initializeViews$lambda$1$0((BusinessHoursDialog) obj, view);
                break;
            case 1:
                VsaGroundingView._init_$lambda$0((VsaGroundingView) obj, view);
                break;
            case 2:
                UnscanPackagesDialog.onViewCreated$lambda$2((UnscanPackagesDialog) obj, view);
                break;
            case 3:
                HelperCheckinReminderDialog.onViewCreated$lambda$0((HelperCheckinReminderDialog) obj, view);
                break;
            default:
                PackagingReturnView._init_$lambda$0((PackagingReturnView) obj, view);
                break;
        }
    }
}
