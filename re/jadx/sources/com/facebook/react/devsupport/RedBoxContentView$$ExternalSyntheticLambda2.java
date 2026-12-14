package com.facebook.react.devsupport;

import android.view.View;
import com.amazon.flex.scheduling.reservations.transfers.presentation.TransferReservationActivity;
import com.amazon.rabbit.android.presentation.core.RabbitDrawerManager;
import com.amazon.rabbit.android.presentation.gallery.GalleryActivity;
import com.amazon.rabbit.android.presentation.stops.ItineraryStopDetailFragment;
import com.amazon.rabbit.android.thirdpartylockers.presentation.slotaccess.SlotAccessView;
import com.amazon.rabbit.incidentreport.presentation.SummaryEditButton;
import com.withpersona.sdk2.inquiry.ui.UiScreenRunner;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RedBoxContentView$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RedBoxContentView$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                RedBoxContentView.init$lambda$3((RedBoxContentView) obj, view);
                break;
            case 1:
                ((TransferReservationActivity) obj).onBackPressed();
                break;
            case 2:
                RabbitDrawerManager.maybeAddTestBadCountryGuess$lambda$0$0((RabbitDrawerManager) obj, view);
                break;
            case 3:
                ((GalleryActivity) obj).onBackPressed();
                break;
            case 4:
                ((ItineraryStopDetailFragment) obj).lambda$initializeViews$1(view);
                break;
            case 5:
                SlotAccessView._init_$lambda$0((SlotAccessView) obj, view);
                break;
            case 6:
                SummaryEditButton._init_$lambda$0((SummaryEditButton) obj, view);
                break;
            default:
                UiScreenRunner.updateRendering$lambda$34$lambda$33((UiScreenRunner) obj, view);
                break;
        }
    }
}
