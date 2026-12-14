package com.amazon.rds.alert;

import android.app.Dialog;
import android.view.View;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.overview.OverviewView;
import com.amazon.rabbit.android.shared.view.HelpMenuDialog;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class RDSAlert$$ExternalSyntheticLambda6 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RDSAlert$$ExternalSyntheticLambda6(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                RDSAlert.updateCta$lambda$0((RDSAlert) obj, view);
                break;
            case 1:
                OverviewView._init_$lambda$0((OverviewView) obj, view);
                break;
            case 2:
                ((Function0) obj).invoke();
                break;
            case 3:
                HelpMenuDialog.setupIncidentReport$lambda$0((HelpMenuDialog) obj, view);
                break;
            default:
                ((Dialog) obj).dismiss();
                break;
        }
    }
}
