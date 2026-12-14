package com.amazon.maps.visualnav.ui;

import android.view.View;
import com.amazon.maps.engagement.fragment.RouteSelectionSheetFragment;
import com.amazon.rabbit.android.dvic.presentation.certifyrepairs.nocertifyissues.NoCertifyIssuesView;
import com.amazon.rabbit.android.presentation.account.ChangeLanguageFragment;
import com.amazon.rabbit.communication.homescreen.presentation.VoltronUrgentMessageDialog;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class NavigationFooterView$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ NavigationFooterView$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((NavigationFooterView) obj).accessCodeButtonClicked();
                break;
            case 1:
                ((RouteSelectionSheetFragment) obj).submitFeedback();
                break;
            case 2:
                NoCertifyIssuesView._init_$lambda$0((NoCertifyIssuesView) obj, view);
                break;
            case 3:
                ChangeLanguageFragment.submitClickListener$lambda$0((ChangeLanguageFragment) obj, view);
                break;
            default:
                ((VoltronUrgentMessageDialog) obj).acknowledgeRead();
                break;
        }
    }
}
