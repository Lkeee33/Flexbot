package com.google.android.material.search;

import android.view.View;
import android.view.ViewGroup;
import com.amazon.rabbit.android.presentation.biometrics.TakeSelfieView;
import com.amazon.rabbit.android.presentation.pickup.loadingguidance.LoadingGuidanceView;
import com.amazon.rabbit.android.transportervehicledetails.presentation.TransporterVehicleDetailsView;
import com.swmansion.rnscreens.ScreenStackHeaderConfig;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class SearchView$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ViewGroup f$0;

    public /* synthetic */ SearchView$$ExternalSyntheticLambda3(ViewGroup viewGroup, int i2) {
        this.$r8$classId = i2;
        this.f$0 = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        ViewGroup viewGroup = this.f$0;
        switch (i2) {
            case 0:
                int i3 = SearchView.$r8$clinit;
                ((SearchView) viewGroup).show();
                break;
            case 1:
                TakeSelfieView._init_$lambda$3((TakeSelfieView) viewGroup, view);
                break;
            case 2:
                LoadingGuidanceView._init_$lambda$1((LoadingGuidanceView) viewGroup, view);
                break;
            case 3:
                TransporterVehicleDetailsView.saveEventListener$lambda$0((TransporterVehicleDetailsView) viewGroup, view);
                break;
            default:
                ScreenStackHeaderConfig.backClickListener$lambda$0((ScreenStackHeaderConfig) viewGroup, view);
                break;
        }
    }
}
