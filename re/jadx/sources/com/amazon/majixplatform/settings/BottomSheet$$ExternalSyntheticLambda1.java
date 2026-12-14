package com.amazon.majixplatform.settings;

import android.view.View;
import com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.PreferredSchedulingActivity;
import com.amazon.rabbit.android.communication.iris.media.previewmedia.models.AnnotationView;
import com.amazon.rabbit.android.presentation.displayactionabletext.DisplayActionableTextView;
import com.withpersona.sdk2.inquiry.steps.ui.components.InputAddressComponent;
import com.withpersona.sdk2.inquiry.steps.ui.components.InputAddressComponentKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class BottomSheet$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ BottomSheet$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((BottomSheet) obj).dismiss();
                break;
            case 1:
                ((PreferredSchedulingActivity) obj).onBackPressed();
                break;
            case 2:
                ((AnnotationView) obj).requestFocus();
                break;
            case 3:
                DisplayActionableTextView.setButton$lambda$0$0$0((DisplayActionableTextView) obj, view);
                break;
            default:
                InputAddressComponentKt.makeView$lambda$11$lambda$10((InputAddressComponent) obj, view);
                break;
        }
    }
}
