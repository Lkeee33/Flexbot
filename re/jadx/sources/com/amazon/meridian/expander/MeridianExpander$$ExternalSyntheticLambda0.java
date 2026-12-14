package com.amazon.meridian.expander;

import android.view.View;
import com.amazon.rabbit.android.onroad.stops.grouping.EditGroupsDialogView;
import com.amazon.rabbit.android.presentation.alert.dialog.RouteInjectionNewStopsDialog;
import com.amazon.rabbit.android.presentation.reviewitems.ReviewItemsView;
import com.amazon.rabbit.android.presentmessage.PresentMessageView;
import com.amazon.rabbit.avd.presentation.displayactionablecontent.DisplayActionableContentView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class MeridianExpander$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MeridianExpander$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                MeridianExpander.updateHeaderClickListenerRTL$lambda$0((MeridianExpander) obj, view);
                break;
            case 1:
                EditGroupsDialogView.render$lambda$0((EditGroupsDialogView) obj, view);
                break;
            case 2:
                ((RouteInjectionNewStopsDialog) obj).onGotItClicked();
                break;
            case 3:
                ReviewItemsView._init_$lambda$1((ReviewItemsView) obj, view);
                break;
            case 4:
                PresentMessageView._init_$lambda$0((PresentMessageView) obj, view);
                break;
            default:
                DisplayActionableContentView.render$lambda$3$0$1$0((DisplayActionableContentView) obj, view);
                break;
        }
    }
}
