package com.amazon.rabbit.android.presentation.legal;

import android.view.View;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.android.payments.sdk.presentation.LegacyCashCollectionFragment;
import com.amazon.rabbit.android.stopdetail.helper.ExpandableLocationInfoHelper;
import com.amazon.transportercommon.model.CompanyType;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class LegalFragment$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ LegalFragment$$ExternalSyntheticLambda3(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                LegalFragment.onCreateView$lambda$0$3((CompanyType) this.f$0, (LegalFragment) this.f$1, view);
                break;
            case 1:
                LegacyCashCollectionFragment.onCreateView$lambda$0$0((MeridianButton) this.f$0, (LegacyCashCollectionFragment) this.f$1, view);
                break;
            default:
                ExpandableLocationInfoHelper.render$lambda$0((ExpandableLocationInfoHelper) this.f$0, (String) this.f$1, view);
                break;
        }
    }
}
