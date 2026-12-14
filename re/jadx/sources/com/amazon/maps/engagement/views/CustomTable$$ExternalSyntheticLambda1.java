package com.amazon.maps.engagement.views;

import android.view.View;
import com.amazon.rabbit.android.chrome.observers.MessageCenterObserver;
import com.amazon.rabbit.android.presentation.home.dsp.DspHomeScreenFragment;
import com.amazon.rabbit.android.presentation.itinerary.injection.RouteInjectionCardView;
import com.amazon.rabbit.android.shared.view.SpotlightDialog;
import com.amazon.rabbit.returns.business.manualentry.PackageIdEntryView;
import com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.O0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class CustomTable$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ CustomTable$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                CustomTable.setupRowClickListeners$lambda$1((CustomTable.Item) obj, view);
                break;
            case 1:
                MessageCenterObserver.wireMessageCenterView$lambda$0((MessageCenterObserver) obj, view);
                break;
            case 2:
                ((DspHomeScreenFragment) obj).lambda$onCreateView$0(view);
                break;
            case 3:
                RouteInjectionCardView.bindSummary$lambda$0((RouteInjectionCardView) obj, view);
                break;
            case 4:
                SpotlightDialog.onCreateView$lambda$0$0$0((SpotlightDialog) obj, view);
                break;
            case 5:
                PackageIdEntryView._init_$lambda$0((PackageIdEntryView) obj, view);
                break;
            default:
                O0.a((O0) obj, view);
                break;
        }
    }
}
