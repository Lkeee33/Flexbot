package com.amazon.rabbit.android.presentation.settings;

import android.view.View;
import com.amazon.rabbit.android.communication.iris.media.previewmedia.PreviewMediaAnnotationDialog;
import com.amazon.rabbit.android.forwardnode.presentation.scanroute.ScanRouteQRCodeView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class OtpCodeVerifyFragment$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ OtpCodeVerifyFragment$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((OtpCodeVerifyFragment) obj).lambda$onViewCreated$0(view);
                break;
            case 1:
                ((PreviewMediaAnnotationDialog) obj).dismiss();
                break;
            default:
                ScanRouteQRCodeView.render$lambda$0((ScanRouteQRCodeView) obj, view);
                break;
        }
    }
}
