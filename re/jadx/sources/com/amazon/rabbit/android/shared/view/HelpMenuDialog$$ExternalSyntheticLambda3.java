package com.amazon.rabbit.android.shared.view;

import android.view.View;
import com.amazon.flex.scheduling.ui.alerts.IOPopularityView;
import com.amazon.rabbit.returns.business.endofroutesummary.EndOfRouteSummaryView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class HelpMenuDialog$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ HelpMenuDialog$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                HelpMenuDialog.onCreateView$lambda$0((HelpMenuDialog) obj, view);
                break;
            case 1:
                IOPopularityView.initViews$lambda$2((IOPopularityView) obj, view);
                break;
            case 2:
                ((Function0) obj).invoke();
                break;
            default:
                EndOfRouteSummaryView.primaryButtonCallback$lambda$0((EndOfRouteSummaryView) obj, view);
                break;
        }
    }
}
