package com.amazon.maps.engagement.widget;

import android.view.View;
import com.amazon.flex.scheduling.offers.filterdetails.FilterDetailsView;
import com.amazon.rabbit.android.communication.brics.selectmessage.SelectMessageView;
import com.amazon.rabbit.android.presentation.delivery.group.GroupDeliverySelectionFragment;
import com.amazon.rabbit.pickup.purf.loadingguidance.LoadingGuidanceView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class PreviewMediaDialog$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ PreviewMediaDialog$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                PreviewMediaDialog.createAnnotationEnabledViewStructure$lambda$0$0$1((PreviewMediaDialog) obj, view);
                break;
            case 1:
                FilterDetailsView.initDeliveryRequestLearnMoreButton$lambda$1((FilterDetailsView) obj, view);
                break;
            case 2:
                SelectMessageView.getActionItems$lambda$0((SelectMessageView) obj, view);
                break;
            case 3:
                GroupDeliverySelectionFragment.onCreateView$lambda$0$1$0((GroupDeliverySelectionFragment) obj, view);
                break;
            case 4:
                ((Function0) obj).invoke();
                break;
            default:
                LoadingGuidanceView._init_$lambda$0((LoadingGuidanceView) obj, view);
                break;
        }
    }
}
