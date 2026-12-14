package com.amazon.rabbit.android.data.packagescan;

import androidx.lifecycle.Observer;
import com.amazon.flex.scheduling.shared.models.Either;
import com.amazon.rabbit.android.presentation.offers.OfferDetailsActivity;
import kotlin.Unit;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class PackageScanViewModel$$ExternalSyntheticLambda1 implements Observer {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ PackageScanViewModel$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                PackageScanViewModel._init_$lambda$0((PackageScanViewModel) obj2, (Unit) obj);
                break;
            default:
                OfferDetailsActivity.subscribeToModel$lambda$1((OfferDetailsActivity) obj2, (Either) obj);
                break;
        }
    }
}
