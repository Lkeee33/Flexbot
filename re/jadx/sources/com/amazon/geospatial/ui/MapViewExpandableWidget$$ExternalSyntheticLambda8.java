package com.amazon.geospatial.ui;

import android.view.View;
import com.amazon.rabbit.routeassignment.dischargescreen.DischargeScreenContentView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MapViewExpandableWidget$$ExternalSyntheticLambda8 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MapViewExpandableWidget$$ExternalSyntheticLambda8(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((MapViewExpandableWidget) obj).onStepClicked(3);
                break;
            case 1:
                ((Function1) obj).invoke(view);
                break;
            default:
                DischargeScreenContentView.setupButton$lambda$0((DischargeScreenContentView) obj, view);
                break;
        }
    }
}
