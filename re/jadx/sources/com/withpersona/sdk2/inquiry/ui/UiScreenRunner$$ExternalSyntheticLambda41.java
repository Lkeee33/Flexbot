package com.withpersona.sdk2.inquiry.ui;

import android.view.View;
import com.amazon.maps.visualnav.ui.NavigationFooterView;
import com.amazon.rabbit.android.guidance.carousel.bric.views.GuidanceCarouselPageView;
import com.amazon.rabbit.android.onroad.presentation.gotolocation.GoToLocationView;
import com.amazon.rabbit.android.presentation.account.ChangeLanguageFragment;
import com.amazon.rabbit.android.presentation.itinerary.ItineraryListFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class UiScreenRunner$$ExternalSyntheticLambda41 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ UiScreenRunner$$ExternalSyntheticLambda41(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                UiScreenRunner.updateRendering$lambda$45$lambda$44((UiScreenRunner) obj, view);
                break;
            case 1:
                ((NavigationFooterView) obj).notesAccessInfoButtonClicked();
                break;
            case 2:
                GuidanceCarouselPageView._init_$lambda$0((GuidanceCarouselPageView) obj, view);
                break;
            case 3:
                GoToLocationView._init_$lambda$3((GoToLocationView) obj, view);
                break;
            case 4:
                ChangeLanguageFragment.cancelClickListener$lambda$0((ChangeLanguageFragment) obj, view);
                break;
            default:
                ((ItineraryListFragment) obj).lambda$onCreateView$0(view);
                break;
        }
    }
}
