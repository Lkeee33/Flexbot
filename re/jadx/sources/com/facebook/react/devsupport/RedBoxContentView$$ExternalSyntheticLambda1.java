package com.facebook.react.devsupport;

import android.view.View;
import com.amazon.rabbit.android.presentation.avd.IdScanFragment;
import com.amazon.rabbit.android.presentation.stops.ItineraryStopDetailFragment;
import com.amazon.rabbit.chrome.impl.ChromeOptionsMenuControllerImpl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RedBoxContentView$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RedBoxContentView$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                RedBoxContentView.init$lambda$2((RedBoxContentView) obj, view);
                break;
            case 1:
                ((IdScanFragment) obj).lambda$onViewCreated$1(view);
                break;
            case 2:
                ((ItineraryStopDetailFragment) obj).lambda$initializeViews$0(view);
                break;
            default:
                ((ChromeOptionsMenuControllerImpl) obj).showHelpDialog();
                break;
        }
    }
}
