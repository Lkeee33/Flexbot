package com.amazon.majixplatform.util;

import android.content.Context;
import android.view.View;
import com.amazon.rabbit.android.lasthundredyards.presentation.view.ZoomableImageView;
import com.amazon.rds.modal.RDSModal;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MapsRDSAlertView$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ MapsRDSAlertView$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ((Function1) this.f$0).invoke((RDSModal) this.f$1);
                break;
            default:
                ZoomableImageView.setAttributes$lambda$2((ZoomableImageView) this.f$0, (Context) this.f$1, view);
                break;
        }
    }
}
