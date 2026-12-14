package com.scandit.datacapture.barcode.internal.module.count.ui;

import android.view.View;
import com.amazon.rabbit.android.dvic.presentation.paperinspection.PaperInspectionView;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentView;
import com.amazon.rabbit.android.presentation.presenttimeoutdialog.PresentTimeOutDialog;
import com.amazon.rds.modal.RDSModal;
import com.scandit.datacapture.barcode.internal.module.spark.ui.minipreview.N;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class p$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ p$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                p.a((p) obj, view);
                break;
            case 1:
                PaperInspectionView._init_$lambda$0((PaperInspectionView) obj, view);
                break;
            case 2:
                ((RDSModal) obj).dismiss();
                break;
            case 3:
                LicensePlateEnrollmentView._init_$lambda$0((LicensePlateEnrollmentView) obj, view);
                break;
            case 4:
                PresentTimeOutDialog._init_$lambda$0((PresentTimeOutDialog) obj, view);
                break;
            default:
                N.d((N) obj, view);
                break;
        }
    }
}
