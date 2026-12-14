package com.amazon.rabbit.avd.presentation;

import android.view.View;
import com.amazon.rabbit.android.onroad.presentation.viewembeddedguide.ViewEmbeddedGuideView;
import com.amazon.rabbit.android.presentation.home.dsp.DspHomeScreenFragment;
import com.amazon.rabbit.android.presentation.itinerary.injection.RouteInjectionCardView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes14.dex */
public final /* synthetic */ class AgeInputDialog$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ AgeInputDialog$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                AgeInputDialog.setUpButtonLayout$lambda$0$0((AgeInputDialog) obj, view);
                break;
            case 1:
                ((Function0) obj).invoke();
                break;
            case 2:
                ViewEmbeddedGuideView.render$lambda$0((ViewEmbeddedGuideView) obj, view);
                break;
            case 3:
                ((DspHomeScreenFragment) obj).lambda$onCreateView$1(view);
                break;
            default:
                RouteInjectionCardView.bindSummary$lambda$1((RouteInjectionCardView) obj, view);
                break;
        }
    }
}
