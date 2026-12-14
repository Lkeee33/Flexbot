package com.google.android.material.search;

import android.view.View;
import android.widget.FrameLayout;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wastelaunch.WasteLaunchView;
import com.amazon.rabbit.android.lasthundredyards.substopselection.SubstopSelectionView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class SearchView$$ExternalSyntheticLambda7 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ FrameLayout f$0;

    public /* synthetic */ SearchView$$ExternalSyntheticLambda7(FrameLayout frameLayout, int i2) {
        this.$r8$classId = i2;
        this.f$0 = frameLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        FrameLayout frameLayout = this.f$0;
        switch (i2) {
            case 0:
                int i3 = SearchView.$r8$clinit;
                ((SearchView) frameLayout).hide();
                break;
            case 1:
                WasteLaunchView._init_$lambda$1((WasteLaunchView) frameLayout, view);
                break;
            default:
                SubstopSelectionView._init_$lambda$3((SubstopSelectionView) frameLayout, view);
                break;
        }
    }
}
