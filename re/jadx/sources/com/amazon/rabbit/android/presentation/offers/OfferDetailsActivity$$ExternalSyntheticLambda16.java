package com.amazon.rabbit.android.presentation.offers;

import androidx.lifecycle.Observer;
import com.amazon.flex.scheduling.shared.models.Either;
import com.amazon.rabbit.android.data.packagescan.mfnpickupscan.EnrichmentBasedPackageScanningDataHelper;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class OfferDetailsActivity$$ExternalSyntheticLambda16 implements Observer {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ OfferDetailsActivity$$ExternalSyntheticLambda16(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                OfferDetailsActivity.subscribeToModel$lambda$2((OfferDetailsActivity) obj2, (Either) obj);
                break;
            default:
                EnrichmentBasedPackageScanningDataHelper._init_$lambda$0((EnrichmentBasedPackageScanningDataHelper) obj2, (List) obj);
                break;
        }
    }
}
