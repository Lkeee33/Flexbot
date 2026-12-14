package com.swmansion.rnscreens.gamma.stack.header;

import android.view.View;
import com.amazon.rabbit.android.dvic.presentation.drivertovehiclelegacy.overview.DriverToVehicleLinkView;
import com.amazon.rabbit.android.onroad.presentation.gotolocation.GoToLocationView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class StackHeaderCoordinator$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ StackHeaderCoordinator$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                StackHeaderCoordinator.applyBackButton$lambda$1((StackHeaderCoordinator) obj, view);
                break;
            case 1:
                DriverToVehicleLinkView._init_$lambda$0((DriverToVehicleLinkView) obj, view);
                break;
            default:
                GoToLocationView._init_$lambda$6((GoToLocationView) obj, view);
                break;
        }
    }
}
