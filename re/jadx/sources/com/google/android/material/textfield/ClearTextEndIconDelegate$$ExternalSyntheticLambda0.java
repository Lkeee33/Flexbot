package com.google.android.material.textfield;

import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.amazon.flex.scheduling.reservations.workschedule.assignmentdetails.AssignmentDetailsView;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentView;
import com.amazon.rabbit.android.presentation.presenttimeoutdialog.PresentTimeOutDialog;
import com.amazon.rabbit.android.shared.takephoto.TakePhotoCamera1View;
import com.scandit.datacapture.barcode.internal.module.spark.ui.minipreview.N;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class ClearTextEndIconDelegate$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ClearTextEndIconDelegate$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ClearTextEndIconDelegate clearTextEndIconDelegate = (ClearTextEndIconDelegate) obj;
                EditText editText = clearTextEndIconDelegate.editText;
                if (editText != null) {
                    Editable text = editText.getText();
                    if (text != null) {
                        text.clear();
                    }
                    clearTextEndIconDelegate.refreshIconState();
                    break;
                }
                break;
            case 1:
                AssignmentDetailsView.setupVehicleMoreInfoClickListener$lambda$0((AssignmentDetailsView) obj, view);
                break;
            case 2:
                LicensePlateEnrollmentView._init_$lambda$1((LicensePlateEnrollmentView) obj, view);
                break;
            case 3:
                PresentTimeOutDialog._init_$lambda$1((PresentTimeOutDialog) obj, view);
                break;
            case 4:
                ((TakePhotoCamera1View) obj).toggleLight();
                break;
            default:
                N.e((N) obj, view);
                break;
        }
    }
}
