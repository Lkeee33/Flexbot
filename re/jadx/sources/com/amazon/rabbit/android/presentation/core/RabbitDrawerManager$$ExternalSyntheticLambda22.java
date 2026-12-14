package com.amazon.rabbit.android.presentation.core;

import android.view.View;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.selectservices.SelectServicesView;
import com.amazon.rabbit.android.lasthundredyards.presentation.lhyscan.LHYScanView;
import com.amazon.rabbit.android.presentation.virtualid.PhotoUploadCaptureActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class RabbitDrawerManager$$ExternalSyntheticLambda22 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RabbitDrawerManager$$ExternalSyntheticLambda22(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((DrawerLayout) obj).openDrawer(GravityCompat.START);
                break;
            case 1:
                SelectServicesView._init_$lambda$0((SelectServicesView) obj, view);
                break;
            case 2:
                LHYScanView._init_$lambda$1((LHYScanView) obj, view);
                break;
            case 3:
                ((PhotoUploadCaptureActivity) obj).showCameraPreview();
                break;
            default:
                ((Function0) obj).invoke();
                break;
        }
    }
}
