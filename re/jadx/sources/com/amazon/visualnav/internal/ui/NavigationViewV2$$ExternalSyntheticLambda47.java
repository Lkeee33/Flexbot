package com.amazon.visualnav.internal.ui;

import android.view.View;
import com.amazon.flex.scheduling.instantoffers.ui.reach.LocationHealthSheet;
import com.amazon.rabbit.android.onroad.presentation.selectcheckboxes.SelectCheckboxesView;
import com.amazon.rabbit.android.presentation.account.DspAccountHomeFragment;
import com.amazon.rabbit.android.presentation.reactnative.PioneerCodegenLocalActivity;
import com.amazon.rabbit.android.presentation.stops.lockers.LockersVideoActivity;
import com.amazon.rabbit.android.presentation.widget.EditTextBoxRadioListItemView;
import com.scandit.datacapture.barcode.internal.module.count.ui.toolbar.BarcodeCountToolbarView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class NavigationViewV2$$ExternalSyntheticLambda47 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ NavigationViewV2$$ExternalSyntheticLambda47(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ NavigationViewV2$$ExternalSyntheticLambda47(Function0 function0) {
        this.$r8$classId = 8;
        this.f$0 = (Lambda) function0;
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                NavigationViewV2.initListeners$lambda$4((NavigationViewV2) obj, view);
                break;
            case 1:
                ((Function0) obj).invoke();
                break;
            case 2:
                ((LocationHealthSheet) obj).dismiss();
                break;
            case 3:
                SelectCheckboxesView._init_$lambda$1((SelectCheckboxesView) obj, view);
                break;
            case 4:
                DspAccountHomeFragment.onViewCreated$lambda$6((DspAccountHomeFragment) obj, view);
                break;
            case 5:
                ((PioneerCodegenLocalActivity) obj).showHelpOptions();
                break;
            case 6:
                ((LockersVideoActivity) obj).lambda$showBleAsPrimary$2(view);
                break;
            case 7:
                EditTextBoxRadioListItemView.setupView$lambda$1((EditTextBoxRadioListItemView) obj, view);
                break;
            default:
                BarcodeCountToolbarView.a((Function0) obj, view);
                break;
        }
    }
}
