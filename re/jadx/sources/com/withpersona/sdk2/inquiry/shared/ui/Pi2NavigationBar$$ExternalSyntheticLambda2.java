package com.withpersona.sdk2.inquiry.shared.ui;

import android.view.View;
import com.amazon.rabbit.android.presentation.core.BaseActivity;
import com.amazon.rabbit.android.presentation.scan.ScanditDebugActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class Pi2NavigationBar$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ Pi2NavigationBar$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((Function0) obj).invoke();
                break;
            case 1:
                ((BaseActivity) obj).lambda$setupMessageCenterIngressActionView$0(view);
                break;
            default:
                ((ScanditDebugActivity) obj).finish();
                break;
        }
    }
}
