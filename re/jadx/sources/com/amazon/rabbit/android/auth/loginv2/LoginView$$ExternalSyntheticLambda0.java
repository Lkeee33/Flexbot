package com.amazon.rabbit.android.auth.loginv2;

import android.view.View;
import com.amazon.rabbit.android.presentation.alert.notification.PackageNotInRouteErrorDialog;
import com.amazon.rabbit.android.presentation.surveys.SurveyPageFragment;
import com.scandit.datacapture.barcode.internal.module.ar.ui.annotations.info.n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class LoginView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ LoginView$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ LoginView$$ExternalSyntheticLambda0(Function0 function0) {
        this.$r8$classId = 3;
        this.f$0 = (Lambda) function0;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                LoginView.setupCountryPicker$lambda$0((LoginView) obj, view);
                break;
            case 1:
                ((PackageNotInRouteErrorDialog) obj).dismiss();
                break;
            case 2:
                ((SurveyPageFragment) obj).onSubmitButtonClick();
                break;
            default:
                n.a((Lambda) obj, view);
                break;
        }
    }
}
